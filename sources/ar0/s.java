package ar0;

import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.mj_publisher.finder.shoot_composing.fragment.MaterialImportPreviewFragment;
import com.tencent.mm.view.RingProgressView;

/* loaded from: classes6.dex */
public final class s extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ MaterialImportPreviewFragment f8777d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s(MaterialImportPreviewFragment materialImportPreviewFragment) {
        super(0);
        this.f8777d = materialImportPreviewFragment;
    }

    @Override // di5.a
    public Object invoke() {
        View view = this.f8777d.f65559f;
        if (view != null) {
            return (RingProgressView) view.findViewById(R.id.sbt);
        }
        return null;
    }
}
