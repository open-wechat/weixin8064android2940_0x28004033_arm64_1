package qp2;

import android.content.Context;
import android.content.DialogInterface;
import java.lang.ref.WeakReference;

/* loaded from: classes.dex */
public final class c {
    public c(kotlin.jvm.internal.i iVar) {
    }

    public static f a(c cVar, Context context, String str, long j16, DialogInterface.OnCancelListener onCancelListener, int i16, Object obj) {
        if ((i16 & 2) != 0) {
            str = null;
        }
        if ((i16 & 4) != 0) {
            j16 = 500;
        }
        if ((i16 & 8) != 0) {
            onCancelListener = null;
        }
        cVar.getClass();
        kotlin.jvm.internal.o.g(context, "context");
        f fVar = new f();
        fVar.f338743c = j16;
        new WeakReference(context);
        q qVar = new q();
        if (str != null) {
            qVar.f338764c = str;
        }
        qVar.f338765d = onCancelListener;
        qVar.f338767a = new WeakReference(context);
        fVar.f338742b = qVar;
        return fVar;
    }
}
