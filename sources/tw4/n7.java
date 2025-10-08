package tw4;

import android.content.Context;
import android.view.ViewTreeObserver;
import android.widget.TextView;
import com.tencent.mm.R;

/* loaded from: classes2.dex */
public class n7 implements ViewTreeObserver.OnGlobalLayoutListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ TextView f367735d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Context f367736e;

    public n7(TextView textView, Context context) {
        this.f367735d = textView;
        this.f367736e = context;
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public void onGlobalLayout() {
        TextView textView = this.f367735d;
        if (textView.getLineCount() > 1) {
            textView.setTextSize(0, is4.a.h(this.f367736e, R.dimen.f36443b3));
        }
        textView.getViewTreeObserver().removeOnGlobalLayoutListener(this);
    }
}
