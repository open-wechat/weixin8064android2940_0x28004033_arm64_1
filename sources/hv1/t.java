package hv1;

import android.graphics.Rect;
import android.opengl.GLES20;
import com.github.henryye.nativeiv.bitmap.NativeBitmapStruct;
import lc0.u;
import lc0.y;
import wm4.k4;

/* loaded from: classes13.dex */
public final class t extends pm0.c {
    public int A;
    public final Rect B;

    /* renamed from: t, reason: collision with root package name */
    public int f265315t;

    /* renamed from: u, reason: collision with root package name */
    public rm0.a f265316u;

    /* renamed from: v, reason: collision with root package name */
    public s f265317v;

    /* renamed from: w, reason: collision with root package name */
    public k4 f265318w;

    /* renamed from: x, reason: collision with root package name */
    public ou4.j f265319x;

    /* renamed from: y, reason: collision with root package name */
    public lm0.c f265320y;

    /* renamed from: z, reason: collision with root package name */
    public int f265321z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t(int i16, int i17, kotlin.jvm.internal.i iVar) {
        super(0, 0, 0, 0, 1, 2, 15, null);
        i16 = (i17 & 1) != 0 ? 0 : i16;
        this.f265315t = i16;
        this.B = new Rect();
    }

    @Override // pm0.c
    public rm0.a f() {
        this.f265320y = lm0.b.b(true, 8L);
        rm0.a aVar = this.f265316u;
        if (aVar != null) {
            aVar.n();
        }
        rm0.c cVar = new rm0.c(this.f328709a, this.f328710b, this.f265321z, this.A, 2, 2);
        this.f265316u = cVar;
        cVar.f346945o = true;
        s sVar = this.f265317v;
        if (sVar != null) {
            sVar.n();
        }
        s sVar2 = new s(this.f265321z, this.A, this.f328711c, this.f328712d, 1, 0, 32, null);
        this.f265317v = sVar2;
        lm0.c cVar2 = this.f265320y;
        kotlin.jvm.internal.o.d(cVar2);
        sVar2.K = cVar2.f298746e;
        k4 k4Var = this.f265318w;
        if (k4Var != null) {
            k4Var.o();
        }
        k4 k4Var2 = new k4(0, false, false, false, false, false, u.f297411f, null, false, 445, null);
        this.f265318w = k4Var2;
        k4Var2.D(true);
        k4 k4Var3 = this.f265318w;
        if (k4Var3 != null) {
            k4Var3.I(false);
        }
        k4 k4Var4 = this.f265318w;
        if (k4Var4 != null) {
            k4Var4.i(this.f265319x);
        }
        k4 k4Var5 = this.f265318w;
        if (k4Var5 != null) {
            k4Var5.K(this.f265321z, this.A);
        }
        return cVar;
    }

    @Override // pm0.c
    public void n(boolean z16) {
        super.n(z16);
        s sVar = this.f265317v;
        if (sVar != null) {
            sVar.n();
        }
        k4 k4Var = this.f265318w;
        if (k4Var != null) {
            k4Var.o();
        }
        this.f265318w = null;
        lm0.c cVar = this.f265320y;
        if (cVar != null) {
            cVar.close();
        }
    }

    @Override // pm0.c
    public void p() {
        lm0.c cVar;
        super.p();
        rm0.a aVar = this.f265316u;
        int i16 = (aVar == null || (cVar = aVar.f346939i) == null) ? -1 : cVar.f298746e;
        k4 k4Var = this.f265318w;
        if (k4Var != null) {
            y.a(k4Var, i16, false, 0, false, 14, null);
        }
        lm0.c cVar2 = this.f265320y;
        kotlin.jvm.internal.o.d(cVar2);
        int i17 = cVar2.f298746e;
        int i18 = this.f265321z;
        int i19 = this.A;
        GLES20.glBindTexture(3553, i17);
        GLES20.glTexImage2D(3553, 0, NativeBitmapStruct.GLFormat.GL_RGBA, i18, i19, 0, NativeBitmapStruct.GLFormat.GL_RGBA, NativeBitmapStruct.GLType.GL_UNSIGNED_BYTE, null);
        GLES20.glBindTexture(3553, 0);
        k4 k4Var2 = this.f265318w;
        if (k4Var2 != null) {
            lm0.c cVar3 = this.f265320y;
            kotlin.jvm.internal.o.d(cVar3);
            y.c(k4Var2, i16, cVar3.f298746e, 0L, 0, false, false, false, 124, null);
        }
        s sVar = this.f265317v;
        if (sVar != null) {
            sVar.o();
        }
    }

    @Override // pm0.c
    public void t(int i16, int i17) {
        super.t(i16, i17);
        w();
        rm0.a aVar = this.f265316u;
        if (aVar != null) {
            aVar.u(this.f265321z, this.A);
        }
        s sVar = this.f265317v;
        if (sVar != null) {
            sVar.w(this.f265321z, this.A);
        }
        s sVar2 = this.f265317v;
        if (sVar2 != null) {
            sVar2.u(this.f328711c, this.f328712d);
        }
        v();
    }

    public final void v() {
        s sVar;
        int i16 = this.f265315t;
        if (i16 == 0) {
            s sVar2 = this.f265317v;
            if (sVar2 != null) {
                sVar2.L = true;
                sVar2.M = this.f265321z * 0.06666667f;
            }
        } else if (i16 == 2 && (sVar = this.f265317v) != null) {
            sVar.L = false;
            sVar.M = 0.0f;
        }
        Rect rect = this.B;
        if (rect.isEmpty()) {
            s sVar3 = this.f265317v;
            if (sVar3 != null) {
                sVar3.O.set(0, 0, this.f328711c, this.f328712d);
                return;
            }
            return;
        }
        s sVar4 = this.f265317v;
        if (sVar4 != null) {
            sVar4.O.set(rect.left, rect.top, rect.right, rect.bottom);
        }
    }

    public final void w() {
        int i16 = this.f265315t;
        if (i16 == 0) {
            this.f265321z = 640;
            this.A = 640;
        } else if (i16 == 1) {
            this.f265321z = 640;
            this.A = 1137;
        } else if (i16 == 2) {
            int i17 = this.f328711c;
            if (i17 > 640) {
                this.f265321z = 640;
                this.A = (this.f328712d * 640) / i17;
            } else {
                this.f265321z = i17;
                this.A = this.f328712d;
            }
        }
        int i18 = (this.A * 160) / this.f265321z;
    }
}
