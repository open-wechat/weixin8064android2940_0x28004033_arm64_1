package tb4;

import android.view.ViewGroup;
import android.widget.ImageView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.recordvideo.ui.editor.EditorPanelHolder;
import com.tencent.mm.ui.gk;

/* loaded from: classes7.dex */
public final class s1 extends ki3.a {

    /* renamed from: f, reason: collision with root package name */
    public final EditorPanelHolder f363308f;

    /* renamed from: g, reason: collision with root package name */
    public final uc4.n f363309g;

    /* renamed from: h, reason: collision with root package name */
    public final ImageView f363310h;

    /* renamed from: i, reason: collision with root package name */
    public int f363311i;

    /* renamed from: m, reason: collision with root package name */
    public boolean f363312m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s1(ViewGroup layout, ui3.z status) {
        super(status, null);
        kotlin.jvm.internal.o.g(layout, "layout");
        kotlin.jvm.internal.o.g(status, "status");
        EditorPanelHolder holder = (EditorPanelHolder) layout.findViewById(R.id.d8c);
        this.f363308f = holder;
        kotlin.jvm.internal.o.f(holder, "holder");
        uc4.n nVar = new uc4.n(holder);
        this.f363309g = nVar;
        ImageView imageView = (ImageView) layout.findViewById(R.id.d7o);
        this.f363310h = imageView;
        this.f363311i = -1;
        imageView.setImageDrawable(gk.e(imageView.getContext(), R.raw.icons_filled_duddle, -1));
        imageView.setOnClickListener(new q1(this, status));
        nVar.f372137g = new r1(status, this);
    }

    @Override // ki3.r2
    public boolean onBackPress() {
        if (!this.f363308f.h()) {
            return false;
        }
        this.f363312m = false;
        z();
        return true;
    }

    @Override // ki3.r2
    public void reset() {
        this.f363312m = false;
        z();
    }

    @Override // ki3.r2
    public void setVisibility(int i16) {
        this.f363310h.setVisibility(i16);
    }

    public final void z() {
        EditorPanelHolder editorPanelHolder = this.f363308f;
        editorPanelHolder.setShow(false);
        ui3.z.p(this.f289929d, ui3.y.F1, null, 2, null);
        ImageView imageView = this.f363310h;
        imageView.setImageDrawable(gk.e(imageView.getContext(), R.raw.icons_filled_duddle, this.f363311i));
        editorPanelHolder.setShow(false);
    }
}
