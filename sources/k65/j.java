package k65;

import android.graphics.Bitmap;
import android.opengl.GLES20;
import java.nio.Buffer;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.FloatBuffer;

/* loaded from: classes13.dex */
public abstract class j extends c {

    /* renamed from: k, reason: collision with root package name */
    public int f286668k;

    /* renamed from: l, reason: collision with root package name */
    public int f286669l;

    /* renamed from: m, reason: collision with root package name */
    public int f286670m;

    /* renamed from: n, reason: collision with root package name */
    public Bitmap f286671n;

    public j(String str, String str2) {
        super(str, str2);
        this.f286670m = -1;
        j(l.NORMAL, false, false);
    }

    @Override // k65.c
    public void a() {
        GLES20.glDeleteTextures(1, new int[]{this.f286670m}, 0);
        this.f286670m = -1;
    }

    @Override // k65.c
    public void b(int i16, int i17, int i18, FloatBuffer floatBuffer, FloatBuffer floatBuffer2) {
        GLES20.glUseProgram(this.f286628d);
        h();
        GLES20.glClearColor(0.0f, 0.0f, 0.0f, 0.0f);
        GLES20.glClear(16384);
        floatBuffer.position(0);
        GLES20.glVertexAttribPointer(this.f286629e, 2, 5126, false, 0, (Buffer) floatBuffer);
        GLES20.glEnableVertexAttribArray(this.f286629e);
        floatBuffer2.position(0);
        GLES20.glVertexAttribPointer(this.f286631g, 2, 5126, false, 0, (Buffer) floatBuffer2);
        GLES20.glEnableVertexAttribArray(this.f286631g);
        if (i16 != -1) {
            GLES20.glActiveTexture(33984);
            GLES20.glBindTexture(3553, i16);
            GLES20.glUniform1i(this.f286630f, 0);
        }
        floatBuffer2.position(0);
        GLES20.glVertexAttribPointer(this.f286668k, 2, 5126, false, 0, (Buffer) floatBuffer2);
        GLES20.glEnableVertexAttribArray(this.f286668k);
        if (i17 != -1) {
            GLES20.glActiveTexture(33987);
            GLES20.glBindTexture(3553, i17);
            GLES20.glUniform1i(this.f286669l, 3);
        }
        GLES20.glViewport(0, 0, this.f286632h, this.f286633i);
        GLES20.glDrawArrays(5, 0, 4);
        GLES20.glDisableVertexAttribArray(this.f286629e);
        GLES20.glDisableVertexAttribArray(this.f286631g);
        GLES20.glDisableVertexAttribArray(0);
        GLES20.glDisableVertexAttribArray(this.f286668k);
        GLES20.glBindTexture(3553, 0);
    }

    @Override // k65.c
    public void c(int i16, FloatBuffer floatBuffer, FloatBuffer floatBuffer2) {
        GLES20.glEnableVertexAttribArray(this.f286668k);
        GLES20.glActiveTexture(33986);
        GLES20.glBindTexture(3553, this.f286670m);
        GLES20.glUniform1i(this.f286669l, 2);
        floatBuffer2.position(0);
        GLES20.glVertexAttribPointer(this.f286668k, 2, 5126, false, 0, (Buffer) floatBuffer2);
    }

    @Override // k65.c
    public void d(int i16, FloatBuffer floatBuffer, FloatBuffer floatBuffer2) {
    }

    @Override // k65.c
    public void e() {
        super.e();
        this.f286668k = GLES20.glGetAttribLocation(this.f286628d, "inputTextureCoordinate2");
        this.f286669l = GLES20.glGetUniformLocation(this.f286628d, "inputImageTexture2");
        GLES20.glEnableVertexAttribArray(this.f286668k);
        Bitmap bitmap = this.f286671n;
        if (bitmap == null || bitmap.isRecycled()) {
            return;
        }
        i(this.f286671n);
    }

    public void i(Bitmap bitmap) {
        if (bitmap == null || !bitmap.isRecycled()) {
            this.f286671n = bitmap;
            if (bitmap == null) {
                return;
            }
            g(new i(this, bitmap));
        }
    }

    public void j(l lVar, boolean z16, boolean z17) {
        float[] fArrB = o.b(lVar, z16, z17);
        FloatBuffer floatBufferAsFloatBuffer = ByteBuffer.allocateDirect(32).order(ByteOrder.nativeOrder()).asFloatBuffer();
        floatBufferAsFloatBuffer.put(fArrB);
        floatBufferAsFloatBuffer.flip();
    }
}
