package be3;

import android.graphics.Bitmap;
import com.tencent.mm.sdk.platformtools.m2;
import rd5.t0;

/* loaded from: classes12.dex */
public final class n0 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ q0 f14769d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n0(q0 q0Var) {
        super(1);
        this.f14769d = q0Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        Bitmap bitmap = (Bitmap) obj;
        m2.j("MicroMsg.PalmPrintPreviewUIC", "[setFinishBlurIv] get effectBitmap:" + bitmap, null);
        ((t0) t0.f344539d).B(new m0(this.f14769d, bitmap));
        return oh5.f0.f319900a;
    }
}
