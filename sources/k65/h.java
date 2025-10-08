package k65;

import android.graphics.Bitmap;
import android.opengl.GLES20;
import java.nio.Buffer;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.FloatBuffer;

/* loaded from: classes13.dex */
public abstract class h extends j {

    /* renamed from: o, reason: collision with root package name */
    public int f286661o;

    /* renamed from: p, reason: collision with root package name */
    public int f286662p;

    /* renamed from: q, reason: collision with root package name */
    public int f286663q;

    /* renamed from: r, reason: collision with root package name */
    public int f286664r;

    /* renamed from: s, reason: collision with root package name */
    public Bitmap f286665s;

    public h(String str) {
        super("attribute vec4 position;\nattribute vec4 inputTextureCoordinate;\nattribute vec4 inputTextureCoordinate2;\nattribute vec4 inputTextureCoordinate3;\n \nvarying vec2 textureCoordinate;\nvarying vec2 textureCoordinate2;\nvarying vec2 textureCoordinate3;\n \nvoid main()\n{\n    gl_Position = position;\n    textureCoordinate = inputTextureCoordinate.xy;\n    textureCoordinate2 = inputTextureCoordinate2.xy;\n    textureCoordinate3 = inputTextureCoordinate3.xy;\n}", str);
        this.f286664r = -1;
        j(l.NORMAL, false, false);
    }

    @Override // k65.j, k65.c
    public void a() {
        super.a();
        GLES20.glDeleteTextures(1, new int[]{this.f286664r}, 0);
        this.f286664r = -1;
    }

    @Override // k65.j, k65.c
    public void b(int i16, int i17, int i18, FloatBuffer floatBuffer, FloatBuffer floatBuffer2) {
        GLES20.glUseProgram(this.f286628d);
        h();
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
        GLES20.glActiveTexture(33986);
        GLES20.glBindTexture(3553, i17);
        GLES20.glUniform1i(this.f286669l, 2);
        floatBuffer2.position(0);
        GLES20.glVertexAttribPointer(this.f286661o, 2, 5126, false, 0, (Buffer) floatBuffer2);
        GLES20.glEnableVertexAttribArray(this.f286661o);
        GLES20.glActiveTexture(33987);
        GLES20.glBindTexture(3553, i18);
        GLES20.glUniform1i(this.f286662p, 3);
        GLES20.glViewport(0, 0, this.f286632h, this.f286633i);
        GLES20.glDrawArrays(5, 0, 4);
        GLES20.glDisableVertexAttribArray(this.f286629e);
        GLES20.glDisableVertexAttribArray(this.f286631g);
        GLES20.glDisableVertexAttribArray(0);
        GLES20.glDisableVertexAttribArray(this.f286668k);
        GLES20.glDisableVertexAttribArray(this.f286663q);
        GLES20.glDisableVertexAttribArray(this.f286661o);
        GLES20.glBindTexture(3553, 0);
    }

    @Override // k65.j, k65.c
    public void e() {
        super.e();
        this.f286663q = GLES20.glGetAttribLocation(this.f286628d, "position");
        this.f286661o = GLES20.glGetAttribLocation(this.f286628d, "inputTextureCoordinate3");
        this.f286662p = GLES20.glGetUniformLocation(this.f286628d, "inputImageTexture3");
        GLES20.glEnableVertexAttribArray(this.f286661o);
        Bitmap bitmap = this.f286665s;
        if (bitmap == null || bitmap.isRecycled()) {
            return;
        }
        i(this.f286665s);
    }

    @Override // k65.j
    public void i(Bitmap bitmap) {
        if (bitmap == null || !bitmap.isRecycled()) {
            this.f286665s = bitmap;
            if (bitmap == null) {
                return;
            }
            g(new g(this, bitmap));
        }
    }

    @Override // k65.j
    public void j(l lVar, boolean z16, boolean z17) {
        float[] fArrB = o.b(lVar, z16, z17);
        FloatBuffer floatBufferAsFloatBuffer = ByteBuffer.allocateDirect(32).order(ByteOrder.nativeOrder()).asFloatBuffer();
        floatBufferAsFloatBuffer.put(fArrB);
        floatBufferAsFloatBuffer.flip();
    }
}
