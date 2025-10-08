package jl2;

import android.content.DialogInterface;
import android.text.Editable;
import android.widget.EditText;
import di5.q;
import kotlin.jvm.internal.o;

/* loaded from: classes.dex */
public final class g implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ q f280878d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ EditText f280879e;

    public g(q qVar, EditText editText) {
        this.f280878d = qVar;
        this.f280879e = editText;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i16) {
        o.d(dialogInterface);
        Integer numValueOf = Integer.valueOf(i16);
        Editable text = this.f280879e.getText();
        o.f(text, "getText(...)");
        this.f280878d.invoke(dialogInterface, numValueOf, text);
    }
}
