package tw4;

import android.content.Context;
import android.view.ViewTreeObserver;
import android.widget.TextView;
import com.tencent.mm.R;

/* loaded from: classes2.dex */
public class o7 implements ViewTreeObserver.OnGlobalLayoutListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ TextView f367746d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Context f367747e;

    public o7(TextView textView, Context context) {
        this.f367746d = textView;
        this.f367747e = context;
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public void onGlobalLayout() {
        TextView textView = this.f367746d;
        if (textView.getLineCount() > 1) {
            textView.setTextSize(0, is4.a.h(this.f367747e, R.dimen.f36443b3));
        }
        textView.getViewTreeObserver().removeOnGlobalLayoutListener(this);
    }
}
