package ar0;

import android.view.View;
import android.widget.TextView;
import com.tencent.mm.mj_publisher.finder.shoot_composing.fragment.MaterialImportPreviewFragment;

/* loaded from: classes6.dex */
public final class q implements View.OnLayoutChangeListener {

    /* renamed from: d */
    public final /* synthetic */ MaterialImportPreviewFragment f8775d;

    public q(MaterialImportPreviewFragment materialImportPreviewFragment) {
        this.f8775d = materialImportPreviewFragment;
    }

    @Override // android.view.View.OnLayoutChangeListener
    public final void onLayoutChange(View view, int i16, int i17, int i18, int i19, int i26, int i27, int i28, int i29) {
        int i36 = MaterialImportPreviewFragment.f65556s;
        TextView textView = (TextView) this.f8775d.f65564n.getValue();
        if (textView != null) {
            if (i19 - i17 < textView.getLineHeight() * 3) {
                textView.setMaxLines(2);
            } else {
                textView.setMaxLines(3);
            }
        }
    }
}
