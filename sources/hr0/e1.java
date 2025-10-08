package hr0;

import com.tencent.mm.R;
import com.tencent.mm.mj_publisher.finder.shoot_composing.sidebar.SideBarItemView;
import com.tencent.mm.ui.widget.imageview.WeImageView;

/* loaded from: classes4.dex */
public final class e1 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ SideBarItemView f264432d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e1(SideBarItemView sideBarItemView) {
        super(0);
        this.f264432d = sideBarItemView;
    }

    @Override // di5.a
    public Object invoke() {
        return (WeImageView) this.f264432d.findViewById(R.id.tar);
    }
}
