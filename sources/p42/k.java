package p42;

import android.content.Context;
import com.tencent.mm.plugin.finder.extension.reddot.render.RenderView;
import com.tencent.mm.plugin.finder.storage.a20;
import com.tencent.mm.plugin.finder.storage.g20;
import com.tencent.mm.plugin.finder.storage.k80;
import com.tencent.mm.plugin.finder.storage.oc0;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import wq4.lq2;
import wq4.vf4;
import wq4.yc5;
import wq4.zc5;

/* loaded from: classes9.dex */
public final class k implements h {

    /* renamed from: a, reason: collision with root package name */
    public final Context f324289a;

    /* renamed from: b, reason: collision with root package name */
    public final oh5.g f324290b;

    /* renamed from: c, reason: collision with root package name */
    public e f324291c;

    /* renamed from: d, reason: collision with root package name */
    public RenderView f324292d;

    /* renamed from: e, reason: collision with root package name */
    public lq2 f324293e;

    /* renamed from: f, reason: collision with root package name */
    public List f324294f;

    public k(Context context) {
        kotlin.jvm.internal.o.g(context, "context");
        this.f324289a = context;
        this.f324290b = oh5.h.a(j.f324267d);
    }

    public List a(lq2 renderTmpl) {
        LinkedList linkedList;
        zc5 zc5Var;
        LinkedList linkedList2;
        kotlin.jvm.internal.o.g(renderTmpl, "renderTmpl");
        vf4 vf4Var = renderTmpl.f404321g;
        LinkedList linkedList3 = vf4Var != null ? vf4Var.f412468d : null;
        boolean z16 = !(linkedList3 == null || linkedList3.isEmpty());
        if (z16) {
            linkedList = new LinkedList();
            vf4 vf4Var2 = renderTmpl.f404321g;
            if (vf4Var2 != null && (linkedList2 = vf4Var2.f412468d) != null) {
                Iterator it = linkedList2.iterator();
                while (it.hasNext()) {
                    linkedList.addAll(((yc5) it.next()).f415107e);
                }
            }
        } else {
            linkedList = renderTmpl.f404318d;
        }
        m2.j("Finder.Renderer", "analysisNodes isMultiLevelDslRender=" + z16 + " nodes:" + linkedList.size(), null);
        LinkedList linkedList4 = new LinkedList();
        Iterator it5 = linkedList.iterator();
        while (true) {
            l lVar = null;
            while (it5.hasNext()) {
                zc5Var = (zc5) it5.next();
                if (zc5Var.f415925d == 3) {
                    break;
                }
                l lVar2 = lVar;
                if (lVar2 != null) {
                    lVar2.f324298b.add(zc5Var);
                } else {
                    lVar = new l();
                    lVar.f324298b.add(zc5Var);
                    linkedList4.add(lVar);
                }
            }
            m2.j("Finder.Renderer", "analysisNodes contextList :" + linkedList4.size(), null);
            return linkedList4;
            l lVar3 = new l();
            lVar3.f324297a = zc5Var;
            linkedList4.add(lVar3);
        }
    }

