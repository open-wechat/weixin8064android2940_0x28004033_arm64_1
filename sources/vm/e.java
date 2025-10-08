package vm;

import com.tencent.mm.ui.widget.dialog.y0;
import com.tencent.mm.view.MMPAGView;

/* loaded from: classes7.dex */
public class e implements y0 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ MMPAGView f384577d;

    public e(MMPAGView mMPAGView) {
        this.f384577d = mMPAGView;
    }

    @Override // com.tencent.mm.ui.widget.dialog.y0
    public void onDismiss() {
        this.f384577d.n();
    }
}
