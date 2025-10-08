package u32;

import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.tencent.mm.R;

/* loaded from: classes.dex */
public final class z implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ View f369550d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ View f369551e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ c75.s0 f369552f;

    public z(View view, View view2, c75.s0 s0Var) {
        this.f369550d = view;
        this.f369551e = view2;
        this.f369552f = s0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        TextView textView;
        View view = this.f369550d;
        if (view != null) {
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            layoutParams.width = this.f369551e.getMeasuredWidth();
            view.setLayoutParams(layoutParams);
            int dimensionPixelOffset = layoutParams.width - this.f369552f.f20431e.getResources().getDimensionPixelOffset(R.dimen.f36527d8);
            if (dimensionPixelOffset <= 0 || (textView = (TextView) view.findViewById(R.id.f40488c75)) == null) {
                return;
            }
            textView.setMaxWidth(dimensionPixelOffset);
        }
    }
}
