package m61;

import android.view.ViewTreeObserver;
import android.widget.TextView;
import com.tencent.mm.R;

/* loaded from: classes6.dex */
public class t implements ViewTreeObserver.OnGlobalLayoutListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ TextView f302832d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ w f302833e;

    public t(w wVar, TextView textView) {
        this.f302833e = wVar;
        this.f302832d = textView;
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public void onGlobalLayout() {
        TextView textView = this.f302832d;
        if (textView.getLineCount() > 1) {
            textView.setTextSize(0, is4.a.h(textView.getContext(), R.dimen.f36443b3));
            int iH = is4.a.h(textView.getContext(), R.dimen.ha);
            w wVar = this.f302833e;
            wVar.getClass();
            textView.setSpannableFactory(new v(wVar, iH));
        }
        textView.getViewTreeObserver().removeOnGlobalLayoutListener(this);
    }
}
