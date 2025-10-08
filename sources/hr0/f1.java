package hr0;

import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.mj_publisher.finder.shoot_composing.sidebar.SideBarItemView;

/* loaded from: classes4.dex */
public final class f1 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ SideBarItemView f264443d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f1(SideBarItemView sideBarItemView) {
        super(0);
        this.f264443d = sideBarItemView;
    }

    @Override // di5.a
    public Object invoke() {
        return (TextView) this.f264443d.findViewById(R.id.u2z);
    }
}
