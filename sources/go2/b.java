package go2;

import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.view.indictor.FinderMediaBannerIndicator;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import kotlin.jvm.internal.q;

/* loaded from: classes2.dex */
public final class b extends q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ FinderMediaBannerIndicator f254806d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(FinderMediaBannerIndicator finderMediaBannerIndicator) {
        super(0);
        this.f254806d = finderMediaBannerIndicator;
    }

    @Override // di5.a
    public Object invoke() {
        return (WeImageView) this.f254806d.findViewById(R.id.hce);
    }
}
