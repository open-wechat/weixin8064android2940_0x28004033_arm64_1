package k51;

import android.view.ViewTreeObserver;
import android.widget.TextView;
import com.tencent.mm.R;

/* loaded from: classes3.dex */
public class a implements ViewTreeObserver.OnGlobalLayoutListener {

    /* renamed from: d */
    public final /* synthetic */ TextView f286307d;

    /* renamed from: e */
    public final /* synthetic */ b f286308e;

    public a(b bVar, TextView textView) {
        this.f286308e = bVar;
        this.f286307d = textView;
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public void onGlobalLayout() {
        TextView textView = this.f286307d;
        if (textView.getLineCount() > 1) {
            textView.setTextSize(0, is4.a.h(this.f286308e.f286309d, R.dimen.b3));
        }
        textView.getViewTreeObserver().removeOnGlobalLayoutListener(this);
    }
}
