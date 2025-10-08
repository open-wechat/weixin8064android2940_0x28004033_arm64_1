package hw0;

import android.content.SharedPreferences;
import android.os.Looper;
import com.tencent.cso.CsoLoader;
import com.tencent.mm.plugin.appbrand.jsapi.contact.n0;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.q3;
import com.tencent.thumbplayer.api.TPOptionalID;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Locale;

/* loaded from: classes13.dex */
public class d {

    /* renamed from: n, reason: collision with root package name */
    public static final SharedPreferences f265378n = a3.d();

    /* renamed from: c, reason: collision with root package name */
    public boolean f265381c;

    /* renamed from: d, reason: collision with root package name */
    public boolean f265382d;

    /* renamed from: f, reason: collision with root package name */
    public final int f265384f;

    /* renamed from: j, reason: collision with root package name */
    public a f265388j;

    /* renamed from: k, reason: collision with root package name */
    public nb.a f265389k;

    /* renamed from: l, reason: collision with root package name */
    public c f265390l;

    /* renamed from: m, reason: collision with root package name */
    public short[] f265391m;

    /* renamed from: a, reason: collision with root package name */
    public boolean f265379a = true;

    /* renamed from: b, reason: collision with root package name */
    public int f265380b = 3;

    /* renamed from: e, reason: collision with root package name */
    public long f265383e = 0;

    /* renamed from: g, reason: collision with root package name */
    public boolean f265385g = false;

    /* renamed from: h, reason: collision with root package name */
    public q3 f265386h = new q3(Looper.getMainLooper());

    /* renamed from: i, reason: collision with root package name */
    public final Runnable f265387i = new b(this);

    public d(int i16, int i17, int i18, float f16, int i19, int i26, int i27, int i28, boolean z16, boolean z17) {
        this.f265381c = false;
        this.f265382d = false;
        this.f265384f = 3500;
        this.f265388j = null;
        this.f265389k = null;
        this.f265384f = i16;
        this.f265389k = new nb.a();
        m2.j("d", "VoiceSilentDetectAPI: abTestFlag = [%s]", 0);
        this.f265389k.getClass();
        nb.a.f309582d = false;
        ArrayList arrayList = new ArrayList();
        arrayList.add("EVadEmbed");
        Object obj = new Object();
        Collections.reverse(arrayList);
        ie0.a.d(obj, arrayList.toArray(), "com/qq/wx/voice/vad/EVad", "loadLib", "(Z)V", "java/lang/System_EXEC_", "loadLibrary", "(Ljava/lang/String;)V");
        CsoLoader.e((String) arrayList.get(0));
        ie0.a.f(obj, "com/qq/wx/voice/vad/EVad", "loadLib", "(Z)V", "java/lang/System_EXEC_", "loadLibrary", "(Ljava/lang/String;)V");
        nb.a aVar = this.f265389k;
        if (nb.a.f309582d) {
            aVar.f309583a = aVar.f309585c.Init(i17, i18, f16, i19, i26);
        } else {
            aVar.f309583a = aVar.f309584b.Init(i17, i18, f16, i19, i26);
        }
        if (!(aVar.f309583a == 0)) {
            nb.a aVar2 = this.f265389k;
            long j16 = aVar2.f309583a;
            if ((j16 == 0 ? 1 : nb.a.f309582d ? aVar2.f309585c.Reset(j16) : aVar2.f309584b.Reset(j16)) != 1) {
                this.f265388j = new a((i17 / 1000) * i27);
                this.f265391m = new short[i28];
                d();
                b(i16);
                this.f265381c = z16;
                this.f265382d = z17;
                return;
            }
        }
        throw new RuntimeException("Init ERROR");
    }

    public static String a() {
        Locale locale = Locale.CHINA;
        SharedPreferences sharedPreferences = f265378n;
        return String.format(locale, "%s: %s\n%s: %s\n%s: %s\n%s: %s\n%s: %s", "sil_time", Integer.valueOf(sharedPreferences.getInt("sil_time", 500)), "s_n_ration", Float.valueOf(sharedPreferences.getFloat("s_n_ration", 2.5f)), "s_window", Integer.valueOf(sharedPreferences.getInt("s_window", 500)), "s_length", Integer.valueOf(sharedPreferences.getInt("s_length", TPOptionalID.OPTION_ID_BEFORE_INT_AUDIO_STREAM_TYPE)), "s_delay_time", Integer.valueOf(sharedPreferences.getInt("s_delay_time", n0.CTRL_INDEX)));
    }

    public final void b(int i16) {
        this.f265386h.postDelayed(this.f265387i, i16);
    }

    public void c() {
        this.f265385g = true;
        this.f265381c = false;
        this.f265382d = false;
        nb.a aVar = this.f265389k;
        if (aVar != null) {
            long j16 = aVar.f309583a;
            if ((j16 == 0 ? 1 : nb.a.f309582d ? aVar.f309585c.Release(j16) : aVar.f309584b.Release(j16)) == 1) {
                throw new RuntimeException();
            }
            this.f265389k = null;
        }
        this.f265388j = null;
        this.f265391m = null;
        if (this.f265386h != null) {
            d();
            this.f265386h = null;
        }
        this.f265390l = null;
    }

    public final void d() {
        this.f265386h.removeCallbacks(this.f265387i);
    }
}
