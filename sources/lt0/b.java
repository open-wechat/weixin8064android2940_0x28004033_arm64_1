package lt0;

import com.tencent.mm.sdk.platformtools.m2;
import kotlin.jvm.internal.q;
import oh5.f0;

/* loaded from: classes13.dex */
public final class b extends q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ d f300292d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(d dVar) {
        super(0);
        this.f300292d = dVar;
    }

    @Override // di5.a
    public Object invoke() {
        d dVar = this.f300292d;
        m2.s(dVar.b(), "dismissCoverBitmapInternal captureBitmap:" + dVar.f300301e + '.', null);
        dVar.f300297a.removeView(dVar.f300299c);
        return f0.f319900a;
    }
}
