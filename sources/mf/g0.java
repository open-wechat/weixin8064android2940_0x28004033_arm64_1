package mf;

import android.text.Editable;
import android.text.Selection;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes12.dex */
public final class g0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ i0 f304662d;

    public g0(i0 i0Var) {
        this.f304662d = i0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        String message;
        i0 i0Var = this.f304662d;
        f fVar = i0Var.f304675g;
        i0Var.getClass();
        String strA = null;
        try {
            strA = j0.a(fVar, i0Var.f304669a, i0Var.f304672d);
            message = null;
        } catch (IllegalStateException e16) {
            message = e16.getMessage();
            m2.j("MicroMsg.WebviewExtendSecureKeyboard", "dispatchKeyboardComplete, encryptErrorMsg: " + message, null);
        }
        Editable editableM = i0Var.m();
        int length = editableM != null ? editableM.length() : 0;
        StringBuilder sb6 = new StringBuilder();
        for (int i16 = 0; i16 < length; i16++) {
            sb6.append('*');
        }
        String string = sb6.toString();
        kotlin.jvm.internal.o.f(string, "toString(...)");
        int selectionEnd = Selection.getSelectionEnd(i0Var.m());
        di5.r rVar = i0Var.f304670b;
        if (rVar != null) {
            rVar.E(string, Integer.valueOf(selectionEnd), strA, message);
        }
    }
}
