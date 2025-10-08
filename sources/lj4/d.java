package lj4;

import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import com.tencent.mm.plugin.webview.luggage.ipc.GaussianBlurProxyUI;
import kotlin.jvm.internal.q;
import oh5.f0;

/* loaded from: classes3.dex */
public final class d extends q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ GaussianBlurProxyUI f298401d;

    /* renamed from: e */
    public final /* synthetic */ Bitmap f298402e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(GaussianBlurProxyUI gaussianBlurProxyUI, Bitmap bitmap) {
        super(1);
        this.f298401d = gaussianBlurProxyUI;
        this.f298402e = bitmap;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        GaussianBlurProxyUI gaussianBlurProxyUI = this.f298401d;
        gaussianBlurProxyUI.getWindow().getDecorView().setBackground(new BitmapDrawable(gaussianBlurProxyUI.getContext().getResources(), (Bitmap) obj));
        this.f298402e.recycle();
        return f0.f319900a;
    }
}
