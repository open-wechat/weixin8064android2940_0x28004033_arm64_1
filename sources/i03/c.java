package i03;

import android.os.Looper;
import bv4.n0;
import com.tencent.mm.libwxaudio.WxAudioNative;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.q3;
import lz.h;

/* loaded from: classes8.dex */
public class c {

    /* renamed from: e */
    public static final boolean[] f265988e = {false};

    /* renamed from: f */
    public static final boolean[] f265989f = {false};

    /* renamed from: a */
    public WxAudioNative f265990a;

    /* renamed from: b */
    public final String f265991b;

    /* renamed from: c */
    public String f265992c;

    /* renamed from: d */
    public final long f265993d;

    public c(String str, long j16, long j17, long j18, long j19) {
        boolean[] zArr = f265988e;
        if (!zArr[0]) {
            synchronized (zArr) {
                if (!zArr[0]) {
                    ((kz.a) ((h) n0.c(h.class))).aa();
                    try {
                        com.tencent.mm.libwxaudio.c.f64536a.loadLibrary("mmmedia");
                        com.tencent.mm.libwxaudio.c.f64536a.loadLibrary("wxaudio");
                        WxAudioNative.initAndroidAssetMgr(a3.f181960a.getAssets());
                        f265989f[0] = true;
                    } catch (Exception e16) {
                        m2.n("MicroMsg.LiteAppAudioBinding", e16, "init WxAudioFailed", new Object[0]);
                    }
                    f265988e[0] = true;
                }
            }
        }
        this.f265991b = str;
        this.f265993d = j16;
        if (f265989f[0]) {
            new q3(Looper.getMainLooper()).post(new a(this));
            WxAudioNative wxAudioNative = new WxAudioNative(j18, j17, 0L);
            this.f265990a = wxAudioNative;
            m2.j("MicroMsg.LiteAppAudioBinding", "create wxaudio appId:%s ret:%d", str, Integer.valueOf(wxAudioNative.InitCallBack(new b(this))));
            this.f265990a.setJsAsyncCall(j19);
        }
    }
}
