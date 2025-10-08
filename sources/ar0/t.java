package ar0;

import android.view.View;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.mj_publisher.finder.shoot_composing.fragment.MaterialImportPreviewFragment;

/* loaded from: classes6.dex */
public final class t extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ MaterialImportPreviewFragment f8778d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t(MaterialImportPreviewFragment materialImportPreviewFragment) {
        super(0);
        this.f8778d = materialImportPreviewFragment;
    }

    @Override // di5.a
    public Object invoke() {
        View view = this.f8778d.f65559f;
        if (view != null) {
            return (TextView) view.findViewById(R.id.sbu);
        }
        return null;
    }
}
