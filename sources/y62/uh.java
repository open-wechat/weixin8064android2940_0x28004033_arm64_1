package y62;

import android.widget.RelativeLayout;
import android.widget.TextView;
import com.tencent.mm.R;

/* loaded from: classes3.dex */
public final class uh implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ TextView f431907d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ RelativeLayout.LayoutParams f431908e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ ti f431909f;

    public uh(TextView textView, RelativeLayout.LayoutParams layoutParams, ti tiVar) {
        this.f431907d = textView;
        this.f431908e = layoutParams;
        this.f431909f = tiVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i16 = ah0.v.s(this.f431907d)[0];
        ti tiVar = this.f431909f;
        TextView textView = tiVar.f431817y;
        kotlin.jvm.internal.o.d(textView);
        int dimensionPixelSize = i16 - textView.getContext().getResources().getDimensionPixelSize(R.dimen.f36506cn);
        int i17 = dimensionPixelSize >= 0 ? dimensionPixelSize : 0;
        RelativeLayout.LayoutParams layoutParams = this.f431908e;
        layoutParams.setMargins(i17, layoutParams.topMargin, layoutParams.rightMargin, layoutParams.bottomMargin);
        TextView textView2 = tiVar.f431817y;
        if (textView2 == null) {
            return;
        }
        textView2.setLayoutParams(layoutParams);
    }
}
