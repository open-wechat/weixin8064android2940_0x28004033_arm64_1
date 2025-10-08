package lu4;

import android.content.Context;
import androidx.compose.ui.platform.a1;
import com.tencent.mapsdk.internal.km;
import j1.e1;
import j1.y0;
import j61.j2;
import n6.x;
import n6.y;

/* loaded from: classes12.dex */
public abstract class d {

    /* renamed from: a */
    public static boolean f300765a;

    public static final n6.s a(String imgPath, j1.o oVar, int i16) {
        kotlin.jvm.internal.o.g(imgPath, "imgPath");
        y0 y0Var = (y0) oVar;
        y0Var.U(-729792488);
        Object obj = e1.f275590a;
        v6.h hVar = new v6.h((Context) y0Var.i(a1.f6187b));
        hVar.f379156c = imgPath;
        hVar.f379169p = w6.g.FILL;
        hVar.f379171r = new y6.c(100, false, 2, null);
        hVar.f379171r = new y6.c(km.f31538e, false, 2, null);
        v6.j jVarA = hVar.a();
        y0Var.U(604400642);
        n6.s sVarA = x.a(jVarA, n6.c.a(y.f309127a, y0Var, 6), n6.d.f309074b, y0Var, j2.CTRL_INDEX, 0);
        y0Var.o(false);
        y0Var.o(false);
        return sVarA;
    }
}
