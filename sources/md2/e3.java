package md2;

import android.text.Editable;
import android.text.TextWatcher;
import android.widget.TextView;

/* loaded from: classes.dex */
public final class e3 implements TextWatcher {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ TextView f304013d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f304014e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ di5.a f304015f;

    public e3(TextView textView, int i16, di5.a aVar) {
        this.f304013d = textView;
        this.f304014e = i16;
        this.f304015f = aVar;
    }

    @Override // android.text.TextWatcher
    public void afterTextChanged(Editable editable) {
        String string;
        int iF = com.tencent.mm.ui.tools.q3.f(String.valueOf(editable)) / 2;
        TextView textView = this.f304013d;
        if (textView != null) {
            int i16 = this.f304014e;
            if (iF >= 0) {
                StringBuilder sb6 = new StringBuilder();
                sb6.append(iF);
                sb6.append('/');
                sb6.append(i16);
                string = sb6.toString();
            } else {
                string = "0/" + i16;
            }
            textView.setText(string);
        }
        di5.a aVar = this.f304015f;
        if (aVar != null) {
            aVar.invoke();
        }
    }

    @Override // android.text.TextWatcher
    public void beforeTextChanged(CharSequence charSequence, int i16, int i17, int i18) {
    }

    @Override // android.text.TextWatcher
    public void onTextChanged(CharSequence charSequence, int i16, int i17, int i18) {
    }
}
