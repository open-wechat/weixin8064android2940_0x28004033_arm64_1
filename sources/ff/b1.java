package ff;

import android.os.Bundle;
import com.tencent.live2.jsplugin.V2TXJSAdapterConstants;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.thumbplayer.tmediacodec.codec.CodecError;
import java.util.HashMap;

/* loaded from: classes8.dex */
public class b1 implements gf.b {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ i0 f228457a;

    public b1(i0 i0Var) {
        this.f228457a = i0Var;
    }

    @Override // gf.b
    public void b(String str, String str2) {
        boolean zK0 = x8.K0(str2);
        i0 i0Var = this.f228457a;
        if (!zK0) {
            final String strA = rj.w.a(str2, false);
            m2.j(i0Var.x(), "convertBackgroundImageToLocalPath, targetPath:%s", strA);
            i0Var.G(new Runnable() { // from class: ff.b1$$a
                @Override // java.lang.Runnable
                public final void run() {
                    i0 i0Var2 = this.f228458d.f228457a;
                    if (i0Var2.f228509i != null) {
                        Bundle bundle = new Bundle();
                        bundle.putString(V2TXJSAdapterConstants.PUSHER_KEY_BACKGROUND_IMAGE, strA);
                        i0Var2.f228509i.f(bundle);
                    }
                }
            });
            return;
        }
        m2.j(i0Var.x(), "convertBackgroundImageToLocalPath, url: %s, localPath: %s", str, str2);
        if (x8.K0(str)) {
            if (str == null) {
                return;
            }
            i0Var.G(new Runnable() { // from class: ff.b1$$b
                @Override // java.lang.Runnable
                public final void run() {
                    b1 b1Var = this.f228460d;
                    b1Var.getClass();
                    Bundle bundle = new Bundle();
                    bundle.putString(V2TXJSAdapterConstants.PUSHER_KEY_BACKGROUND_IMAGE, "");
                    b1Var.f228457a.f228509i.f(bundle);
                }
            });
        } else if (i0Var.f228511n != null) {
            HashMap map = new HashMap();
            map.put("url", str);
            ((p81.q) i0Var.f228511n).b(i0Var.f298014d, f51.g.f225974m, CodecError.CONFIG_SURFACE_NOT_VALID, "load background image fail", map);
        }
    }
}
