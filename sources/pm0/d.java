package pm0;

import android.graphics.Bitmap;
import android.graphics.SurfaceTexture;
import com.tencent.mm.sdk.platformtools.m2;
import java.nio.FloatBuffer;
import kotlin.jvm.internal.o;

/* loaded from: classes13.dex */
public class d extends c {

    /* renamed from: t, reason: collision with root package name */
    public final String f328728t;

    public d(int i16, int i17, int i18, int i19, int i26, int i27) {
        super(i16, i17, i18, i19, i26, i27);
        this.f328728t = "MicroMsg.MixRenderer";
    }

    @Override // pm0.c
    public rm0.a f() {
        rm0.b bVar = new rm0.b(this.f328709a, this.f328710b, this.f328711c, this.f328712d, this.f328713e, this.f328714f);
        bVar.f346947q = null;
        return bVar;
    }

    @Override // pm0.c
    public lm0.c g() {
        rm0.a aVar = this.f328715g;
        if (aVar != null) {
            return aVar.f346939i;
        }
        return null;
    }

    @Override // pm0.c
    public void p() {
        SurfaceTexture surfaceTexture = this.f328717i;
        if (surfaceTexture != null) {
            surfaceTexture.updateTexImage();
        }
        lm0.c cVar = this.f328718j;
        int i16 = cVar != null ? cVar.f298746e : -1;
        this.f328721m = i16;
        rm0.a aVar = this.f328715g;
        if (aVar != null) {
            aVar.r(i16);
        }
        super.p();
    }

    public final void v(Bitmap bitmap, Bitmap bitmap2) {
        float f16;
        float f17;
        float f18;
        String str = this.f328728t;
        if (bitmap != null) {
            rm0.a aVar = this.f328715g;
            if (aVar instanceof rm0.b) {
                o.e(aVar, "null cannot be cast to non-null type com.tencent.mm.media.render.proc.GLTextureRenderProcBlend");
                rm0.b.x((rm0.b) aVar, bitmap, false, 2, null);
            } else {
                m2.e(str, "setBlendBitmap data don't match textureRender ", null);
            }
        }
        if (bitmap2 != null) {
            rm0.a aVar2 = this.f328715g;
            if (aVar2 instanceof rm0.b) {
                o.e(aVar2, "null cannot be cast to non-null type com.tencent.mm.media.render.proc.GLTextureRenderProcBlend");
                ((rm0.b) aVar2).G = bitmap2;
            } else {
                m2.e(str, "setBlurBgBitmap data don't match textureRender ", null);
            }
            if (this.f328715g instanceof rm0.b) {
                float f19 = this.f328711c;
                float f26 = this.f328709a;
                float f27 = f19 / f26;
                float f28 = this.f328712d;
                float f29 = this.f328710b;
                float f36 = f28 / f29;
                if (f36 < f27) {
                    float f37 = f26 * f36;
                    f18 = (f19 - f37) / 2.0f;
                    f17 = f37 + f18;
                    f16 = 0.0f;
                } else {
                    float f38 = f29 * f27;
                    float f39 = (f28 - f38) / 2.0f;
                    f16 = f39;
                    f28 = f39 + f38;
                    f17 = f19;
                    f18 = 0.0f;
                }
                m2.j(str, "calcCenterLocation drawWidth:" + this.f328711c + " drawHeight:" + this.f328712d + " textureWidth:" + this.f328709a + " textureHeight:" + this.f328710b + " top:" + f28 + " bottom:" + f16 + " left:" + f18 + " right:" + f17, null);
                rm0.a aVar3 = this.f328715g;
                o.e(aVar3, "null cannot be cast to non-null type com.tencent.mm.media.render.proc.GLTextureRenderProcBlend");
                float[] fArr = ((rm0.b) aVar3).I;
                fArr[0] = f28;
                fArr[1] = f16;
                fArr[2] = f18;
                fArr[3] = f17;
            } else {
                m2.e(str, "calcCenterLocation data don't match textureRender ", null);
            }
            if (this.f328715g instanceof rm0.b) {
                float f46 = this.f328711c;
                float f47 = this.f328709a;
                float f48 = f46 / f47;
                float f49 = this.f328712d;
                float f56 = this.f328710b;
                float f57 = f49 / f56;
                float[] fArr2 = new float[8];
                if (f48 < f57) {
                    float f58 = f56 * f48;
                    float f59 = ((f49 - f58) / f58) / 2.0f;
                    float f66 = 1 + f59;
                    float f67 = 0 - f59;
                    fArr2[0] = 0.0f;
                    fArr2[1] = f66;
                    fArr2[2] = 1.0f;
                    fArr2[3] = f66;
                    fArr2[4] = 0.0f;
                    fArr2[5] = f67;
                    fArr2[6] = 1.0f;
                    fArr2[7] = f67;
                    m2.j(str, "calcBlurBgTextureCoord :[0.0, " + f66 + " \n 1.0, " + f66 + " \n 0.0, " + f67 + " \n 1.0, " + f67 + ']', null);
                } else {
                    float f68 = f47 * f57;
                    float f69 = ((f46 - f68) / f68) / 2.0f;
                    float f76 = 0.0f - f69;
                    float f77 = f69 + 1.0f;
                    fArr2[0] = f76;
                    fArr2[1] = 1.0f;
                    fArr2[2] = f77;
                    fArr2[3] = 1.0f;
                    fArr2[4] = f76;
                    fArr2[5] = 0.0f;
                    fArr2[6] = f77;
                    fArr2[7] = 0.0f;
                }
                rm0.a aVar4 = this.f328715g;
                o.e(aVar4, "null cannot be cast to non-null type com.tencent.mm.media.render.proc.GLTextureRenderProcBlend");
                FloatBuffer floatBuffer = ((rm0.b) aVar4).Y;
                floatBuffer.position(0);
                floatBuffer.put(fArr2);
                floatBuffer.position(0);
            } else {
                m2.e(str, "calcBlurBgTextureCoord data don't match textureRender ", null);
            }
        }
        p();
    }
}