    public boolean b() {
        return (oc0.f120146a.D() ? ((Number) g20.f(g20.f119691a, a20.f118939a, "\u53d1\u73b0\u9875\u53f3\u4fa7DSL\u7ea2\u70b9\u6700\u5927\u5bbd\u5ea6\u662f\u5426\u8003\u8651\u5de6\u4fa7\u6570\u5b57\u7ea2\u70b9\u5bbd\u5ea6", iw1.c0.clicfg_finder_entrance_cal_width_with_mention_entrance, 1, false, k80.f119914d, 8, null)).intValue() : ((Number) ((o32.g) ((oh5.n) oc0.f120167r).getValue()).p()).intValue()) == 1;
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x0070  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean c(p42.e r12, java.util.List r13) {
        /*
            r11 = this;
            java.lang.String r0 = "renderParam"
            kotlin.jvm.internal.o.g(r12, r0)
            java.lang.String r0 = "contextList"
            kotlin.jvm.internal.o.g(r13, r0)
            p42.e r0 = r11.f324291c
            boolean r0 = kotlin.jvm.internal.o.b(r0, r12)
            r1 = 1
            if (r0 != 0) goto L15
            return r1
        L15:
            p42.e r0 = r11.f324291c
            r2 = 0
            if (r0 == 0) goto L22
            int r0 = r0.f324239a
            int r12 = r12.f324239a
            if (r0 != r12) goto L22
            r12 = r1
            goto L23
        L22:
            r12 = r2
        L23:
            if (r12 != 0) goto L26
            return r1
        L26:
            java.util.List r12 = r11.f324294f
            java.lang.String r0 = "Finder.Renderer"
            r3 = 0
            if (r12 == 0) goto Lda
            int r4 = r12.size()
            int r5 = r13.size()
            if (r4 != r5) goto Ld9
            int r4 = r12.size()
            r5 = r2
        L3c:
            if (r5 >= r4) goto Ld6
            java.lang.Object r6 = r12.get(r5)
            p42.i r6 = (p42.i) r6
            java.lang.Object r7 = r13.get(r5)
            p42.l r6 = (p42.l) r6
            r6.getClass()
            if (r6 != r7) goto L50
            goto L70
        L50:
            boolean r8 = r7 instanceof p42.l
            if (r8 != 0) goto L55
            goto L6e
        L55:
            p42.l r7 = (p42.l) r7
            oy0.e r8 = oy0.f.f323081a
            wq4.zc5 r9 = r6.f324297a
            wq4.zc5 r10 = r7.f324297a
            boolean r9 = r8.a(r9, r10)
            if (r9 != 0) goto L64
            goto L6e
        L64:
            java.util.LinkedList r6 = r6.f324298b
            java.util.LinkedList r7 = r7.f324298b
            boolean r6 = r8.b(r6, r7)
            if (r6 != 0) goto L70
        L6e:
            r6 = r2
            goto L71
        L70:
            r6 = r1
        L71:
            oh5.g r7 = r11.f324290b
            java.lang.String r8 = " new:"
            if (r6 != 0) goto La5
            oh5.n r7 = (oh5.n) r7
            java.lang.Object r2 = r7.getValue()
            java.lang.Boolean r2 = (java.lang.Boolean) r2
            boolean r2 = r2.booleanValue()
            if (r2 == 0) goto La4
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r4 = "isShouldUpdate diff ori:"
            r2.<init>(r4)
            java.lang.Object r12 = r12.get(r5)
            r2.append(r12)
            r2.append(r8)
            java.lang.Object r12 = r13.get(r5)
            r2.append(r12)
            java.lang.String r12 = r2.toString()
            com.tencent.mm.sdk.platformtools.m2.j(r0, r12, r3)
        La4:
            return r1
        La5:
            oh5.n r7 = (oh5.n) r7
            java.lang.Object r6 = r7.getValue()
            java.lang.Boolean r6 = (java.lang.Boolean) r6
            boolean r6 = r6.booleanValue()
            if (r6 == 0) goto Ld2
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            java.lang.String r7 = "isShouldUpdate same ori:"
            r6.<init>(r7)
            java.lang.Object r7 = r12.get(r5)
            r6.append(r7)
            r6.append(r8)
            java.lang.Object r7 = r13.get(r5)
            r6.append(r7)
            java.lang.String r6 = r6.toString()
            com.tencent.mm.sdk.platformtools.m2.j(r0, r6, r3)
        Ld2:
            int r5 = r5 + 1
            goto L3c
        Ld6:
            oh5.f0 r12 = oh5.f0.f319900a
            goto Ldb
        Ld9:
            return r1
        Lda:
            r12 = r3
        Ldb:
            if (r12 != 0) goto Lde
            return r1
        Lde:
            java.lang.String r12 = "isShouldUpdate false"
            com.tencent.mm.sdk.platformtools.m2.j(r0, r12, r3)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: p42.k.c(p42.e, java.util.List):boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:46:0x00a8  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0105  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0108  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public android.view.ViewGroup d(java.lang.CharSequence r19, p42.e r20, java.util.List r21, wq4.lq2 r22, p42.b r23) {
        /*
            Method dump skipped, instructions count: 438
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p42.k.d(java.lang.CharSequence, p42.e, java.util.List, wq4.lq2, p42.b):android.view.ViewGroup");
    }
}
