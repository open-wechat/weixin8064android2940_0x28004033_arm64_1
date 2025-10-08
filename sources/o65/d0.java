package o65;

import android.graphics.Bitmap;
import android.opengl.GLES20;
import android.opengl.GLUtils;
import com.google.android.gms.gcm.Task;
import com.tencent.tav.decoder.RenderContext;

/* loaded from: classes13.dex */
public final class d0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ i0 f316909d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Bitmap f316910e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f316911f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ b0 f316912g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d0(i0 i0Var, Bitmap bitmap, String str, b0 b0Var) {
        super(0);
        this.f316909d = i0Var;
        this.f316910e = bitmap;
        this.f316911f = str;
        this.f316912g = b0Var;
    }

    @Override // di5.a
    public Object invoke() {
        int iCreateTexture = RenderContext.createTexture(3553);
        i0 i0Var = this.f316909d;
        r65.b.c(i0Var.f316931t, "newBitmapInputTexture id:" + iCreateTexture, new Object[0]);
        GLES20.glBindTexture(3553, iCreateTexture);
        Bitmap bitmap = this.f316910e;
        GLUtils.texImage2D(3553, 0, bitmap, 0);
        GLES20.glTexParameterf(3553, 10241, 9729.0f);
        GLES20.glTexParameterf(3553, Task.EXTRAS_LIMIT_BYTES, 9729.0f);
        GLES20.glTexParameterf(3553, 10242, 10497.0f);
        GLES20.glTexParameterf(3553, 10243, 10497.0f);
        GLES20.glBindTexture(3553, 0);
        i0Var.f316932u.add(new z(this.f316911f, new a0(iCreateTexture, false, bitmap.getWidth(), bitmap.getHeight(), 0, null), this.f316912g));
        return oh5.f0.f319900a;
    }
}
