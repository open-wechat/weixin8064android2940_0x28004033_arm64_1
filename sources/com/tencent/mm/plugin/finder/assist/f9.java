package com.tencent.mm.plugin.finder.assist;

import android.content.Context;
import android.content.DialogInterface;
import java.lang.ref.WeakReference;

/* loaded from: classes.dex */
public final class f9 {
    public f9(kotlin.jvm.internal.i iVar) {
    }

    public static i9 a(f9 f9Var, Context context, String str, long j16, DialogInterface.OnCancelListener onCancelListener, int i16, Object obj) {
        if ((i16 & 2) != 0) {
            str = null;
        }
        if ((i16 & 4) != 0) {
            j16 = 500;
        }
        if ((i16 & 8) != 0) {
            onCancelListener = null;
        }
        f9Var.getClass();
        kotlin.jvm.internal.o.g(context, "context");
        i9 i9Var = new i9();
        i9Var.f338743c = j16;
        new WeakReference(context);
        qp2.q qVar = new qp2.q();
        if (str != null) {
            qVar.f338764c = str;
        }
        qVar.f338765d = onCancelListener;
        qVar.f338767a = new WeakReference(context);
        i9Var.f338742b = qVar;
        return i9Var;
    }
}
