package o65;

import android.graphics.SurfaceTexture;

/* loaded from: classes5.dex */
public final class f0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ di5.l f316919d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ SurfaceTexture f316920e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f0(di5.l lVar, SurfaceTexture surfaceTexture) {
        super(0);
        this.f316919d = lVar;
        this.f316920e = surfaceTexture;
    }

    @Override // di5.a
    public Object invoke() {
        this.f316919d.invoke(this.f316920e);
        return oh5.f0.f319900a;
    }
}
