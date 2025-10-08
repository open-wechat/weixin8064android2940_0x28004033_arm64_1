package ni0;

import android.graphics.SurfaceTexture;
import oh5.f0;
import ri0.m0;

/* loaded from: classes3.dex */
public final class l extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ s f311562d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(s sVar) {
        super(1);
        this.f311562d = sVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        SurfaceTexture surfaceTexture = (SurfaceTexture) obj;
        kotlin.jvm.internal.o.g(surfaceTexture, "surfaceTexture");
        m0.a(this.f311562d.f221499r, surfaceTexture, false, 2, null);
        return f0.f319900a;
    }
}
