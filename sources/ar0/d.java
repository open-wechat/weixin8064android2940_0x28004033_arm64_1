package ar0;

import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.mj_publisher.finder.shoot_composing.fragment.MaterialImportPreviewFragment;
import com.tencent.mm.ui.widget.imageview.WeImageView;

/* loaded from: classes6.dex */
public final class d extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ MaterialImportPreviewFragment f8742d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(MaterialImportPreviewFragment materialImportPreviewFragment) {
        super(0);
        this.f8742d = materialImportPreviewFragment;
    }

    @Override // di5.a
    public Object invoke() {
        View view = this.f8742d.f65559f;
        if (view != null) {
            return (WeImageView) view.findViewById(R.id.bzh);
        }
        return null;
    }
}
