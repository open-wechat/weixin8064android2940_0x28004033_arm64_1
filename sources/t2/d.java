package t2;

import android.content.Context;
import android.content.res.Resources;
import androidx.compose.ui.platform.a1;
import j1.o;
import j1.y0;

/* loaded from: classes12.dex */
public abstract class d {
    public static final String a(int i16, o oVar, int i17) {
        y0 y0Var = (y0) oVar;
        y0Var.i(a1.f6186a);
        Resources resources = ((Context) y0Var.i(a1.f6187b)).getResources();
        kotlin.jvm.internal.o.f(resources, "LocalContext.current.resources");
        String string = resources.getString(i16);
        kotlin.jvm.internal.o.f(string, "resources.getString(id)");
        return string;
    }
}
