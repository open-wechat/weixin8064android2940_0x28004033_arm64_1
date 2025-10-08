package od4;

import android.opengl.GLES20;
import com.tencent.mm.plugin.voip.video.OpenGlRender;
import com.tencent.mm.sdk.platformtools.m2;
import java.nio.ByteBuffer;
import wm4.k4;

/* loaded from: classes13.dex */
public class v implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ OpenGlRender f318851d;

    public v(OpenGlRender openGlRender) {
        this.f318851d = openGlRender;
    }

    @Override // java.lang.Runnable
    public void run() {
        int i16 = OpenGlRender.B;
        m2.j("OpenGlRender", "onSurfaceDestroyed release renderer", null);
        sd4.b bVar = this.f318851d.f167022l;
        if (bVar != null) {
            synchronized (bVar) {
                if (bVar.f354940d) {
                    m2.j("MicroMsg.FilterRenderer", "%s do destroy", Integer.valueOf(bVar.hashCode()));
                    bVar.getClass();
                    rm0.e eVar = bVar.f354939c;
                    if (eVar != null) {
                        eVar.n();
                        bVar.f354939c = null;
                    }
                    lm0.c[] cVarArr = {null, null, null, null, null};
                    for (int i17 = 0; i17 < 5; i17++) {
                        lm0.c cVar = cVarArr[i17];
                        if (cVar != null) {
                            cVar.close();
                        }
                    }
                    GLES20.glDeleteProgram(0);
                    GLES20.glDeleteProgram(0);
                    bVar.getClass();
                    GLES20.glBindTexture(3553, 0);
                    GLES20.glBindFramebuffer(36160, 0);
                    GLES20.glClearColor(0.0f, 0.0f, 0.0f, 0.0f);
                    GLES20.glClear(16640);
                    GLES20.glFinish();
                    ByteBuffer byteBuffer = bVar.f354937a;
                    if (byteBuffer != null) {
                        byteBuffer.clear();
                    }
                    ByteBuffer byteBuffer2 = bVar.f354938b;
                    if (byteBuffer2 != null) {
                        byteBuffer2.clear();
                    }
                    bVar.f354937a = null;
                    bVar.f354938b = null;
                    bVar.f354940d = false;
                }
            }
        }
        td4.g gVar = this.f318851d.f167023m;
        if (gVar != null) {
            m2.j("MicroMsg.VoipRenderer", "%s do destroy", Integer.valueOf(gVar.hashCode()));
            if (gVar.f363758a != null) {
                gVar.f363758a.f();
            }
            if (gVar.f363759b != null) {
                td4.b bVar2 = gVar.f363759b;
                synchronized (bVar2) {
                    m2.j("MicroMsg.VoipGLHProgram", "%s do destroy", Integer.valueOf(bVar2.hashCode()));
                    GLES20.glDeleteProgram(bVar2.f363723a);
                    bVar2.f363723a = -1;
                }
            }
            gVar.f363758a = null;
            gVar.f363759b = null;
        }
        k4 k4Var = this.f318851d.f167024n;
        if (k4Var != null) {
            k4Var.o();
            this.f318851d.f167024n = null;
        }
    }
}
