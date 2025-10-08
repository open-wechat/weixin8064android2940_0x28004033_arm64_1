package mz4;

import android.app.ActivityManager;
import android.app.TaskInfo;
import android.content.ComponentName;
import android.content.pm.PackageManager;
import android.os.Build;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.component.UIComponent;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.o;
import ph5.p0;
import wk5.i0;
import wk5.n0;

/* loaded from: classes9.dex */
public final class e extends UIComponent {

    /* renamed from: d, reason: collision with root package name */
    public boolean f307865d;

    /* renamed from: e, reason: collision with root package name */
    public String f307866e;

    /* renamed from: f, reason: collision with root package name */
    public String f307867f;

    /* renamed from: g, reason: collision with root package name */
    public boolean f307868g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(AppCompatActivity activity) {
        super(activity);
        o.g(activity, "activity");
        this.f307866e = "";
        this.f307867f = "";
    }

    public final List B3() {
        ComponentName componentName;
        String className;
        Object systemService = a3.f181960a.getSystemService((Class<Object>) ActivityManager.class);
        o.f(systemService, "getSystemService(...)");
        List<ActivityManager.AppTask> appTasks = ((ActivityManager) systemService).getAppTasks();
        if (appTasks == null) {
            return p0.f327427d;
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : appTasks) {
            ActivityManager.RecentTaskInfo taskInfo = ((ActivityManager.AppTask) obj).getTaskInfo();
            if (!((taskInfo == null || (componentName = taskInfo.baseActivity) == null || (className = componentName.getClassName()) == null || !n0.y(className, "com.tencent.mm.booter.notification.tool.NotificationClickActivity", true)) ? false : true)) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    public final void C3(TaskInfo taskInfo) {
        ComponentName componentName;
        String str;
        if (taskInfo == null || (componentName = taskInfo.baseActivity) == null) {
            return;
        }
        try {
            if (Build.VERSION.SDK_INT >= 33) {
                str = getContext().getPackageManager().getActivityInfo(componentName, PackageManager.ComponentInfoFlags.of(0L)).taskAffinity;
                o.d(str);
            } else {
                str = getContext().getPackageManager().getActivityInfo(componentName, 0).taskAffinity;
                o.d(str);
            }
            if (!(str.length() == 0)) {
                String className = componentName.getClassName();
                o.f(className, "getClassName(...)");
                this.f307867f = className;
                this.f307866e = str;
            }
            if (i0.n(str, "com.tencent.mm", true)) {
                String className2 = componentName.getClassName();
                o.f(className2, "getClassName(...)");
                this.f307867f = className2;
                this.f307866e = "com.tencent.mm";
            }
        } catch (PackageManager.NameNotFoundException e16) {
            m2.e("MicroMsg.NotificationOnClickUIC", "getActivityInfo failed NameNotFoundException: " + e16.getMessage(), null);
        } catch (Throwable th6) {
            m2.e("MicroMsg.NotificationOnClickUIC", "getActivityInfo failed: " + th6.getMessage(), null);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00e2  */
    /* JADX WARN: Type inference failed for: r2v14 */
    /* JADX WARN: Type inference failed for: r2v20 */
    /* JADX WARN: Type inference failed for: r2v28 */
    /* JADX WARN: Type inference failed for: r2v8 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void D3(android.app.ActivityManager.RecentTaskInfo r12) {
        /*
            Method dump skipped, instructions count: 230
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: mz4.e.D3(android.app.ActivityManager$RecentTaskInfo):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:155:0x03f8  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x03fa  */
    /* JADX WARN: Removed duplicated region for block: B:163:0x041e  */
    /* JADX WARN: Removed duplicated region for block: B:166:0x0447  */
    /* JADX WARN: Removed duplicated region for block: B:169:0x046c  */
    /* JADX WARN: Removed duplicated region for block: B:189:0x0389 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:213:0x035d A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:66:0x012a  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0132  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x015e  */
    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onCreateBefore(android.os.Bundle r22) {
        /*
            Method dump skipped, instructions count: 1177
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: mz4.e.onCreateBefore(android.os.Bundle):void");
    }
}
