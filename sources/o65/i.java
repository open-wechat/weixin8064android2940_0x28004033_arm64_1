package o65;

import android.opengl.GLES20;

/* loaded from: classes13.dex */
public final class i extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ p f316930d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(p pVar) {
        super(0);
        this.f316930d = pVar;
    }

    @Override // di5.a
    public Object invoke() {
        p pVar = this.f316930d;
        if (pVar.f316941u.f316914a > 0) {
            StringBuilder sb6 = new StringBuilder("destroy extern input textureId:");
            f fVar = pVar.f316941u;
            sb6.append(fVar.f316914a);
            r65.b.c(pVar.f316940t, sb6.toString(), new Object[0]);
            GLES20.glDeleteTextures(1, new int[]{fVar.f316914a}, 0);
        }
        return oh5.f0.f319900a;
    }
}
