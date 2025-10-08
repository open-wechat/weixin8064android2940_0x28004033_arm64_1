package cv1;

import android.graphics.SurfaceTexture;
import com.tencent.mm.sdk.platformtools.m2;
import oh5.f0;

/* loaded from: classes10.dex */
public final class a extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ g f206383d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(g gVar) {
        super(1);
        this.f206383d = gVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        SurfaceTexture it = (SurfaceTexture) obj;
        kotlin.jvm.internal.o.g(it, "it");
        g gVar = this.f206383d;
        m2.j(gVar.f206396e, "onFrameAvailable: " + it, null);
        gVar.b(new e(gVar, it.getTimestamp()));
        return f0.f319900a;
    }
}
