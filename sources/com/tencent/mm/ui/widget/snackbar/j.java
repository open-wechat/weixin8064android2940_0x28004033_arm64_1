package com.tencent.mm.ui.widget.snackbar;

import android.content.Context;
import android.content.res.Resources;
import android.view.View;
import com.tencent.mm.R;
import y45.b4;
import y45.c4;

/* loaded from: classes6.dex */
public abstract class j {

    /* renamed from: a, reason: collision with root package name */
    public static boolean f199065a = false;

    /* renamed from: b, reason: collision with root package name */
    public static boolean f199066b = true;

    public static void a(Context context, View view, String str, h hVar) throws Resources.NotFoundException {
        f fVar = new f(context, view);
        fVar.f199057c = str;
        fVar.f199058d = 1500;
        if (!f199066b) {
            if (hVar != null) {
                fVar.f199055a.f199062c = hVar;
            }
            fVar.a();
            return;
        }
        int i16 = c4.f429800t;
        b4 b4Var = new b4(context);
        b4Var.f429784e = fVar.f199057c;
        b4Var.c(R.raw.check_mark_regular);
        b4Var.a(null);
        b4Var.f429789j = hVar;
        b4Var.e();
    }

    public static void b(String str, String str2, Context context, g gVar, h hVar) {
        if (f199066b) {
            int i16 = c4.f429800t;
            b4 b4Var = new b4(context);
            b4Var.f429784e = str;
            b4Var.c(R.raw.check_mark_regular);
            b4Var.a(str2);
            b4Var.f429780a.f429976b = gVar;
            b4Var.f429789j = hVar;
            b4Var.e();
        }
    }
}
