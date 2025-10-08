package mn2;

import android.opengl.GLES20;
import com.github.henryye.nativeiv.bitmap.NativeBitmapStruct;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.xeffect.VLogDirector;
import oh5.f0;

/* loaded from: classes13.dex */
public final class p extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ t f305982d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p(t tVar) {
        super(0);
        this.f305982d = tVar;
    }

    @Override // di5.a
    public Object invoke() {
        VLogDirector vLogDirector = new VLogDirector();
        t tVar = this.f305982d;
        tVar.f305996k = vLogDirector;
        vLogDirector.c();
        tVar.f305996k.g(0, 0, tVar.f305986a, tVar.f305987b);
        tVar.f305996k.g(0, 0, tVar.f305986a, tVar.f305987b);
        VLogDirector vLogDirector2 = tVar.f305996k;
        int i16 = tVar.f305986a;
        int i17 = tVar.f305987b;
        vLogDirector2.f201421c = i16;
        vLogDirector2.f201422d = i17;
        lm0.c cVar = new lm0.c(true, 15L);
        GLES20.glBindTexture(3553, cVar.f298746e);
        GLES20.glTexImage2D(3553, 0, NativeBitmapStruct.GLFormat.GL_RGBA, tVar.f305986a, tVar.f305987b, 0, NativeBitmapStruct.GLFormat.GL_RGBA, NativeBitmapStruct.GLType.GL_UNSIGNED_BYTE, null);
        GLES20.glBindTexture(3553, 0);
        tVar.f305998m = cVar;
        m2.j(tVar.f305988c, "initVLogDirector finished size:[" + tVar.f305986a + ',' + tVar.f305987b + ']', null);
        return f0.f319900a;
    }
}
