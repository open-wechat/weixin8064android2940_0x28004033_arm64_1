package androidx.appcompat.widget;

import android.view.View;
import android.widget.AdapterView;
import android.widget.FrameLayout;
import android.widget.PopupWindow;

/* loaded from: classes12.dex */
public class c0 implements AdapterView.OnItemClickListener, View.OnClickListener, View.OnLongClickListener, PopupWindow.OnDismissListener {

    /* renamed from: d */
    public final /* synthetic */ ActivityChooserView f5395d;

    public c0(ActivityChooserView activityChooserView) {
        this.f5395d = activityChooserView;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ActivityChooserView activityChooserView = this.f5395d;
        FrameLayout frameLayout = activityChooserView.f5206m;
        b0 b0Var = activityChooserView.f5200d;
        if (view == frameLayout) {
            activityChooserView.a();
            b0Var.getClass();
            throw null;
        }
        if (view != activityChooserView.f5204h) {
            throw new IllegalArgumentException();
        }
        b0Var.getClass();
        throw new IllegalStateException("No data model. Did you call #setDataModel?");
    }

    @Override // android.widget.PopupWindow.OnDismissListener
    public void onDismiss() {
        g4.d dVar;
        ActivityChooserView activityChooserView = this.f5395d;
        PopupWindow.OnDismissListener onDismissListener = activityChooserView.f5210q;
        if (onDismissListener != null) {
            onDismissListener.onDismiss();
        }
        g4.f fVar = activityChooserView.f5207n;
        if (fVar == null || (dVar = fVar.f235884b) == null) {
            return;
        }
        ((q) dVar).n(false);
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public void onItemClick(AdapterView adapterView, View view, int i16, long j16) {
        ((b0) adapterView.getAdapter()).getItemViewType(i16);
        ActivityChooserView activityChooserView = this.f5395d;
        activityChooserView.a();
        activityChooserView.f5200d.getClass();
        throw null;
    }

    @Override // android.view.View.OnLongClickListener
    public boolean onLongClick(View view) {
        ActivityChooserView activityChooserView = this.f5395d;
        if (view != activityChooserView.f5206m) {
            throw new IllegalArgumentException();
        }
        activityChooserView.f5200d.getClass();
        throw null;
    }
}
