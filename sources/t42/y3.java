package t42;

import com.tencent.mm.R;
import com.tencent.mm.ui.widget.imageview.WeImageView;

/* loaded from: classes2.dex */
public final class y3 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ mj0.n f361385d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y3(mj0.n nVar) {
        super(0);
        this.f361385d = nVar;
    }

    @Override // di5.a
    public Object invoke() {
        mj0.n nVar = this.f361385d;
        Object objA = nVar != null ? nVar.a() : null;
        if (objA instanceof WeImageView) {
            WeImageView weImageView = (WeImageView) objA;
            weImageView.setLayerPaint(null);
            weImageView.setIconColor(weImageView.getContext().getResources().getColor(R.color.f36083u6));
        }
        return oh5.f0.f319900a;
    }
}
