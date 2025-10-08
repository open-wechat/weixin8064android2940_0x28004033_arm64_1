package w55;

import android.content.Context;
import android.content.DialogInterface;
import com.tencent.mm.ui.widget.dialog.r1;
import com.tencent.mm.ui.widget.dialog.t1;

/* loaded from: classes7.dex */
public final class b {

    /* renamed from: a, reason: collision with root package name */
    public static final b f389067a = new b();

    public static void b(b bVar, Context context, String str, String str2, String str3, String str4, t1 t1Var, DialogInterface.OnCancelListener onCancelListener, int i16, Object obj) {
        if ((i16 & 32) != 0) {
            t1Var = null;
        }
        if ((i16 & 64) != 0) {
            onCancelListener = null;
        }
        bVar.getClass();
        if (context != null) {
            r1 r1Var = new r1(context);
            if (str == null) {
                str = "";
            }
            r1Var.t(str);
            if (str2 == null) {
                str2 = "";
            }
            r1Var.g(str2);
            if (str3 == null) {
                str3 = "";
            }
            r1Var.n(str3);
            r1Var.a(true);
            r1Var.f198587a.f198396b.G = onCancelListener;
            if (t1Var == null) {
                t1Var = new a(context, str4);
            }
            r1Var.b(t1Var);
            r1Var.o();
        }
    }

    public final boolean a(Context context, tl.a aVar) {
        tl.i iVar;
        if (aVar == null || aVar.f365353c != 4 || (iVar = aVar.f365356f) == null || iVar.f365387d != 1) {
            return false;
        }
        b(this, context, aVar.f365354d, aVar.f365352b, iVar.f365389f, aVar.f365351a, null, null, 64, null);
        return true;
    }
}
