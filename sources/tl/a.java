package tl;

import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import com.tencent.mm.R;
import com.tencent.mm.protocal.GeneralControlWrapper;
import com.tencent.mm.protocal.JsapiPermissionWrapper;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.widget.dialog.a0;
import com.tencent.mm.ui.widget.dialog.g0;
import com.tencent.mm.ui.widget.dialog.r1;
import com.tencent.mm.ui.widget.dialog.t1;
import rg0.j1;
import tw4.e1;
import tw4.p0;
import tw4.u7;

/* loaded from: classes9.dex */
public class a {

    /* renamed from: a */
    public String f365351a;

    /* renamed from: b */
    public String f365352b;

    /* renamed from: c */
    public int f365353c;

    /* renamed from: d */
    public String f365354d;

    /* renamed from: e */
    public int f365355e;

    /* renamed from: f */
    public i f365356f;

    /* JADX WARN: Removed duplicated region for block: B:26:0x0007  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static tl.a b(java.lang.String r9) {
        /*
            Method dump skipped, instructions count: 283
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: tl.a.b(java.lang.String):tl.a");
    }

    public final void a(Context context, String str) {
        Intent intent = new Intent();
        intent.putExtra("rawUrl", str);
        intent.putExtra("showShare", false);
        intent.putExtra("show_bottom", false);
        intent.putExtra("needRedirect", false);
        intent.putExtra("hardcode_jspermission", JsapiPermissionWrapper.f181713h);
        intent.putExtra("hardcode_general_ctrl", GeneralControlWrapper.f181710e);
        if (!j1.a()) {
            intent.putExtra("neverGetA8Key", true);
        }
        oq4.l.j(context, "webview", ".ui.tools.WebViewUI", intent, null);
    }

    public boolean c(Context context, final DialogInterface.OnClickListener onClickListener, final DialogInterface.OnClickListener onClickListener2) {
        if (this.f365353c == 8 && !x8.K0(this.f365351a)) {
            a(context, this.f365351a);
            return true;
        }
        int i16 = this.f365353c;
        if (i16 != 3 && i16 != 4) {
            if (i16 != 1) {
                if (i16 == 5) {
                    e1.r(context, this.f365352b, this.f365354d);
                    return true;
                }
                if (i16 != 10) {
                    return false;
                }
                u7.g(context, this.f365352b);
                return true;
            }
            final r1 r1Var = new r1(context);
            r1Var.t(this.f365354d);
            r1Var.g(this.f365352b);
            r1Var.n(context.getString(R.string.x1));
            r1Var.l(new t1() { // from class: tl.a$$d
                @Override // com.tencent.mm.ui.widget.dialog.t1
                public final void a(boolean z16, String str) {
                    DialogInterface.OnClickListener onClickListener3 = onClickListener;
                    if (onClickListener3 != null) {
                        onClickListener3.onClick(r1Var.f198589c, -1);
                    }
                }
            });
            r1Var.a(true);
            r1Var.o();
            return true;
        }
        i iVar = this.f365356f;
        String string = iVar.f365389f;
        String string2 = iVar.f365390g;
        if (x8.K0(string) && x8.K0(string2)) {
            string = context.getString(this.f365353c == 3 ? R.string.zu : R.string.x1);
            string2 = context.getString(this.f365353c == 3 ? R.string.wx : R.string.sg);
        }
        if (x8.K0(string) || x8.K0(string2)) {
            final boolean zK0 = x8.K0(string);
            final r1 r1Var2 = new r1(context);
            r1Var2.t(this.f365354d);
            r1Var2.g(this.f365352b);
            if (!zK0) {
                string2 = string;
            }
            r1Var2.n(string2);
            r1Var2.l(new t1() { // from class: tl.a$$a
                @Override // com.tencent.mm.ui.widget.dialog.t1
                public final void a(boolean z16, String str) {
                    boolean z17 = zK0;
                    r1 r1Var3 = r1Var2;
                    if (z17) {
                        DialogInterface.OnClickListener onClickListener3 = onClickListener;
                        if (onClickListener3 != null) {
                            onClickListener3.onClick(r1Var3.f198589c, -1);
                            return;
                        }
                        return;
                    }
                    DialogInterface.OnClickListener onClickListener4 = onClickListener2;
                    if (onClickListener4 != null) {
                        onClickListener4.onClick(r1Var3.f198589c, -2);
                    }
                }
            });
            r1Var2.o();
            return true;
        }
        if (this.f365356f.f365387d != 1) {
            final r1 r1Var3 = new r1(context);
            r1Var3.t(this.f365354d);
            r1Var3.g(this.f365352b);
            r1Var3.n(context.getString(R.string.x1));
            r1Var3.l(new t1() { // from class: tl.a$$b
                @Override // com.tencent.mm.ui.widget.dialog.t1
                public final void a(boolean z16, String str) {
                    DialogInterface.OnClickListener onClickListener3 = onClickListener;
                    if (onClickListener3 != null) {
                        onClickListener3.onClick(r1Var3.f198589c, -1);
                    }
                }
            });
            r1Var3.j(string2);
            r1Var3.i(new t1() { // from class: tl.a$$c
                @Override // com.tencent.mm.ui.widget.dialog.t1
                public final void a(boolean z16, String str) {
                    DialogInterface.OnClickListener onClickListener3 = onClickListener;
                    if (onClickListener3 != null) {
                        onClickListener3.onClick(r1Var3.f198589c, -2);
                    }
                }
            });
            r1Var3.a(true);
            r1Var3.o();
            return true;
        }
        String str = this.f365354d;
        String str2 = this.f365352b;
        b bVar = new b(this, onClickListener, context, onClickListener2);
        if (context == null) {
            return true;
        }
        r1 r1Var4 = new r1(context);
        if (str == null) {
            str = "";
        }
        r1Var4.t(str);
        if (str2 == null) {
            str2 = "";
        }
        r1Var4.g(str2);
        if (string == null) {
            string = "";
        }
        r1Var4.n(string);
        r1Var4.a(true);
        r1Var4.f198587a.f198396b.G = null;
        r1Var4.b(bVar);
        r1Var4.o();
        return true;
    }

    public boolean d(Context context, DialogInterface.OnDismissListener onDismissListener) {
        String str = this.f365352b;
        String str2 = this.f365354d;
        if ((context instanceof Activity) && ((Activity) context).isFinishing()) {
            return true;
        }
        com.tencent.mm.ui.widget.dialog.a aVar = new com.tencent.mm.ui.widget.dialog.a();
        aVar.f198315a = str2;
        aVar.f198335s = str;
        aVar.H = onDismissListener;
        aVar.A = false;
        aVar.f198338v = c05.b.a(context).getString(R.string.x1);
        aVar.E = new p0();
        g0 g0Var = new g0(context, R.style.wd);
        g0Var.e(aVar);
        a0 a0Var = aVar.f198329m;
        if (a0Var != null) {
            a0Var.a(g0Var.f198412r);
        }
        g0Var.show();
        e1.a(context, g0Var);
        return true;
    }
}
