package af1;

import android.graphics.SurfaceTexture;
import oh5.f0;

/* loaded from: classes5.dex */
public final class o extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ s f2864d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o(s sVar) {
        super(1);
        this.f2864d = sVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        SurfaceTexture it = (SurfaceTexture) obj;
        kotlin.jvm.internal.o.g(it, "it");
        this.f2864d.onFrameAvailable(it);
        return f0.f319900a;
    }
}
