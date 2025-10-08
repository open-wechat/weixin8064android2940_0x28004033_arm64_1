package t42;

import android.text.TextPaint;
import android.view.View;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.ui.widget.imageview.WeImageView;

/* loaded from: classes.dex */
public final class u3 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ v3 f361282d;

    /* renamed from: e */
    public final /* synthetic */ View f361283e;

    /* renamed from: f */
    public final /* synthetic */ c75.s0 f361284f;

    /* renamed from: g */
    public final /* synthetic */ WeImageView f361285g;

    /* renamed from: h */
    public final /* synthetic */ TextView f361286h;

    /* renamed from: i */
    public final /* synthetic */ TextView f361287i;

    public u3(v3 v3Var, View view, c75.s0 s0Var, WeImageView weImageView, TextView textView, TextView textView2) {
        this.f361282d = v3Var;
        this.f361283e = view;
        this.f361284f = s0Var;
        this.f361285g = weImageView;
        this.f361286h = textView;
        this.f361287i = textView2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int measuredWidth;
        String string;
        this.f361282d.getClass();
        Object parent = this.f361283e.getParent();
        View view = parent instanceof View ? (View) parent : null;
        int iMeasureText = 0;
        if (view == null) {
            measuredWidth = 0;
        } else if (view.getLayoutParams().width == -2) {
            Object parent2 = view.getParent();
            View view2 = parent2 instanceof View ? (View) parent2 : null;
            measuredWidth = view2 != null ? view2.getMeasuredWidth() : view.getMeasuredWidth();
        } else {
            measuredWidth = view.getMeasuredWidth();
        }
        TextView textView = this.f361287i;
        if (measuredWidth <= 0) {
            if (textView == null) {
                return;
            }
            textView.setMaxWidth(Integer.MAX_VALUE);
            return;
        }
        int measuredWidth2 = (measuredWidth - this.f361285g.getMeasuredWidth()) - this.f361284f.f20431e.getResources().getDimensionPixelSize(R.dimen.bn);
        TextView textView2 = this.f361286h;
        if (textView2 != null && textView2.getVisibility() == 0) {
            TextPaint paint = textView2.getPaint();
            CharSequence text = textView2.getText();
            if (text == null || (string = text.toString()) == null) {
                string = "";
            }
            iMeasureText = (int) paint.measureText(string);
        }
        int i16 = measuredWidth2 - iMeasureText;
        if (textView == null) {
            return;
        }
        textView.setMaxWidth(i16);
    }
}
