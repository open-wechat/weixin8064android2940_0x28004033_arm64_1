package hl;

import android.view.View;
import android.view.ViewStub;
import android.widget.ProgressBar;
import com.tencent.mm.R;
import com.tencent.mm.plugin.media.image.SwitchableImageContainer;
import com.tencent.mm.plugin.media.view.gesture.PreviewGestureContainer;
import com.tencent.mm.ui.base.MultiTouchImageView;

/* loaded from: classes3.dex */
public class x0 {

    /* renamed from: a, reason: collision with root package name */
    public final View f263040a;

    /* renamed from: b, reason: collision with root package name */
    public SwitchableImageContainer f263041b;

    /* renamed from: c, reason: collision with root package name */
    public MultiTouchImageView f263042c;

    /* renamed from: d, reason: collision with root package name */
    public ViewStub f263043d;

    /* renamed from: e, reason: collision with root package name */
    public PreviewGestureContainer f263044e;

    /* renamed from: f, reason: collision with root package name */
    public ProgressBar f263045f;

    public x0(View view) {
        this.f263040a = view;
    }

    public PreviewGestureContainer a() {
        if (this.f263044e == null) {
            this.f263044e = (PreviewGestureContainer) this.f263040a.findViewById(R.id.snh);
        }
        return this.f263044e;
    }

    public MultiTouchImageView b() {
        if (this.f263042c == null) {
            this.f263042c = (MultiTouchImageView) this.f263040a.findViewById(R.id.f42502tk5);
        }
        return this.f263042c;
    }
}
