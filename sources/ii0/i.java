package ii0;

import com.tencent.mm.network.a0;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.w4;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import kotlin.jvm.internal.o;
import oh5.n;

/* loaded from: classes3.dex */
public final class i extends a0 {

    /* renamed from: f, reason: collision with root package name */
    public static int f270163f;

    /* renamed from: g, reason: collision with root package name */
    public static boolean f270164g;

    /* renamed from: d, reason: collision with root package name */
    public static final i f270161d = new i();

    /* renamed from: e, reason: collision with root package name */
    public static e f270162e = e.f270149f;

    /* renamed from: h, reason: collision with root package name */
    public static final oh5.g f270165h = oh5.h.a(h.f270160d);

    /* renamed from: i, reason: collision with root package name */
    public static final oh5.g f270166i = oh5.h.a(g.f270159d);

    @Override // com.tencent.mm.network.b0
    public void Cd(boolean z16, int i16) {
        f270164g = z16;
        f270163f = i16;
    }

    public final e c(int i16) {
        int i17;
        int i18;
        int i19;
        int iMax;
        int i26;
        e eVarA = f270162e;
        ArrayList arrayList = (ArrayList) ((HashMap) ((n) f270165h).getValue()).get(Integer.valueOf(i16));
        if (arrayList == null) {
            return eVarA;
        }
        int size = arrayList.size();
        if (size >= 3) {
            Iterator it = arrayList.iterator();
            int i27 = 0;
            int i28 = 0;
            int i29 = 0;
            iMax = 0;
            while (it.hasNext()) {
                vh0.e eVar = ((f) it.next()).f270157a;
                int i36 = eVar.f381668s;
                i27 += i36;
                i28 += eVar.f381661l;
                i29 += eVar.f381657h;
                iMax = Math.max(iMax, i36);
            }
            i17 = i27 / size;
            i18 = i28 / size;
            i19 = i29 / size;
            Iterator it5 = arrayList.iterator();
            i26 = 0;
            while (it5.hasNext()) {
                int i37 = ((f) it5.next()).f270157a.f381657h - i19;
                i26 += i37 * i37;
            }
            double dSqrt = Math.sqrt(i26 / size);
            if (iMax <= 25) {
                eVarA = e.f270150g;
            } else if (i17 <= 45) {
                eVarA = dSqrt < ((double) i19) * 0.1d ? e.f270151h : e.f270152i;
            } else if (i17 > 450 && dSqrt > i19 * 0.5d) {
                eVarA = e.f270153m;
            }
        } else {
            i17 = 0;
            i18 = 0;
            i19 = 0;
            iMax = 0;
            i26 = 0;
        }
        int i38 = 0;
        if (size > 0) {
            i38 = ((f) arrayList.get(0)).f270158b;
            if (i38 >= 10) {
                eVarA = e.f270148e.a(Math.max(eVarA.f270156d, 5));
            } else if (i38 >= 3) {
                eVarA = e.f270148e.a(Math.max(eVarA.f270156d, 4));
            } else if (i38 > 1) {
                eVarA = e.f270148e.a(Math.max(eVarA.f270156d, 3));
            }
        }
        if (f270164g && i38 > 0) {
            m2.j("MicroMsg.Live.FLVNetworkInfo", "Poor network from mars, lastRTT:" + f270163f + ", preQuality:" + eVarA, null);
            eVarA = e.f270148e.a(Math.max(eVarA.f270156d, 4));
        }
        if (w4.i(a3.f181960a) == -1) {
            m2.j("MicroMsg.Live.FLVNetworkInfo", "network down, lastRTT:" + f270163f + ", preQuality:" + eVarA, null);
            eVarA = e.f270154n;
        }
        oh5.g gVar = f270166i;
        c cVar = (c) ((HashMap) ((n) gVar).getValue()).get(Integer.valueOf(i16));
        if (cVar == null) {
            cVar = new c();
        }
        o.g(eVarA, "<set-?>");
        ((HashMap) ((n) gVar).getValue()).put(Integer.valueOf(i16), cVar);
        m2.j("MicroMsg.Live.FLVNetworkInfo", "videoQualityLevel:" + i16 + ",cnt:" + size + ", blockCnt:" + i38 + ", quality:" + eVarA + ", maxJitter:" + iMax + ", avgJitter:" + i17 + ", avgSpeed:" + i18 + ", avgFps:" + i19 + ", fpsVar:" + i26, null);
        return eVarA;
    }
}
