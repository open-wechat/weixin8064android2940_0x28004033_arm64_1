package sp2;

import ah0.b0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.sdk.platformtools.z;
import kotlin.jvm.internal.o;
import nt0.kc;
import wk5.n0;

/* loaded from: classes9.dex */
public final class i {

    /* renamed from: a */
    public final j f357896a;

    /* renamed from: b */
    public final String f357897b;

    /* renamed from: c */
    public final String f357898c;

    /* renamed from: d */
    public final eo.j f357899d;

    /* renamed from: e */
    public long f357900e;

    /* renamed from: f */
    public long f357901f;

    /* renamed from: g */
    public final int f357902g;

    /* renamed from: h */
    public long f357903h;

    /* renamed from: i */
    public int f357904i;

    public i(j cigTrack) {
        o.g(cigTrack, "cigTrack");
        this.f357896a = cigTrack;
        this.f357897b = "Finder.FinderCgiReport";
        this.f357898c = "Finder.FinderCgiDetail" + hashCode();
        this.f357899d = new eo.j();
        this.f357902g = ((Number) n32.c.f308600a.p()).intValue();
    }

    /* JADX WARN: Removed duplicated region for block: B:148:0x0033  */
    /* JADX WARN: Removed duplicated region for block: B:227:0x01cd  */
    /* JADX WARN: Removed duplicated region for block: B:229:0x01d0  */
    /* JADX WARN: Removed duplicated region for block: B:251:0x0262  */
    /* JADX WARN: Removed duplicated region for block: B:256:0x0272  */
    /* JADX WARN: Removed duplicated region for block: B:257:0x027b  */
    /* JADX WARN: Removed duplicated region for block: B:260:0x029e  */
    /* JADX WARN: Removed duplicated region for block: B:261:0x02a1  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void a(int r27, int r28, java.lang.String r29, com.tencent.mm.modelbase.o r30) {
        /*
            Method dump skipped, instructions count: 759
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: sp2.i.a(int, int, java.lang.String, com.tencent.mm.modelbase.o):void");
    }

    public final void b(String str, String str2) {
        String strSubstring;
        if (str2.length() < 4000) {
            m2.j(str, str2, null);
            return;
        }
        int i16 = 0;
        int i17 = 0;
        while (i16 < str2.length()) {
            int i18 = i16 + 4000;
            if (str2.length() <= i18) {
                strSubstring = str2.substring(i16);
                o.f(strSubstring, "substring(...)");
            } else {
                strSubstring = str2.substring(i16, i18);
                o.f(strSubstring, "substring(...)");
            }
            m2.j(str, "=>id:" + i17 + ' ' + strSubstring, null);
            i17++;
            i16 = i18;
        }
    }

    public final void c(com.tencent.mm.modelbase.o oVar) {
        com.tencent.mm.protobuf.f fVar;
        this.f357899d.b();
        this.f357903h = kc.c();
        boolean z16 = true;
        if (this.f357902g == 1) {
            e eVar = e.f357879a;
            String str = oVar != null ? oVar.f66622c : null;
            if (str != null && !x8.K0(str)) {
                if (!e.f357880b.contains(n0.l0(str, "/", str))) {
                    z16 = false;
                }
            }
            if (z16 || oVar == null || (fVar = oVar.f66620a.f66594a) == null) {
                return;
            }
            String str2 = "##########request uri: ===> " + oVar.f66622c;
            String str3 = this.f357898c;
            m2.j(str3, str2, null);
            String str4 = z.f182616a;
            b(str3, "uri:" + oVar.f66622c + " request buf: " + b0.g(fVar));
        }
    }
}
