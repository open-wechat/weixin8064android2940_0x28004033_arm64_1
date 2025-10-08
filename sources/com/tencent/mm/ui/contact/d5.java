package com.tencent.mm.ui.contact;

import java.util.HashSet;
import java.util.List;

/* loaded from: classes7.dex */
public final class d5 extends n4 implements es2.x {

    /* renamed from: m */
    public final String f193731m;

    /* renamed from: n */
    public final HashSet f193732n;

    /* renamed from: o */
    public fs2.c f193733o;

    /* renamed from: p */
    public List f193734p;

    /* renamed from: q */
    public fs2.q f193735q;

    /* renamed from: r */
    public final oh5.g f193736r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d5(k4 ui6, String chatroom, int i16, boolean z16, HashSet blockSet) {
        super(ui6, z16, i16);
        kotlin.jvm.internal.o.g(ui6, "ui");
        kotlin.jvm.internal.o.g(chatroom, "chatroom");
        kotlin.jvm.internal.o.g(blockSet, "blockSet");
        this.f193731m = chatroom;
        this.f193732n = blockSet;
        this.f193736r = oh5.h.a(b5.f193683d);
    }

    @Override // es2.x
    public void H0(fs2.u uVar) {
        if (uVar != null) {
            if ((kotlin.jvm.internal.o.b(uVar.f233127b, this.f193733o) ? uVar : null) != null) {
                int i16 = uVar.f233128c;
                if (i16 == -3 || i16 == -2 || i16 == -1) {
                    this.f193734p = null;
                    this.f193735q = null;
                    h();
                    m4 m4Var = this.f194091i;
                    if (m4Var != null) {
                        m4Var.d4(uVar.f233129d.f233099a, getCount(), true);
                    }
                    notifyDataSetChanged();
                    return;
                }
                if (i16 != 0) {
                    return;
                }
                List resultList = uVar.f233130e;
                kotlin.jvm.internal.o.f(resultList, "resultList");
                fs2.w wVar = (fs2.w) ph5.n0.Y(resultList, 0);
                if (wVar != null) {
                    wVar.f233162v = uVar.f233129d;
                } else {
                    wVar = null;
                }
                this.f193734p = wVar != null ? wVar.f233154n : null;
                this.f193735q = wVar != null ? wVar.f233162v : null;
                h();
                m4 m4Var2 = this.f194091i;
                if (m4Var2 != null) {
                    m4Var2.d4(uVar.f233129d.f233099a, getCount(), true);
                }
                notifyDataSetChanged();
            }
        }
    }

    @Override // android.widget.Adapter
    public int getCount() {
        List list = this.f193734p;
        if (list != null) {
            return list.size();
        }
        return 0;
    }

    @Override // com.tencent.mm.ui.contact.o4
    public com.tencent.mm.ui.contact.item.d j(int i16) {
        fs2.k kVar;
        com.tencent.mm.ui.contact.item.m mVar = new com.tencent.mm.ui.contact.item.m(i16, this.f194114f);
        List list = this.f193734p;
        if (list != null && (kVar = (fs2.k) ph5.n0.Y(list, i16)) != null) {
            mVar.E = kVar;
            mVar.f193926q = this.f193731m;
            mVar.f193897z = this.f193735q;
        }
        return mVar;
    }

    @Override // com.tencent.mm.ui.contact.o4
    public void k() {
        fs2.c cVar = this.f193733o;
        if (cVar != null) {
            ((com.tencent.mm.plugin.fts.d0) ((es2.z) bv4.n0.c(es2.z.class))).ma(cVar);
            this.f193733o = null;
        }
        this.f193734p = null;
        this.f193735q = null;
        h();
    }

    @Override // com.tencent.mm.ui.contact.n4
    public void r() {
    }

    @Override // com.tencent.mm.ui.contact.n4
    public void s(String str, int[] iArr, boolean z16) {
        w(str);
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x0054  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void w(java.lang.String r7) {
        /*
            r6 = this;
            java.lang.Class<es2.z> r0 = es2.z.class
            r1 = 1
            r2 = 0
            r3 = 0
            if (r7 == 0) goto L54
            java.lang.CharSequence r4 = wk5.n0.q0(r7)
            java.lang.String r4 = r4.toString()
            int r4 = r4.length()
            if (r4 <= 0) goto L17
            r4 = r1
            goto L18
        L17:
            r4 = r2
        L18:
            if (r4 == 0) goto L1b
            goto L1c
        L1b:
            r7 = r3
        L1c:
            if (r7 == 0) goto L54
            fs2.t r4 = new fs2.t
            r4.<init>()
            java.lang.String r5 = r6.f193731m
            r4.f233112d = r5
            r4.f233111c = r7
            r7 = 12
            r4.f233110b = r7
            oh5.g r7 = r6.f193736r
            oh5.n r7 = (oh5.n) r7
            java.lang.Object r7 = r7.getValue()
            com.tencent.mm.sdk.platformtools.q3 r7 = (com.tencent.mm.sdk.platformtools.q3) r7
            r4.f233122n = r7
            r4.f233121m = r6
            java.util.HashSet r7 = r4.f233118j
            java.util.HashSet r5 = r6.f193732n
            r7.addAll(r5)
            bv4.m r7 = bv4.n0.c(r0)
            es2.z r7 = (es2.z) r7
            r5 = 2
            com.tencent.mm.plugin.fts.d0 r7 = (com.tencent.mm.plugin.fts.d0) r7
            fs2.c r7 = r7.ob(r5, r4)
            r6.f193733o = r7
            oh5.f0 r7 = oh5.f0.f319900a
            goto L55
        L54:
            r7 = r3
        L55:
            if (r7 != 0) goto L79
            fs2.c r7 = r6.f193733o
            if (r7 == 0) goto L68
            bv4.m r0 = bv4.n0.c(r0)
            es2.z r0 = (es2.z) r0
            com.tencent.mm.plugin.fts.d0 r0 = (com.tencent.mm.plugin.fts.d0) r0
            r0.ma(r7)
            r6.f193733o = r3
        L68:
            com.tencent.mm.ui.contact.m4 r7 = r6.f194091i
            if (r7 == 0) goto L71
            java.lang.String r0 = ""
            r7.d4(r0, r2, r1)
        L71:
            com.tencent.mm.ui.contact.c5 r7 = new com.tencent.mm.ui.contact.c5
            r7.<init>(r6)
            ah0.v.V(r7)
        L79:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.ui.contact.d5.w(java.lang.String):void");
    }
}
