package j55;

import android.graphics.Bitmap;
import com.tencent.mm.ui.widget.cropview.RoundCropLayout;

/* loaded from: classes3.dex */
public final class i0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ String f277374d;

    /* renamed from: e */
    public final /* synthetic */ RoundCropLayout f277375e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i0(String str, RoundCropLayout roundCropLayout) {
        super(0);
        this.f277374d = str;
        this.f277375e = roundCropLayout;
    }

    @Override // di5.a
    public Object invoke() throws Throwable {
        Bitmap bitmapF = com.tencent.mm.sdk.platformtools.x.F(this.f277374d, null);
        if (bitmapF != null) {
            RoundCropLayout roundCropLayout = this.f277375e;
            roundCropLayout.post(new h0(roundCropLayout, bitmapF));
        }
        return oh5.f0.f319900a;
    }
}
