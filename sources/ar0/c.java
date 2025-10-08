package ar0;

import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.mj_publisher.finder.shoot_composing.fragment.MaterialImportPreviewFragment;

/* loaded from: classes6.dex */
public final class c extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ MaterialImportPreviewFragment f8741d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(MaterialImportPreviewFragment materialImportPreviewFragment) {
        super(0);
        this.f8741d = materialImportPreviewFragment;
    }

    @Override // di5.a
    public Object invoke() {
        View view = this.f8741d.f65559f;
        if (view != null) {
            return view.findViewById(R.id.sbv);
        }
        return null;
    }
}
