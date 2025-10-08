package fo2;

import android.widget.ImageView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.view.image.FinderLivePhotoLayout;
import kotlin.jvm.internal.q;

/* loaded from: classes2.dex */
public final class m extends q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ FinderLivePhotoLayout f232352d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m(FinderLivePhotoLayout finderLivePhotoLayout) {
        super(0);
        this.f232352d = finderLivePhotoLayout;
    }

    @Override // di5.a
    public Object invoke() {
        return (ImageView) this.f232352d.findViewById(R.id.e_j);
    }
}
