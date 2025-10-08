package nz4;

import android.widget.Button;
import android.widget.TextView;
import nt0.kc;

/* loaded from: classes10.dex */
public final class t0 {

    /* renamed from: a, reason: collision with root package name */
    public final Button f315754a;

    /* renamed from: b, reason: collision with root package name */
    public final TextView f315755b;

    /* renamed from: c, reason: collision with root package name */
    public final g73.f f315756c;

    /* renamed from: d, reason: collision with root package name */
    public final hl.v f315757d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f315758e;

    public t0(Button button, TextView textView, g73.f fVar, hl.v vVar) {
        this.f315754a = button;
        this.f315755b = textView;
        this.f315756c = fVar;
        this.f315757d = vVar;
        if (textView != null) {
            int iB = ((com.tencent.mm.plugin.zero.a) ((eo4.e) rg0.j1.s(eo4.e.class))).b().b("MsgFileExpiredInterval", 432000);
            kotlin.jvm.internal.o.d(fVar);
            if (((int) Math.floor(((iB - kc.f(fVar.getLong(fVar.f236587d + 2) / 1000)) * 1.0d) / 86400)) >= 1) {
                if (textView == null) {
                    return;
                }
                textView.setText("");
            } else {
                if (textView == null) {
                    return;
                }
                textView.setText("");
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0024  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x006d  */
    /* JADX WARN: Type inference failed for: r5v12 */
    /* JADX WARN: Type inference failed for: r5v13 */
    /* JADX WARN: Type inference failed for: r5v15 */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v3 */
    /* JADX WARN: Type inference failed for: r5v8 */
    /* JADX WARN: Type inference failed for: r6v0 */
    /* JADX WARN: Type inference failed for: r6v1 */
    /* JADX WARN: Type inference failed for: r6v8 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void a(int r9) {
        /*
            r8 = this;
            android.widget.Button r0 = r8.f315754a
            if (r0 != 0) goto L5
            goto L8
        L5:
            r0.setVisibility(r9)
        L8:
            android.widget.TextView r1 = r8.f315755b
            r2 = 1
            r3 = 0
            r4 = 0
            if (r1 == 0) goto L24
            java.lang.CharSequence r5 = r1.getText()
            java.lang.String r5 = r5.toString()
            int r5 = r5.length()
            if (r5 <= 0) goto L1f
            r5 = r2
            goto L20
        L1f:
            r5 = r4
        L20:
            if (r5 == 0) goto L24
            r5 = r1
            goto L25
        L24:
            r5 = r3
        L25:
            if (r5 != 0) goto L28
            goto L2b
        L28:
            r5.setVisibility(r9)
        L2b:
            if (r1 == 0) goto L37
            int r5 = r1.getVisibility()
            r6 = 8
            if (r5 != r6) goto L37
            r5 = r2
            goto L38
        L37:
            r5 = r4
        L38:
            if (r5 == 0) goto L8f
            hl.v r5 = r8.f315757d
            if (r5 == 0) goto L4c
            android.widget.TextView r6 = r5.j()
            if (r6 == 0) goto L4c
            int r6 = r6.getVisibility()
            if (r6 != 0) goto L4c
            r6 = r2
            goto L4d
        L4c:
            r6 = r4
        L4d:
            if (r6 != 0) goto La3
            if (r5 == 0) goto L6d
            android.widget.TextView r6 = r5.f263003p
            if (r6 != 0) goto L62
            android.view.View r6 = r5.f262988a
            r7 = 2131304124(0x7f091ebc, float:1.8226382E38)
            android.view.View r6 = r6.findViewById(r7)
            android.widget.TextView r6 = (android.widget.TextView) r6
            r5.f263003p = r6
        L62:
            android.widget.TextView r5 = r5.f263003p
            if (r5 == 0) goto L6d
            int r5 = r5.getVisibility()
            if (r5 != r9) goto L6d
            goto L6e
        L6d:
            r2 = r4
        L6e:
            if (r2 != 0) goto La3
            if (r0 == 0) goto L77
            android.view.ViewGroup$LayoutParams r9 = r0.getLayoutParams()
            goto L78
        L77:
            r9 = r3
        L78:
            java.lang.String r0 = "null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams"
            kotlin.jvm.internal.o.e(r9, r0)
            android.widget.LinearLayout$LayoutParams r9 = (android.widget.LinearLayout.LayoutParams) r9
            if (r1 == 0) goto L85
            android.content.Context r3 = r1.getContext()
        L85:
            r0 = 2131165401(0x7f0700d9, float:1.7945018E38)
            int r0 = is4.a.h(r3, r0)
            r9.bottomMargin = r0
            goto La3
        L8f:
            if (r0 == 0) goto L96
            android.view.ViewGroup$LayoutParams r9 = r0.getLayoutParams()
            goto L97
        L96:
            r9 = r3
        L97:
            boolean r0 = r9 instanceof android.widget.LinearLayout.LayoutParams
            if (r0 == 0) goto L9e
            r3 = r9
            android.widget.LinearLayout$LayoutParams r3 = (android.widget.LinearLayout.LayoutParams) r3
        L9e:
            if (r3 != 0) goto La1
            goto La3
        La1:
            r3.bottomMargin = r4
        La3:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: nz4.t0.a(int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0063  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void b(boolean r6, java.lang.String r7) {
        /*
            r5 = this;
            r0 = 1
            java.lang.Object[] r1 = new java.lang.Object[r0]
            r2 = 0
            g73.f r3 = r5.f315756c
            if (r3 == 0) goto L14
            int r4 = r3.f236587d
            int r4 = r4 + r2
            long r3 = r3.getLong(r4)
            java.lang.Long r3 = java.lang.Long.valueOf(r3)
            goto L15
        L14:
            r3 = 0
        L15:
            r1[r2] = r3
            java.lang.String r3 = "MicroMsg.File.FilePageLogicUIC"
            java.lang.String r4 = "showErrorTip overtime %s"
            com.tencent.mm.sdk.platformtools.m2.j(r3, r4, r1)
            android.widget.Button r1 = r5.f315754a
            if (r1 != 0) goto L24
            goto L28
        L24:
            r3 = 4
            r1.setVisibility(r3)
        L28:
            android.widget.TextView r1 = r5.f315755b
            if (r1 != 0) goto L2d
            goto L30
        L2d:
            r1.setVisibility(r2)
        L30:
            if (r6 == 0) goto L3b
            if (r1 == 0) goto L79
            r6 = 2131761418(0x7f10190a, float:1.9153884E38)
            r1.setText(r6)
            goto L79
        L3b:
            if (r1 == 0) goto L43
            r6 = 2131761419(0x7f10190b, float:1.9153886E38)
            r1.setText(r6)
        L43:
            if (r7 == 0) goto L63
            java.nio.charset.Charset r6 = java.nio.charset.StandardCharsets.UTF_8
            java.lang.String r2 = "UTF_8"
            kotlin.jvm.internal.o.f(r6, r2)
            byte[] r6 = r7.getBytes(r6)
            java.lang.String r7 = "getBytes(...)"
            kotlin.jvm.internal.o.f(r6, r7)
            int r6 = r6.length
            r7 = 255(0xff, float:3.57E-43)
            if (r6 <= r7) goto L63
            if (r1 == 0) goto L79
            r6 = 2131761427(0x7f101913, float:1.9153902E38)
            r1.setText(r6)
            goto L79
        L63:
            ql3.f r6 = ql3.f.INSTANCE
            r7 = 3
            java.lang.Integer r7 = java.lang.Integer.valueOf(r7)
            r2 = 5000(0x1388, float:7.006E-42)
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            java.lang.Object[] r7 = new java.lang.Object[]{r7, r2}
            r2 = 31328(0x7a60, float:4.39E-41)
            r6.c(r2, r7)
        L79:
            if (r1 == 0) goto L8d
            android.content.res.Resources r6 = r1.getResources()
            if (r6 == 0) goto L8d
            r7 = 2131100099(0x7f0601c3, float:1.781257E38)
            int r6 = r6.getColor(r7)
            if (r1 == 0) goto L8d
            r1.setTextColor(r6)
        L8d:
            boolean r6 = r5.f315758e
            if (r6 != 0) goto L93
            r5.f315758e = r0
        L93:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: nz4.t0.b(boolean, java.lang.String):void");
    }
}
