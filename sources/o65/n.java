package o65;

import android.graphics.Bitmap;
import android.opengl.GLES20;
import android.opengl.GLUtils;
import com.google.android.gms.gcm.Task;
import com.tencent.tav.decoder.RenderContext;

/* loaded from: classes13.dex */
public final class n extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ p f316937d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Bitmap f316938e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n(p pVar, Bitmap bitmap) {
        super(0);
        this.f316937d = pVar;
        this.f316938e = bitmap;
    }

    @Override // di5.a
    public Object invoke() {
        p pVar = this.f316937d;
        int i16 = pVar.f316941u.f316914a;
        if (i16 > 0) {
            GLES20.glDeleteTextures(1, new int[i16], 0);
        }
        int iCreateTexture = RenderContext.createTexture(3553);
        f fVar = pVar.f316941u;
        fVar.f316914a = iCreateTexture;
        r65.b.c(pVar.f316940t, "create input textureId:" + fVar.f316914a, new Object[0]);
        fVar.f316915b = false;
        GLES20.glBindTexture(3553, fVar.f316914a);
        Bitmap bitmap = this.f316938e;
        GLUtils.texImage2D(3553, 0, bitmap, 0);
        GLES20.glTexParameterf(3553, 10241, 9729.0f);
        GLES20.glTexParameterf(3553, Task.EXTRAS_LIMIT_BYTES, 9729.0f);
        GLES20.glTexParameterf(3553, 10242, 10497.0f);
        GLES20.glTexParameterf(3553, 10243, 10497.0f);
        GLES20.glBindTexture(3553, 0);
        fVar.f316916c = bitmap.getWidth();
        fVar.f316917d = bitmap.getHeight();
        fVar.f316918e = 0;
        return oh5.f0.f319900a;
    }
}
