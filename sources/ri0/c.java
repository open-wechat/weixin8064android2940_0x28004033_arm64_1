package ri0;

import com.tencent.mm.autogen.mmdata.rpt.WeVisionBaseDataStruct;
import java.util.List;
import wm4.k4;

/* loaded from: classes13.dex */
public final class c {

    /* renamed from: a */
    public final boolean f346125a;

    /* renamed from: b */
    public int f346126b;

    /* renamed from: c */
    public lm0.c f346127c;

    /* renamed from: d */
    public int f346128d;

    /* renamed from: e */
    public int f346129e;

    /* renamed from: f */
    public lc0.y f346130f;

    /* renamed from: g */
    public int f346131g = -1;

    /* renamed from: h */
    public boolean f346132h;

    public c(boolean z16) {
        this.f346125a = z16;
    }

    public final void a(int i16) {
        if (i16 == 0) {
            lc0.y yVar = this.f346130f;
            kotlin.jvm.internal.o.e(yVar, "null cannot be cast to non-null type com.tencent.mm.feature.xlabeffect.api.IXLabEffectReport");
            WeVisionBaseDataStruct weVisionBaseDataStruct = ((k4) ((lc0.z) yVar)).F;
            if (weVisionBaseDataStruct != null) {
                weVisionBaseDataStruct.f60017d = 3;
                return;
            }
            return;
        }
        if (i16 == 1) {
            lc0.y yVar2 = this.f346130f;
            kotlin.jvm.internal.o.e(yVar2, "null cannot be cast to non-null type com.tencent.mm.feature.xlabeffect.api.IXLabEffectReport");
            WeVisionBaseDataStruct weVisionBaseDataStruct2 = ((k4) ((lc0.z) yVar2)).F;
            if (weVisionBaseDataStruct2 != null) {
                weVisionBaseDataStruct2.f60017d = 0;
                return;
            }
            return;
        }
        lc0.y yVar3 = this.f346130f;
        kotlin.jvm.internal.o.e(yVar3, "null cannot be cast to non-null type com.tencent.mm.feature.xlabeffect.api.IXLabEffectReport");
        WeVisionBaseDataStruct weVisionBaseDataStruct3 = ((k4) ((lc0.z) yVar3)).F;
        if (weVisionBaseDataStruct3 != null) {
            weVisionBaseDataStruct3.f60017d = -1;
        }
    }

    public final void b() {
        vi0.h hVarA;
        List<vi0.i> list;
        ((com.tencent.mm.feature.finder.live.k1) ((s00.r0) bv4.n0.c(s00.r0.class))).getClass();
        int iC = qb2.d.f334249a.c();
        vi0.d0 d0Var = vi0.d0.f381965a;
        vi0.k kVar = vi0.d0.f381967c;
        if (kVar == null || (hVarA = kVar.a(iC)) == null || (list = hVarA.f381996g) == null) {
            return;
        }
        for (vi0.i iVar : list) {
            bv4.m mVarC = bv4.n0.c(s00.r0.class);
            kotlin.jvm.internal.o.f(mVarC, "getService(...)");
            String beautyId = iVar.f382003a;
            kotlin.jvm.internal.o.g(beautyId, "beautyId");
            c(iVar, qb2.d.f334249a.b(iC, beautyId, 0));
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException
     */
    /* JADX WARN: Removed duplicated region for block: B:204:0x0119  */
    /* JADX WARN: Removed duplicated region for block: B:248:0x0204  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void c(vi0.i r14, int r15) {
        /*
            Method dump skipped, instructions count: 622
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: ri0.c.c(vi0.i, int):void");
    }
}
