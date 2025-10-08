package j55;

import com.tencent.mm.ui.widget.cropview.CropLayout;

/* loaded from: classes3.dex */
public final class n extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ CropLayout f277384d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n(CropLayout cropLayout) {
        super(0);
        this.f277384d = cropLayout;
    }

    @Override // di5.a
    public Object invoke() {
        CropLayout cropLayout = this.f277384d;
        cropLayout.getContentRectF().round(cropLayout.getContentCenterRect());
        return oh5.f0.f319900a;
    }
}
