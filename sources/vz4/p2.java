package vz4;

import android.content.Context;
import android.text.TextUtils;
import com.tencent.mm.R;
import com.tencent.mm.plugin.msgquote.model.MsgQuoteItem;
import com.tencent.mm.storage.d8;
import com.tencent.mm.storage.i8;
import java.lang.ref.WeakReference;

/* loaded from: classes7.dex */
public class p2 implements d8 {

    /* renamed from: d, reason: collision with root package name */
    public final WeakReference f387733d;

    /* renamed from: e, reason: collision with root package name */
    public final int f387734e;

    /* renamed from: f, reason: collision with root package name */
    public final uy4.b f387735f;

    /* renamed from: g, reason: collision with root package name */
    public final MsgQuoteItem f387736g;

    public p2(i8 i8Var, nx4.p pVar) {
        this.f387733d = null;
        this.f387734e = 0;
        try {
            Context context = com.tencent.mm.sdk.platformtools.a3.f181960a;
            if (i8Var.P2()) {
                rn0.q qVarU = rn0.q.u(i8Var.X1());
                if (qVarU != null && !TextUtils.isEmpty(qVarU.f347499y)) {
                    String strB = au.a.b(qVarU.f347499y);
                    ((c30.i) ((d30.c0) bv4.n0.c(d30.c0.class))).getClass();
                    this.f387733d = new WeakReference(com.tencent.mm.modelimage.c2.ya().t4(strB, is4.a.g(context), context, R.drawable.bzt));
                }
            } else {
                String strLb = ((y40.b) ((p53.t0) bv4.n0.c(p53.t0.class))).lb(i8Var, i8Var.I0(), false);
                ((c30.i) ((d30.c0) bv4.n0.c(d30.c0.class))).getClass();
                this.f387733d = new WeakReference(com.tencent.mm.modelimage.c2.ya().t4(strLb, is4.a.g(context), context, R.drawable.bzt));
            }
            aw0.t2 t2VarG = aw0.b3.g(i8Var.I0());
            if (i8Var.getType() == 43 && t2VarG != null) {
                this.f387734e = t2VarG.f9972i;
            }
            uy4.b bVar = new uy4.b();
            this.f387735f = bVar;
            bVar.f376948r = uy4.a.f376934g;
            wn4.b bVar2 = new wn4.b();
            if (t2VarG != null && t2VarG.g() != null) {
                bVar2.fromXml(t2VarG.g());
                wn4.g gVarK = bVar2.k();
                if (gVarK != null && gVarK.o() > 0) {
                    bVar.m(bVar2.k());
                }
            }
            String str = pVar.f315289a;
            this.f387736g = zz4.g.c(bVar, str == null ? "" : str);
        } catch (Throwable th6) {
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.ChattingItemVideoMvvm", th6, "parse videoThumb err", new Object[0]);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x002d  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0074  */
    @Override // com.tencent.mm.storage.d8
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean U(java.lang.Object r7) {
        /*
            r6 = this;
            vz4.p2 r7 = (vz4.p2) r7
            r0 = 0
            r1 = 1
            java.lang.ref.WeakReference r2 = r6.f387733d
            if (r2 != 0) goto Ld
            java.lang.ref.WeakReference r3 = r7.f387733d
            if (r3 != 0) goto Ld
            goto L2d
        Ld:
            if (r2 == 0) goto L2f
            java.lang.ref.WeakReference r3 = r7.f387733d
            if (r3 != 0) goto L14
            goto L2f
        L14:
            java.lang.Object r3 = r2.get()
            if (r3 == 0) goto L2f
            java.lang.ref.WeakReference r3 = r7.f387733d
            java.lang.Object r4 = r3.get()
            if (r4 != 0) goto L23
            goto L2f
        L23:
            java.lang.Object r2 = r2.get()
            java.lang.Object r3 = r3.get()
            if (r2 != r3) goto L2f
        L2d:
            r2 = r1
            goto L30
        L2f:
            r2 = r0
        L30:
            if (r2 == 0) goto L7a
            int r2 = r7.f387734e
            int r3 = r6.f387734e
            if (r3 != r2) goto L7a
            uy4.b r2 = r7.f387735f
            com.tencent.mm.plugin.msgquote.model.MsgQuoteItem r7 = r7.f387736g
            uy4.b r3 = r6.f387735f
            com.tencent.mm.plugin.msgquote.model.MsgQuoteItem r4 = r6.f387736g
            if (r4 != 0) goto L49
            if (r3 != 0) goto L49
            if (r7 != 0) goto L49
            if (r2 != 0) goto L49
            goto L74
        L49:
            if (r4 == 0) goto L76
            if (r3 == 0) goto L76
            if (r7 == 0) goto L76
            if (r2 != 0) goto L52
            goto L76
        L52:
            wn4.g r5 = r3.k()
            if (r5 == 0) goto L6b
            wn4.g r5 = r2.k()
            if (r5 == 0) goto L6b
            wn4.g r3 = r3.k()
            wn4.g r2 = r2.k()
            boolean r2 = r3.compareContent(r2)
            goto L6c
        L6b:
            r2 = r0
        L6c:
            boolean r7 = r4.a(r7)
            if (r7 == 0) goto L76
            if (r2 == 0) goto L76
        L74:
            r7 = r1
            goto L77
        L76:
            r7 = r0
        L77:
            if (r7 == 0) goto L7a
            r0 = r1
        L7a:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: vz4.p2.U(java.lang.Object):boolean");
    }
}
