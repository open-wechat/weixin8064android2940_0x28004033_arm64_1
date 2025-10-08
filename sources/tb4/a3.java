package tb4;

import android.view.ViewGroup;
import com.tencent.mm.R;
import com.tencent.mm.plugin.vlog.ui.widget.PagInputView;

/* loaded from: classes13.dex */
public final class a3 extends ki3.a {

    /* renamed from: f, reason: collision with root package name */
    public final PagInputView f363025f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a3(ViewGroup layout, ui3.z status) {
        super(status, null);
        kotlin.jvm.internal.o.g(layout, "layout");
        kotlin.jvm.internal.o.g(status, "status");
        PagInputView pagInputView = (PagInputView) layout.findViewById(R.id.d8p);
        this.f363025f = pagInputView;
        pagInputView.setTextChangeCallback(new z2(this, status));
    }

    @Override // ki3.r2
    public boolean onBackPress() {
        PagInputView pagInputView = this.f363025f;
        if (!(pagInputView.getVisibility() == 0)) {
            return false;
        }
        pagInputView.setShow(false);
        ui3.z.p(this.f289929d, ui3.y.W, null, 2, null);
        return true;
    }
}
