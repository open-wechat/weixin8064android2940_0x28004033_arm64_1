package po;

import android.os.ParcelFileDescriptor;
import com.tencent.mm.sdk.platformtools.z;
import com.tencent.nativecrash.NativeCrash;

/* loaded from: classes11.dex */
public class c implements NativeCrash.CrashCallback {

    /* renamed from: a, reason: collision with root package name */
    public static ParcelFileDescriptor f329103a;

    public c(a aVar) {
        NativeCrash.init(new ParcelFileDescriptor[]{f329103a}, 1871, 0);
        NativeCrash.resetCustomInfo();
        NativeCrash.customInfo("Client Version: " + z.f182622g);
        NativeCrash.customInfo("Base Version: " + vj0.a.f383343c);
        NativeCrash.crashCallback(this);
    }

    @Override // com.tencent.nativecrash.NativeCrash.CrashCallback
    public boolean onCrashDumped(int i16, String str, String str2) {
        return false;
    }
}
