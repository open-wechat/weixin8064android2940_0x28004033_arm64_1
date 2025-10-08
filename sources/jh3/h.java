package jh3;

import android.content.res.Resources;
import android.view.View;
import android.widget.EditText;
import com.tencent.mm.R;
import com.tencent.mm.plugin.recharge.ui.form.InstantAutoCompleteTextView;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes13.dex */
public class h implements View.OnFocusChangeListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ InstantAutoCompleteTextView f280046d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ j f280047e;

    public h(j jVar, InstantAutoCompleteTextView instantAutoCompleteTextView) {
        this.f280047e = jVar;
        this.f280046d = instantAutoCompleteTextView;
    }

    @Override // android.view.View.OnFocusChangeListener
    public void onFocusChange(View view, boolean z16) throws Resources.NotFoundException {
        if (z16) {
            int color = view.getContext().getResources().getColor(R.color.BW_0_Alpha_0_2);
            InstantAutoCompleteTextView instantAutoCompleteTextView = this.f280046d;
            instantAutoCompleteTextView.setHintTextColor(color);
            j jVar = this.f280047e;
            ih3.a aVar = jVar.f280050b;
            if (aVar != null && aVar.f270052d == 2 && !jVar.f280053e) {
                EditText editText = jVar.f280051c.f145946f;
                if (editText != null) {
                    editText.setText("");
                }
                jVar.f280050b = null;
            } else if (jVar.f280053e) {
                jVar.f280053e = false;
            }
            if (x8.K0(instantAutoCompleteTextView.getText().toString())) {
                instantAutoCompleteTextView.showDropDown();
            }
        }
    }
}
