package ot1;

import android.content.Context;
import android.view.View;
import com.tencent.mm.plugin.emoji.model.s0;
import com.tencent.mm.ui.widget.button.WeButton;

/* loaded from: classes10.dex */
public class g extends pt1.b {
    @Override // pt1.b
    public int c() {
        return 0;
    }

    @Override // pt1.b
    public int f() {
        return 0;
    }

    @Override // pt1.b
    public boolean g(int i16) {
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x0047  */
    @Override // pt1.b
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public android.view.View j(int r5, android.view.View r6, android.view.ViewGroup r7) {
        /*
            r4 = this;
            java.lang.Object r7 = r6.getTag()
            ot1.f r7 = (ot1.f) r7
            pt1.i r5 = r4.getItem(r5)
            if (r7 == 0) goto L73
            if (r5 != 0) goto Lf
            goto L73
        Lf:
            r0 = 0
            r5.f330609h = r0
            r5.f330610i = r0
            wq4.gg0 r5 = r5.f330603b
            if (r5 != 0) goto L19
            goto L73
        L19:
            java.lang.String r1 = r5.f399873f
            android.widget.TextView r2 = r7.f322232h
            r2.setText(r1)
            int r1 = r5.f399877m
            android.widget.TextView r2 = r7.f322234j
            if (r2 == 0) goto L47
            r2 = 4
            boolean r2 = pt1.g.b(r1, r2)
            if (r2 != 0) goto L35
            r2 = 8
            boolean r1 = pt1.g.b(r1, r2)
            if (r1 == 0) goto L36
        L35:
            r0 = 1
        L36:
            if (r0 != 0) goto L47
            android.widget.TextView r0 = r7.f322234j
            android.content.Context r1 = r7.f322250z
            r2 = 2131776655(0x7f10548f, float:1.9184788E38)
            java.lang.String r1 = r1.getString(r2)
            r0.setText(r1)
            goto L50
        L47:
            android.widget.TextView r0 = r7.f322234j
            if (r0 == 0) goto L50
            java.lang.String r1 = ""
            r0.setText(r1)
        L50:
            vu0.a r0 = vu0.a.b()
            java.lang.String r1 = r5.f399872e
            android.widget.ImageView r2 = r7.f322230f
            java.lang.String r3 = r5.f399871d
            wu0.g r3 = cu1.f.b(r3, r1)
            r0.h(r1, r2, r3)
            int r5 = r5.f399882r
            long r0 = (long) r5
            r2 = 1000(0x3e8, double:4.94E-321)
            long r0 = r0 * r2
            java.lang.String r5 = "yyyy-MM-dd"
            java.lang.String r5 = qp4.m1.g(r5, r0)
            android.widget.TextView r7 = r7.f322235k
            r7.setText(r5)
        L73:
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: ot1.g.j(int, android.view.View, android.view.ViewGroup):android.view.View");
    }

    @Override // pt1.b
    public int k() {
        return 0;
    }

    @Override // pt1.b
    public c l(Context context, View view) {
        f fVar = new f(this, context, view);
        s0 s0Var = this.f330589f;
        WeButton weButton = fVar.f322239o;
        if (weButton != null) {
            weButton.setOnClickListener(new a(fVar, s0Var));
        }
        WeButton weButton2 = fVar.f322241q;
        if (weButton2 != null) {
            weButton2.setOnClickListener(new b(fVar, s0Var));
        }
        return fVar;
    }

    @Override // pt1.b
    public void o(int i16) {
    }

    @Override // pt1.b
    public void p(int i16) {
    }

    @Override // pt1.b
    public void q(int i16) {
    }
}
