package s74;

import android.graphics.Bitmap;

/* loaded from: classes3.dex */
public final class y extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ qa0.r f353688d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y(qa0.r rVar, Bitmap bitmap) {
        super(0);
        this.f353688d = rVar;
    }

    @Override // di5.a
    public Object invoke() {
        di5.l lVar;
        qa0.r rVar = this.f353688d;
        if (rVar != null && (lVar = ((i0) rVar).f353605a) != null) {
            lVar.invoke(Boolean.TRUE);
        }
        return oh5.f0.f319900a;
    }
}
