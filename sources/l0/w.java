package l0;

import android.view.CollapsibleActionView;
import android.view.View;
import android.widget.FrameLayout;

/* loaded from: classes12.dex */
public class w extends FrameLayout implements k0.c {

    /* renamed from: d, reason: collision with root package name */
    public final CollapsibleActionView f294991d;

    /* JADX WARN: Multi-variable type inference failed */
    public w(View view) {
        super(view.getContext());
        this.f294991d = (CollapsibleActionView) view;
        addView(view);
    }

    @Override // k0.c
    public void a() {
        this.f294991d.onActionViewCollapsed();
    }

    @Override // k0.c
    public void c() {
        this.f294991d.onActionViewExpanded();
    }
}
