package xm4;

import android.opengl.GLES20;

/* loaded from: classes13.dex */
public class c {

    /* renamed from: a, reason: collision with root package name */
    public b f425412a;

    /* renamed from: b, reason: collision with root package name */
    public d f425413b;

    /* renamed from: c, reason: collision with root package name */
    public a f425414c;

    /* renamed from: d, reason: collision with root package name */
    public final int f425415d;

    public c() {
        this.f425415d = 0;
        this.f425412a = new b();
        this.f425413b = new d();
        this.f425414c = new a();
    }

    public void a() {
        b bVar = this.f425412a;
        if (bVar != null) {
            int[] iArr = bVar.f425400e;
            if (iArr[0] != 0) {
                GLES20.glDeleteFramebuffers(1, iArr, 0);
                iArr[0] = 0;
            }
            int[] iArr2 = bVar.f425401f;
            if (iArr2[0] != 0) {
                GLES20.glDeleteTextures(1, iArr2, 0);
                iArr2[0] = 0;
            }
            int i16 = bVar.f425402g;
            if (i16 != 0) {
                GLES20.glDeleteProgram(i16);
                bVar.f425402g = 0;
            }
            this.f425412a = null;
        }
        d dVar = this.f425413b;
        if (dVar != null) {
            int[] iArr3 = dVar.f425424e;
            if (iArr3[0] != 0) {
                GLES20.glDeleteFramebuffers(1, iArr3, 0);
                iArr3[0] = 0;
            }
            int[] iArr4 = dVar.f425425f;
            if (iArr4[0] != 0) {
                GLES20.glDeleteTextures(1, iArr4, 0);
                iArr4[0] = 0;
            }
            int i17 = dVar.f425426g;
            if (i17 != 0) {
                GLES20.glDeleteProgram(i17);
                dVar.f425426g = 0;
            }
            this.f425413b = null;
        }
        a aVar = this.f425414c;
        if (aVar != null) {
            for (int i18 = 0; i18 < 3; i18++) {
                int[] iArr5 = aVar.f425383e;
                if (iArr5[i18] != 0) {
                    GLES20.glDeleteFramebuffers(1, iArr5, i18);
                    iArr5[i18] = 0;
                }
                int[] iArr6 = aVar.f425384f;
                if (iArr6[i18] != 0) {
                    GLES20.glDeleteTextures(1, iArr6, i18);
                    iArr6[i18] = 0;
                }
            }
            int i19 = aVar.f425385g;
            if (i19 != 0) {
                GLES20.glDeleteProgram(i19);
                aVar.f425385g = 0;
            }
            this.f425414c = null;
        }
    }

    public int b(int i16, int i17, int i18, int i19) {
        if (i19 == 0) {
            return i16;
        }
        int iD = this.f425412a.d(i16, i17, i18, 1);
        this.f425414c.d(iD, i17, i18, 2);
        d dVar = this.f425413b;
        int[] iArr = this.f425414c.f425384f;
        return dVar.d(iD, iArr[0], iArr[1], iArr[2], i17, i18, i19, 0);
    }

    public int c(int i16, int i17, int i18, int i19, boolean z16) {
        int i26;
        int iMax = Math.max(i17, i18);
        int i27 = ((iMax <= 1344 || z16) && ((iMax > 1344 && z16) || iMax >= 1280)) ? 2 : 0;
        if (i27 == 0 || i18 < 8 || i17 < 8) {
            return i16;
        }
        int i28 = this.f425415d;
        int iD = (i28 == 2 || i28 == 4) ? this.f425412a.d(i16, i17, i18, 1) : this.f425412a.d(i16, i17, i18, 0);
        this.f425414c.d(iD, i17, i18, i27);
        int[] iArr = this.f425414c.f425384f;
        int i29 = iArr[0];
        int i36 = iArr[1];
        int i37 = iArr[2];
        if ((i28 == 2 || i28 == 3 || i28 == 4) && i27 == 2) {
            i29 = i36;
            i26 = i37;
        } else {
            i26 = i36;
        }
        return this.f425413b.d(iD, i29, i26, i37, i17, i18, i27, i19);
    }

    public c(int i16) {
        this.f425415d = i16;
        this.f425412a = new b(i16);
        this.f425413b = new d(i16);
        this.f425414c = new a(i16);
    }
}
