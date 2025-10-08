package a74;

import com.tencent.mm.sdk.platformtools.m2;
import kotlin.jvm.internal.q;
import oh5.f0;

/* loaded from: classes4.dex */
public final class f extends q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ h f1483d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(h hVar) {
        super(0);
        this.f1483d = hVar;
    }

    @Override // di5.a
    public Object invoke() {
        h hVar = this.f1483d;
        m2.s(hVar.d(), "dismissCoverBitmapInternal captureBitmap:" + hVar.f1492e + '.', null);
        hVar.f1488a.removeView(hVar.f1490c);
        return f0.f319900a;
    }
}
