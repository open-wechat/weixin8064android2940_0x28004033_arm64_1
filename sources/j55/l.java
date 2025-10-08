package j55;

import com.tencent.mm.ui.widget.cropview.CropLayout;

/* loaded from: classes3.dex */
public final class l extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ CropLayout f277382d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(CropLayout cropLayout) {
        super(0);
        this.f277382d = cropLayout;
    }

    @Override // di5.a
    public Object invoke() {
        CropLayout cropLayout = this.f277382d;
        cropLayout.getContentRectF().round(cropLayout.getContentCenterRect());
        return oh5.f0.f319900a;
    }
}
