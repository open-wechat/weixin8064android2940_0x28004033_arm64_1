package am1;

import android.text.Editable;
import android.widget.TextView;
import y45.b2;

/* loaded from: classes12.dex */
public final class g extends b2 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ l f4346d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f4347e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ TextView f4348f;

    public g(l lVar, int i16, TextView textView) {
        this.f4346d = lVar;
        this.f4347e = i16;
        this.f4348f = textView;
    }

    @Override // android.text.TextWatcher
    public void afterTextChanged(Editable editable) {
        String string;
        Character chV0;
        l lVar = this.f4346d;
        TextView[] textViewArr = lVar.f4387f;
        if (textViewArr == null) {
            kotlin.jvm.internal.o.o("charViews");
            throw null;
        }
        TextView textView = textViewArr[this.f4347e];
        kotlin.jvm.internal.o.d(textView);
        CharSequence text = textView.getText();
        boolean z16 = false;
        if (text != null && (string = text.toString()) != null && (chV0 = wk5.p0.v0(string)) != null) {
            char cCharValue = chV0.charValue();
            if ('\u4e00' <= cCharValue && cCharValue < '\u9fbc') {
                z16 = true;
            }
        }
        if (z16) {
            this.f4348f.post(new f(lVar));
        }
    }
}
