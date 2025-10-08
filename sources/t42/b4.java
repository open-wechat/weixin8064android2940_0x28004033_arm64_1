package t42;

import com.tencent.mm.ui.widget.imageview.WeImageView;

/* loaded from: classes2.dex */
public final class b4 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ mj0.n f360797d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b4(mj0.n nVar) {
        super(0);
        this.f360797d = nVar;
    }

    @Override // di5.a
    public Object invoke() {
        mj0.n nVar = this.f360797d;
        Object objA = nVar != null ? nVar.a() : null;
        if (objA instanceof WeImageView) {
            ((WeImageView) objA).setLayerPaint(null);
        }
        return oh5.f0.f319900a;
    }
}
