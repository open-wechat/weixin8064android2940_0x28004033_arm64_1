package dd;

import android.text.TextUtils;
import com.github.henryye.nativeiv.BaseImageDecodeService;
import com.github.henryye.nativeiv.ImageDecodeConfig;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.z2;
import fd.q;
import hd.p;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import org.json.JSONException;
import rd5.t0;

/* loaded from: classes8.dex */
public class c implements u7.d {

    /* renamed from: a, reason: collision with root package name */
    public boolean f210118a;

    /* renamed from: e, reason: collision with root package name */
    public ArrayList f210122e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f210123f;

    /* renamed from: g, reason: collision with root package name */
    public int f210124g;

    /* renamed from: h, reason: collision with root package name */
    public double f210125h;

    /* renamed from: b, reason: collision with root package name */
    public WeakReference f210119b = null;

    /* renamed from: c, reason: collision with root package name */
    public BaseImageDecodeService f210120c = null;

    /* renamed from: d, reason: collision with root package name */
    public String f210121d = "";

    /* renamed from: i, reason: collision with root package name */
    public int f210126i = 1004;

    public static void c(c cVar, String str, u7.a aVar) {
        cVar.getClass();
        if (!aVar.f370405g.equalsIgnoreCase("base64")) {
            cVar.f210122e.add(str);
            ((q91.d) ((com.tencent.mm.plugin.appbrand.profile.c) uc.f.d(com.tencent.mm.plugin.appbrand.profile.c.class, true))).c(18076, str, aVar.f370405g, cVar.f210121d, Integer.valueOf(cVar.f210126i), Long.valueOf(aVar.f370399a), Long.valueOf(aVar.f370403e), Long.valueOf(aVar.f370404f));
            return;
        }
        char[] cArr = z2.f182641a;
        cVar.f210122e.add(z2.b(str.getBytes()));
        ((q91.d) ((com.tencent.mm.plugin.appbrand.profile.c) uc.f.d(com.tencent.mm.plugin.appbrand.profile.c.class, true))).c(18076, "", aVar.f370405g, cVar.f210121d, Integer.valueOf(cVar.f210126i), Long.valueOf(aVar.f370399a), Long.valueOf(aVar.f370403e), Long.valueOf(aVar.f370404f));
    }

    @Override // u7.d
    public void a(String str, Object obj, u7.e eVar, ImageDecodeConfig imageDecodeConfig) {
    }

    @Override // u7.d
    public void b(String str, u7.c cVar, u7.a aVar) throws JSONException {
        int iOrdinal = cVar.ordinal();
        q qVar = q.ERROR;
        switch (iOrdinal) {
            case 0:
                md.g gVarA = md.g.a(this.f210121d);
                long j16 = aVar.f370399a;
                long j17 = aVar.f370400b;
                gVarA.getClass();
                ((t0) t0.f344539d).g(new md.d(gVarA, j16));
                gVarA.f303891i.add(Long.valueOf(j17));
                ((t0) t0.f344539d).g(new b(this, str, aVar));
                if (aVar.f370400b >= 1000) {
                    e(11);
                    break;
                }
                break;
            case 1:
                if (TextUtils.isEmpty(aVar.f370406h)) {
                    d(str, qVar, a3.f181960a.getString(R.string.f46597a13));
                } else {
                    d(str, qVar, String.format("%s: %s", a3.f181960a.getString(R.string.f46597a13), aVar.f370406h));
                }
                e(7);
                break;
            case 2:
                d(str, qVar, a3.f181960a.getString(R.string.f46598a14));
                e(5);
                break;
            case 4:
                d(str, qVar, a3.f181960a.getString(R.string.a0z));
                e(0);
                break;
            case 5:
                d(str, qVar, String.format(a3.f181960a.getString(R.string.f46599a15), Integer.valueOf(aVar.f370401c), Integer.valueOf(aVar.f370402d), Long.valueOf(aVar.f370404f), Long.valueOf(aVar.f370403e)));
                e(3);
                break;
            case 6:
                m2.e("MicroMsg.MBImageDecodeRegistry", "IOEXCEPTION path:%s", str);
                d(str, qVar, a3.f181960a.getString(R.string.f46594a10));
                e(4);
                break;
            case 7:
                m2.e("MicroMsg.MBImageDecodeRegistry", "OUT_OF_MEMORY path:%s", str);
                d(str, qVar, a3.f181960a.getString(R.string.f46595a11));
                e(1);
                break;
            case 8:
                m2.j("MicroMsg.MBImageDecodeRegistry", "USE_LEGACY path:%s", str);
                e(8);
                break;
            case 10:
                m2.e("MicroMsg.MBImageDecodeRegistry", "NATIVE_DECODE_ERROR path:%s", str);
                d(str, qVar, a3.f181960a.getString(R.string.a0y));
                e(5);
                break;
            case 11:
                m2.e("MicroMsg.MBImageDecodeRegistry", "THROW_EXCEPTION path:%s", str);
                d(str, qVar, a3.f181960a.getString(R.string.f46596a12));
                e(16);
                break;
        }
    }

    public final void d(String str, q qVar, String str2) throws JSONException {
        if (this.f210119b.get() != null) {
            ((hd.a) ((p) this.f210119b.get())).C0().a(qVar, str + ": " + str2);
        }
    }

    public final void e(int i16) {
        ((q91.c) ((com.tencent.mm.plugin.appbrand.profile.a) uc.f.d(com.tencent.mm.plugin.appbrand.profile.a.class, true))).c(807L, i16, 1L, false);
    }
}
