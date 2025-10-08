package ae0;

import android.app.ActivityManager;
import android.os.Debug;
import android.os.Process;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.tinker.loader.hotplug.EnvConsts;
import java.lang.reflect.Field;

/* loaded from: classes11.dex */
public class a {

    /* renamed from: a, reason: collision with root package name */
    public final int[] f2571a;

    public a() throws NoSuchFieldException, SecurityException {
        Debug.MemoryInfo[] processMemoryInfo;
        Debug.MemoryInfo memoryInfo;
        int[] iArr = null;
        this.f2571a = null;
        ActivityManager activityManager = (ActivityManager) a3.f181960a.getSystemService(EnvConsts.ACTIVITY_MANAGER_SRVNAME);
        if (activityManager == null || (processMemoryInfo = activityManager.getProcessMemoryInfo(new int[]{Process.myPid()})) == null || processMemoryInfo.length == 0 || (memoryInfo = processMemoryInfo[0]) == null) {
            return;
        }
        try {
            Field declaredField = Class.forName("android.os.Debug$MemoryInfo").getDeclaredField("otherStats");
            declaredField.setAccessible(true);
            iArr = (int[]) declaredField.get(memoryInfo);
        } catch (Exception unused) {
            m2.e("Gpu.GpuMemoryGetter", "getOtherStatsByReflect fail", null);
        }
        this.f2571a = iArr;
    }

    public int a() {
        int[] iArr = this.f2571a;
        if (iArr == null) {
            m2.e("Gpu.GpuMemoryGetter", "getEGL fail, because otherStats == null", null);
            return 0;
        }
        try {
            return iArr[131] + iArr[129];
        } catch (Exception unused) {
            m2.e("Gpu.GpuMemoryGetter", "getEGL fail, because getOtherPrivate fail", null);
            return 0;
        }
    }

    public int b() {
        int[] iArr = this.f2571a;
        if (iArr == null) {
            m2.e("Gpu.GpuMemoryGetter", "getGL fail, because getOtherStats == null", null);
            return 0;
        }
        try {
            return iArr[140] + iArr[138];
        } catch (Exception unused) {
            m2.e("Gpu.GpuMemoryGetter", "getGL fail, because getOtherStats == null", null);
            return 0;
        }
    }

    public int c() {
        int[] iArr = this.f2571a;
        if (iArr == null) {
            m2.e("Gpu.GpuMemoryGetter", "getGfx fail, because otherStats == null", null);
            return 0;
        }
        try {
            return iArr[41] + iArr[39];
        } catch (Exception unused) {
            m2.e("Gpu.GpuMemoryGetter", "getGfx fail, because getOtherPrivate fail", null);
            return 0;
        }
    }
}
