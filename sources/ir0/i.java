package ir0;

import com.tencent.maas.MJMaasCore;
import com.tencent.maas.model.MJTemplateMetadata;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import xq0.z3;

/* loaded from: classes6.dex */
public final class i implements MJMaasCore.TemplateServiceProvider {

    /* renamed from: a */
    public final int f272115a;

    /* renamed from: b */
    public final hi3.m f272116b;

    /* renamed from: c */
    public final hi3.q f272117c;

    /* renamed from: d */
    public List f272118d;

    /* renamed from: e */
    public final z3 f272119e;

    /* renamed from: f */
    public final Object f272120f;

    /* renamed from: g */
    public final Map f272121g;

    /* renamed from: h */
    public final Map f272122h;

    /* renamed from: i */
    public final List f272123i;

    /* renamed from: j */
    public boolean f272124j;

    public i(int i16, hi3.m followContext, hi3.q defaultTabItem, List defaultTabTemplateList, z3 z3Var) {
        kotlin.jvm.internal.o.g(followContext, "followContext");
        kotlin.jvm.internal.o.g(defaultTabItem, "defaultTabItem");
        kotlin.jvm.internal.o.g(defaultTabTemplateList, "defaultTabTemplateList");
        this.f272115a = i16;
        this.f272116b = followContext;
        this.f272117c = defaultTabItem;
        this.f272118d = defaultTabTemplateList;
        this.f272119e = z3Var;
        this.f272120f = new Object();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put(Long.valueOf(defaultTabItem.f261971a), this.f272118d);
        this.f272121g = linkedHashMap;
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        for (hi3.o oVar : this.f272118d) {
            linkedHashMap2.put(oVar.f261957b, oVar);
        }
        this.f272122h = linkedHashMap2;
        this.f272123i = new ArrayList();
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object a(hi3.q r10, kotlin.coroutines.Continuation r11) {
        /*
            Method dump skipped, instructions count: 311
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: ir0.i.a(hi3.q, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:44:0x0013  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0078  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object b(boolean r7, kotlin.coroutines.Continuation r8) {
        /*
            r6 = this;
            boolean r0 = r8 instanceof ir0.e
            if (r0 == 0) goto L13
            r0 = r8
            ir0.e r0 = (ir0.e) r0
            int r1 = r0.f272099f
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f272099f = r1
            goto L18
        L13:
            ir0.e r0 = new ir0.e
            r0.<init>(r6, r8)
        L18:
            java.lang.Object r8 = r0.f272097d
            uh5.a r1 = uh5.a.f373049d
            int r2 = r0.f272099f
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L36
            if (r2 == r4) goto L32
            if (r2 != r3) goto L2a
            kotlin.ResultKt.throwOnFailure(r8)
            goto L67
        L2a:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L32:
            kotlin.ResultKt.throwOnFailure(r8)
            goto L5b
        L36:
            kotlin.ResultKt.throwOnFailure(r8)
            java.lang.Class<iw1.e0> r8 = iw1.e0.class
            bv4.m r8 = bv4.n0.c(r8)
            iw1.e0 r8 = (iw1.e0) r8
            iw1.c0 r2 = iw1.c0.clicfg_finder_maas_shoot_fav_template_enabled
            r5 = 0
            oy1.e r8 = (oy1.e) r8
            int r8 = r8.sa(r2, r5)
            hi3.m r2 = r6.f272116b
            int r5 = r6.f272115a
            if (r8 != r4) goto L5c
            vj2.u r8 = vj2.u.f383463a
            r0.f272099f = r4
            java.lang.Object r8 = r8.j(r5, r2, r7, r0)
            if (r8 != r1) goto L5b
            return r1
        L5b:
            return r8
        L5c:
            vj2.u r8 = vj2.u.f383463a
            r0.f272099f = r3
            java.lang.Object r8 = r8.j(r5, r2, r7, r0)
            if (r8 != r1) goto L67
            return r1
        L67:
            java.lang.Iterable r8 = (java.lang.Iterable) r8
            java.util.ArrayList r7 = new java.util.ArrayList
            r7.<init>()
            java.util.Iterator r8 = r8.iterator()
        L72:
            boolean r0 = r8.hasNext()
            if (r0 == 0) goto L88
            java.lang.Object r0 = r8.next()
            r1 = r0
            hi3.q r1 = (hi3.q) r1
            boolean r1 = r1.f261974d
            r1 = r1 ^ r4
            if (r1 == 0) goto L72
            r7.add(r0)
            goto L72
        L88:
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: ir0.i.b(boolean, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x0019  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object c(hi3.q r17, kotlin.coroutines.Continuation r18) {
        /*
            Method dump skipped, instructions count: 392
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: ir0.i.c(hi3.q, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // com.tencent.maas.MJMaasCore.TemplateServiceProvider
    public MJTemplateMetadata onRequestTemplateMetadata(String templateID) {
        kotlin.jvm.internal.o.g(templateID, "templateID");
        synchronized (this.f272120f) {
            hi3.o oVar = (hi3.o) ((LinkedHashMap) this.f272122h).get(templateID);
            if (oVar == null) {
                m2.e("MicroMsg.MoreTemplateDataProvider", "onRequestTemplateMetadata >> no find ".concat(templateID), null);
                return null;
            }
            m2.j("MicroMsg.MoreTemplateDataProvider", "onRequestTemplateMetadata >> find it", null);
            return new MJTemplateMetadata(oVar.f261957b, oVar.f261960e, oVar.f261959d, 0L, 0L);
        }
    }
}
