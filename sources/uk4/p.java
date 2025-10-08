package uk4;

import android.content.res.Resources;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.Button;
import com.tencent.mm.R;
import com.tencent.mm.plugin.webview.ui.tools.widget.input.WebViewRedesignInputFooter;

/* loaded from: classes4.dex */
public class p implements TextWatcher {

    /* renamed from: d */
    public final /* synthetic */ WebViewRedesignInputFooter f373934d;

    public p(WebViewRedesignInputFooter webViewRedesignInputFooter) {
        this.f373934d = webViewRedesignInputFooter;
    }

    @Override // android.text.TextWatcher
    public void afterTextChanged(Editable editable) throws Resources.NotFoundException {
        WebViewRedesignInputFooter webViewRedesignInputFooter = this.f373934d;
        if (webViewRedesignInputFooter.f177142o.getText() == null) {
            return;
        }
        webViewRedesignInputFooter.f177142o.requestFocus();
        boolean z16 = editable.length() > 0 && editable.toString().trim().length() > 0;
        Animation animationLoadAnimation = AnimationUtils.loadAnimation(webViewRedesignInputFooter.getContext(), R.anim.d1);
        Animation animationLoadAnimation2 = AnimationUtils.loadAnimation(webViewRedesignInputFooter.getContext(), R.anim.d6);
        animationLoadAnimation.setDuration(150L);
        animationLoadAnimation2.setDuration(150L);
        Button button = webViewRedesignInputFooter.f177140m;
        if (button == null || webViewRedesignInputFooter.f177141n == null) {
            return;
        }
        if (z16) {
            if (button.getVisibility() == 8 || webViewRedesignInputFooter.f177140m.getVisibility() == 4) {
                return;
            }
            webViewRedesignInputFooter.f177141n.startAnimation(animationLoadAnimation);
            webViewRedesignInputFooter.f177141n.setVisibility(0);
            webViewRedesignInputFooter.f177140m.startAnimation(animationLoadAnimation2);
            webViewRedesignInputFooter.f177140m.setVisibility(8);
        } else {
            if (button.getVisibility() == 0 || webViewRedesignInputFooter.f177140m.getVisibility() == 0) {
                return;
            }
            webViewRedesignInputFooter.f177140m.startAnimation(animationLoadAnimation);
            webViewRedesignInputFooter.f177140m.setVisibility(0);
            webViewRedesignInputFooter.f177141n.startAnimation(animationLoadAnimation2);
            webViewRedesignInputFooter.f177141n.setVisibility(8);
        }
        webViewRedesignInputFooter.f177141n.getParent().requestLayout();
    }

    @Override // android.text.TextWatcher
    public void beforeTextChanged(CharSequence charSequence, int i16, int i17, int i18) {
    }

    @Override // android.text.TextWatcher
    public void onTextChanged(CharSequence charSequence, int i16, int i17, int i18) {
    }
}
