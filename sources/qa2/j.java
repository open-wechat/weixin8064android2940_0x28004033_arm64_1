package qa2;

import android.content.Context;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.ui.widget.dialog.i1;
import kotlin.jvm.internal.h0;

/* loaded from: classes3.dex */
public final class j {

    /* renamed from: a */
    public static final j f334069a = new j();

    public final i1 a(i1 i1Var, Context context, di5.a confirmSurfaceBlock) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(confirmSurfaceBlock, "confirmSurfaceBlock");
        h0 h0Var = new h0();
        h0Var.f292782d = i1Var;
        if (i1Var == null) {
            i1 i1Var2 = new i1(context, 1, true);
            h0Var.f292782d = i1Var2;
            i1Var2.L1 = true;
        }
        i1 i1Var3 = (i1) h0Var.f292782d;
        if (i1Var3 != null) {
            i1Var3.U1 = false;
        }
        TextView textView = new TextView(context);
        textView.setGravity(17);
        textView.setHeight(is4.a.b(context, 56));
        textView.setTextSize(12.0f);
        textView.setTextColor(context.getResources().getColor(R.color.FG_1));
        textView.setText(context.getResources().getString(R.string.d6p));
        i1 i1Var4 = (i1) h0Var.f292782d;
        if (i1Var4 != null) {
            i1Var4.r(textView, false);
        }
        Object obj = h0Var.f292782d;
        i1 i1Var5 = (i1) obj;
        if (i1Var5 != null) {
            i1Var5.f198461i = new a(h0Var, 0, context);
        }
        i1 i1Var6 = (i1) obj;
        if (i1Var6 != null) {
            i1Var6.f198469q = new b(0, h0Var, confirmSurfaceBlock);
        }
        i1 i1Var7 = (i1) obj;
        if (i1Var7 != null) {
            i1Var7.p(new c(h0Var));
        }
        i1 i1Var8 = (i1) h0Var.f292782d;
        if (i1Var8 != null) {
            i1Var8.u();
        }
        Object obj2 = h0Var.f292782d;
        kotlin.jvm.internal.o.d(obj2);
        return (i1) obj2;
    }

    public final i1 b(i1 i1Var, Context context, String textString, di5.a confirmSurfaceBlock) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(textString, "textString");
        kotlin.jvm.internal.o.g(confirmSurfaceBlock, "confirmSurfaceBlock");
        h0 h0Var = new h0();
        h0Var.f292782d = i1Var;
        if (i1Var == null) {
            i1 i1Var2 = new i1(context, 1, true);
            h0Var.f292782d = i1Var2;
            i1Var2.L1 = true;
        }
        Object obj = h0Var.f292782d;
        i1 i1Var3 = (i1) obj;
        if (i1Var3 != null) {
            i1Var3.U1 = false;
        }
        i1 i1Var4 = (i1) obj;
        if (i1Var4 != null) {
            i1Var4.f198461i = new d(h0Var, 0, context, textString);
        }
        i1 i1Var5 = (i1) obj;
        if (i1Var5 != null) {
            i1Var5.f198469q = new e(0, h0Var, confirmSurfaceBlock);
        }
        i1 i1Var6 = (i1) obj;
        if (i1Var6 != null) {
            i1Var6.p(new f(h0Var));
        }
        i1 i1Var7 = (i1) h0Var.f292782d;
        if (i1Var7 != null) {
            i1Var7.u();
        }
        Object obj2 = h0Var.f292782d;
        kotlin.jvm.internal.o.d(obj2);
        return (i1) obj2;
    }

    public final i1 c(i1 i1Var, Context context, di5.a confirmSurfaceBlock) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(confirmSurfaceBlock, "confirmSurfaceBlock");
        h0 h0Var = new h0();
        h0Var.f292782d = i1Var;
        if (i1Var == null) {
            i1 i1Var2 = new i1(context, 1, true);
            h0Var.f292782d = i1Var2;
            i1Var2.L1 = true;
        }
        Object obj = h0Var.f292782d;
        i1 i1Var3 = (i1) obj;
        if (i1Var3 != null) {
            i1Var3.U1 = false;
        }
        i1 i1Var4 = (i1) obj;
        if (i1Var4 != null) {
            i1Var4.f198461i = new g(h0Var, 0, context);
        }
        i1 i1Var5 = (i1) obj;
        if (i1Var5 != null) {
            i1Var5.f198469q = new h(0, h0Var, confirmSurfaceBlock);
        }
        i1 i1Var6 = (i1) obj;
        if (i1Var6 != null) {
            i1Var6.p(new i(h0Var));
        }
        i1 i1Var7 = (i1) h0Var.f292782d;
        if (i1Var7 != null) {
            i1Var7.u();
        }
        Object obj2 = h0Var.f292782d;
        kotlin.jvm.internal.o.d(obj2);
        return (i1) obj2;
    }

    /* JADX WARN: Removed duplicated region for block: B:115:0x010d  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x0113  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean d(java.lang.String r18, android.content.Context r19, aj0.c r20, com.tencent.mm.plugin.finder.live.plugin.i r21, int r22, ei0.v0 r23, java.lang.Integer r24, s92.a r25) {
        /*
            Method dump skipped, instructions count: 377
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: qa2.j.d(java.lang.String, android.content.Context, aj0.c, com.tencent.mm.plugin.finder.live.plugin.i, int, ei0.v0, java.lang.Integer, s92.a):boolean");
    }
}
