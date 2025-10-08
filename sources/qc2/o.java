package qc2;

import android.content.res.Resources;
import android.text.Editable;
import android.text.TextWatcher;

/* loaded from: classes.dex */
public final class o implements TextWatcher {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ f f335505d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ f0 f335506e;

    public o(f fVar, f0 f0Var) {
        this.f335505d = fVar;
        this.f335506e = f0Var;
    }

    @Override // android.text.TextWatcher
    public void afterTextChanged(Editable editable) throws Resources.NotFoundException {
        String string;
        Integer numG;
        this.f335505d.f335453b.set(1, Integer.valueOf((editable == null || (string = editable.toString()) == null || (numG = wk5.h0.g(string)) == null) ? 0 : numG.intValue()));
        this.f335506e.b();
    }

    @Override // android.text.TextWatcher
    public void beforeTextChanged(CharSequence charSequence, int i16, int i17, int i18) {
    }

    @Override // android.text.TextWatcher
    public void onTextChanged(CharSequence charSequence, int i16, int i17, int i18) {
    }
}
