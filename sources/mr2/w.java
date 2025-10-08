package mr2;

import android.graphics.Bitmap;
import android.provider.Settings;
import com.tencent.mm.plugin.flutter.ui.MegaVideoFlutterActivity;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes6.dex */
public final class w implements by0.b {

    /* renamed from: a */
    public final /* synthetic */ MegaVideoFlutterActivity f306365a;

    public w(MegaVideoFlutterActivity megaVideoFlutterActivity) {
        this.f306365a = megaVideoFlutterActivity;
    }

    @Override // by0.b
    public final void a(by0.a aVar, by0.a aVar2) {
        MegaVideoFlutterActivity megaVideoFlutterActivity = this.f306365a;
        if (aVar2 == megaVideoFlutterActivity.f129128z) {
            return;
        }
        int i16 = Settings.System.getInt(a3.f181960a.getContentResolver(), "accelerometer_rotation", 0);
        m2.j("MicroMsg.MegaVideoFlutterActivity", "accRotation=" + i16, null);
        if (i16 == 0) {
            return;
        }
        kotlin.jvm.internal.o.d(aVar2);
        megaVideoFlutterActivity.f129128z = aVar2;
        Bitmap bitmap = MegaVideoFlutterActivity.C;
        m2.j("MicroMsg.MegaVideoFlutterActivity", "onOrientationsChange currentOrientation=" + aVar2, null);
        int i17 = v.f306364a[aVar2.ordinal()];
        if (i17 == 1) {
            megaVideoFlutterActivity.setRequestedOrientation(0);
            return;
        }
        if (i17 == 2) {
            megaVideoFlutterActivity.setRequestedOrientation(8);
        } else if (i17 == 3 && !((Boolean) ((oh5.n) megaVideoFlutterActivity.f129124v).getValue()).booleanValue()) {
            megaVideoFlutterActivity.setRequestedOrientation(1);
        }
    }
}
