package k65;

import android.opengl.GLES20;
import com.github.henryye.nativeiv.bitmap.NativeBitmapStruct;
import com.google.android.gms.gcm.Task;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.FloatBuffer;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes13.dex */
public class f extends c {
    public boolean A;
    public FloatBuffer C;
    public FloatBuffer D;

    /* renamed from: k, reason: collision with root package name */
    public final d f286643k;

    /* renamed from: l, reason: collision with root package name */
    public final e f286644l;

    /* renamed from: m, reason: collision with root package name */
    public final c f286645m;

    /* renamed from: n, reason: collision with root package name */
    public c f286646n;

    /* renamed from: o, reason: collision with root package name */
    public final List f286647o;

    /* renamed from: p, reason: collision with root package name */
    public List f286648p;

    /* renamed from: q, reason: collision with root package name */
    public int[] f286649q;

    /* renamed from: r, reason: collision with root package name */
    public int[] f286650r;

    /* renamed from: s, reason: collision with root package name */
    public int[] f286651s;

    /* renamed from: t, reason: collision with root package name */
    public int f286652t;

    /* renamed from: u, reason: collision with root package name */
    public final FloatBuffer f286653u;

    /* renamed from: v, reason: collision with root package name */
    public ByteBuffer f286654v;

    /* renamed from: y, reason: collision with root package name */
    public int f286657y;

    /* renamed from: z, reason: collision with root package name */
    public int f286658z;

    /* renamed from: w, reason: collision with root package name */
    public int f286655w = 0;

    /* renamed from: x, reason: collision with root package name */
    public int f286656x = 0;
    public boolean B = false;

    public f(boolean z16) {
        this.A = false;
        ArrayList arrayList = new ArrayList();
        this.f286647o = arrayList;
        FloatBuffer floatBufferAsFloatBuffer = ByteBuffer.allocateDirect(32).order(ByteOrder.nativeOrder()).asFloatBuffer();
        this.C = floatBufferAsFloatBuffer;
        floatBufferAsFloatBuffer.put(new float[]{-1.0f, -1.0f, 1.0f, -1.0f, -1.0f, 1.0f, 1.0f, 1.0f});
        this.C.position(0);
        FloatBuffer floatBufferAsFloatBuffer2 = ByteBuffer.allocateDirect(32).order(ByteOrder.nativeOrder()).asFloatBuffer();
        this.D = floatBufferAsFloatBuffer2;
        floatBufferAsFloatBuffer2.put(new float[]{0.0f, 0.0f, 1.0f, 0.0f, 0.0f, 1.0f, 1.0f, 1.0f});
        this.D.position(0);
        float[] fArrB = o.b(l.NORMAL, false, true);
        FloatBuffer floatBufferAsFloatBuffer3 = ByteBuffer.allocateDirect(fArrB.length * 4).order(ByteOrder.nativeOrder()).asFloatBuffer();
        this.f286653u = floatBufferAsFloatBuffer3;
        floatBufferAsFloatBuffer3.put(fArrB).position(0);
        d dVar = new d();
        this.f286643k = dVar;
        e eVar = new e();
        this.f286644l = eVar;
        c cVar = new c();
        this.f286645m = cVar;
        if (z16) {
            this.f286646n = new c();
        }
        this.A = z16;
        arrayList.add(dVar);
        arrayList.add(eVar);
        arrayList.add(cVar);
        if (z16) {
            arrayList.add(this.f286646n);
        }
        n();
    }

    @Override // k65.c
    public void a() {
        j();
        Iterator it = ((ArrayList) this.f286647o).iterator();
        while (it.hasNext()) {
            c cVar = (c) it.next();
            cVar.f286634j = false;
            GLES20.glDeleteProgram(cVar.f286628d);
            cVar.a();
        }
        this.f286656x = 0;
        this.f286655w = 0;
    }

    @Override // k65.c
    public void b(int i16, int i17, int i18, FloatBuffer floatBuffer, FloatBuffer floatBuffer2) {
        int[] iArr;
        h();
        if (!this.f286634j || (iArr = this.f286649q) == null || this.f286651s == null || this.f286648p == null) {
            return;
        }
        try {
            GLES20.glBindFramebuffer(36160, iArr[0]);
            GLES20.glClearColor(0.0f, 0.0f, 0.0f, 0.0f);
            this.f286643k.b(i16, this.f286651s[1], i16, this.C, this.D);
            GLES20.glBindFramebuffer(36160, 0);
            if (this.A) {
                GLES20.glBindFramebuffer(36160, this.f286649q[1]);
                GLES20.glClearColor(0.0f, 0.0f, 0.0f, 0.0f);
                e eVar = this.f286644l;
                int[] iArr2 = this.f286651s;
                eVar.b(i16, iArr2[1], iArr2[0], this.C, this.f286653u);
                k();
                GLES20.glBindFramebuffer(36160, 0);
                this.f286646n.b(this.f286651s[1], i16, i16, floatBuffer, floatBuffer2);
            } else {
                GLES20.glBindFramebuffer(36160, this.f286650r[0]);
                GLES20.glClearColor(0.0f, 0.0f, 0.0f, 0.0f);
                e eVar2 = this.f286644l;
                int[] iArr3 = this.f286651s;
                eVar2.b(i16, iArr3[1], iArr3[0], this.C, this.D);
                GLES20.glBindFramebuffer(36160, 0);
            }
            GLES20.glBindFramebuffer(36160, this.f286649q[1]);
            GLES20.glClearColor(0.0f, 0.0f, 0.0f, 0.0f);
            c cVar = this.f286645m;
            int i19 = this.f286652t;
            cVar.b(i19, i19, i19, this.C, this.D);
            GLES20.glBindFramebuffer(36160, 0);
        } catch (IndexOutOfBoundsException | Exception unused) {
        }
    }

    @Override // k65.c
    public void e() {
        super.e();
        Iterator it = ((ArrayList) this.f286647o).iterator();
        while (it.hasNext()) {
            c cVar = (c) it.next();
            cVar.e();
            cVar.f286634j = true;
        }
    }

    @Override // k65.c
    public void f(int i16, int i17) {
        int i18;
        boolean z16;
        if (i16 <= 0 || i17 <= 0) {
            return;
        }
        if (this.f286655w == i16 && this.f286656x == i17 && !this.B) {
            return;
        }
        this.f286655w = i16;
        this.f286656x = i17;
        d dVar = this.f286643k;
        dVar.g(new b(dVar, dVar.f286640t, i16));
        dVar.g(new b(dVar, dVar.f286641u, i17));
        int i19 = this.f286655w;
        int i26 = this.f286656x;
        this.f286632h = i19;
        this.f286633i = i26;
        if (this.f286649q != null) {
            j();
        }
        int[] iArr = this.f286651s;
        if (iArr != null) {
            GLES20.glDeleteTextures(iArr.length, iArr, 0);
            this.f286651s = null;
        }
        ArrayList arrayList = (ArrayList) this.f286647o;
        int size = arrayList.size();
        for (int i27 = 0; i27 < size; i27++) {
            if (i27 < size - 1) {
                ((c) arrayList.get(i27)).f(this.f286655w, this.f286656x);
            } else if (this.A) {
                ((c) arrayList.get(i27)).f(this.f286657y, this.f286658z);
            } else {
                ((c) arrayList.get(i27)).f(this.f286655w, this.f286656x);
            }
        }
        List list = this.f286648p;
        if (list == null || ((ArrayList) list).size() <= 0) {
            return;
        }
        int i28 = 1;
        int size2 = ((ArrayList) this.f286648p).size() - 1;
        this.f286649q = new int[size2];
        this.f286651s = new int[size2];
        int i29 = 0;
        while (i29 < size2) {
            GLES20.glGenFramebuffers(i28, this.f286649q, i29);
            GLES20.glBindFramebuffer(36160, this.f286649q[i29]);
            GLES20.glGenTextures(i28, this.f286651s, i29);
            GLES20.glBindTexture(3553, this.f286651s[i29]);
            GLES20.glTexImage2D(3553, 0, NativeBitmapStruct.GLFormat.GL_RGBA, this.f286655w, this.f286656x, 0, NativeBitmapStruct.GLFormat.GL_RGBA, NativeBitmapStruct.GLType.GL_UNSIGNED_BYTE, null);
            GLES20.glTexParameterf(3553, Task.EXTRAS_LIMIT_BYTES, 9729.0f);
            GLES20.glTexParameterf(3553, 10241, 9729.0f);
            GLES20.glTexParameterf(3553, 10242, 33071.0f);
            GLES20.glTexParameterf(3553, 10243, 33071.0f);
            GLES20.glFramebufferTexture2D(36160, 36064, 3553, this.f286651s[i29], 0);
            GLES20.glBindTexture(3553, 0);
            GLES20.glBindFramebuffer(36160, 0);
            i29++;
            i28 = 1;
        }
        if (!this.A) {
            i();
        }
        int i36 = this.f286655w;
        int i37 = this.f286656x;
        int size3 = ((ArrayList) this.f286648p).size();
        int i38 = 0;
        while (i38 < size3 - 1) {
            if (this.f286651s[i38] == -1) {
                GLES20.glBindFramebuffer(36160, this.f286649q[i38]);
                GLES20.glGenTextures(1, this.f286651s, i38);
                GLES20.glBindTexture(3553, this.f286651s[i38]);
                i18 = i38;
                GLES20.glTexImage2D(3553, 0, NativeBitmapStruct.GLFormat.GL_RGBA, i36, i37, 0, NativeBitmapStruct.GLFormat.GL_RGBA, NativeBitmapStruct.GLType.GL_UNSIGNED_BYTE, null);
                GLES20.glTexParameterf(3553, Task.EXTRAS_LIMIT_BYTES, 9729.0f);
                GLES20.glTexParameterf(3553, 10241, 9729.0f);
                GLES20.glTexParameterf(3553, 10242, 33071.0f);
                GLES20.glTexParameterf(3553, 10243, 33071.0f);
                z16 = false;
                GLES20.glFramebufferTexture2D(36160, 36064, 3553, this.f286651s[i18], 0);
                GLES20.glBindTexture(3553, 0);
                GLES20.glBindFramebuffer(36160, 0);
            } else {
                i18 = i38;
                z16 = false;
            }
            i38 = i18 + 1;
        }
        if (this.A || this.f286650r[0] != -1) {
            return;
        }
        i();
    }

    public void i() {
        if (this.A) {
            return;
        }
        int[] iArr = this.f286650r;
        if (iArr != null) {
            GLES20.glDeleteFramebuffers(iArr.length, iArr, 0);
            this.f286650r = null;
        }
        if (this.f286650r == null) {
            int[] iArr2 = new int[1];
            this.f286650r = iArr2;
            GLES20.glGenFramebuffers(1, iArr2, 0);
        }
        GLES20.glBindFramebuffer(36160, this.f286650r[0]);
        GLES20.glBindTexture(3553, this.f286652t);
        GLES20.glTexImage2D(3553, 0, NativeBitmapStruct.GLFormat.GL_RGBA, this.f286655w, this.f286656x, 0, NativeBitmapStruct.GLFormat.GL_RGBA, NativeBitmapStruct.GLType.GL_UNSIGNED_BYTE, null);
        GLES20.glTexParameterf(3553, Task.EXTRAS_LIMIT_BYTES, 9729.0f);
        GLES20.glTexParameterf(3553, 10241, 9729.0f);
        GLES20.glTexParameterf(3553, 10242, 33071.0f);
        GLES20.glTexParameterf(3553, 10243, 33071.0f);
        GLES20.glFramebufferTexture2D(36160, 36064, 3553, this.f286652t, 0);
        GLES20.glBindTexture(3553, 0);
        GLES20.glBindFramebuffer(36160, 0);
    }

    public final void j() {
        int[] iArr = this.f286651s;
        if (iArr != null) {
            GLES20.glDeleteTextures(iArr.length, iArr, 0);
            this.f286651s = null;
        }
        int[] iArr2 = this.f286649q;
        if (iArr2 != null) {
            GLES20.glDeleteFramebuffers(iArr2.length, iArr2, 0);
            this.f286649q = null;
        }
        int[] iArr3 = this.f286650r;
        if (iArr3 != null) {
            GLES20.glDeleteFramebuffers(iArr3.length, iArr3, 0);
            this.f286650r = null;
        }
    }

    public final void k() {
        ByteBuffer byteBuffer = this.f286654v;
        if (byteBuffer == null || byteBuffer.capacity() < this.f286656x * this.f286655w * 4) {
            this.f286654v = ByteBuffer.allocateDirect(this.f286656x * this.f286655w * 4).order(ByteOrder.nativeOrder());
        }
        this.f286654v.position(0);
        GLES20.glReadPixels(0, 0, this.f286655w, this.f286656x, NativeBitmapStruct.GLFormat.GL_RGBA, NativeBitmapStruct.GLType.GL_UNSIGNED_BYTE, this.f286654v);
        this.f286654v.position(0);
        this.f286654v.array();
        GLES20.glBindFramebuffer(36160, 0);
    }

    public void l(int i16, float[] fArr, float[] fArr2) {
        for (int i17 = 0; i17 < 8; i17++) {
            fArr2[i17] = fArr[i17];
        }
        if (i16 == 1) {
            float f16 = fArr2[0];
            float f17 = fArr2[1];
            fArr2[0] = fArr2[4];
            fArr2[1] = fArr2[5];
            fArr2[4] = fArr2[6];
            fArr2[5] = fArr2[7];
            fArr2[6] = fArr2[2];
            fArr2[7] = fArr2[3];
            fArr2[2] = f16;
            fArr2[3] = f17;
            return;
        }
        if (i16 != 2) {
            if (i16 != 3) {
                return;
            }
            float f18 = fArr2[0];
            float f19 = fArr2[1];
            fArr2[0] = fArr2[2];
            fArr2[1] = fArr2[3];
            fArr2[2] = fArr2[6];
            fArr2[3] = fArr2[7];
            fArr2[6] = fArr2[4];
            fArr2[7] = fArr2[5];
            fArr2[4] = f18;
            fArr2[5] = f19;
            return;
        }
        float f26 = fArr2[0];
        fArr2[0] = fArr2[6];
        fArr2[6] = f26;
        float f27 = fArr2[1];
        fArr2[1] = fArr2[7];
        fArr2[7] = f27;
        float f28 = fArr2[2];
        fArr2[2] = fArr2[4];
        fArr2[4] = f28;
        float f29 = fArr2[3];
        fArr2[3] = fArr2[5];
        fArr2[5] = f29;
    }

    public void m(boolean z16) {
        this.A = z16;
        if (this.f286646n == null) {
            c cVar = new c();
            this.f286646n = cVar;
            ((ArrayList) this.f286647o).add(cVar);
            this.B = true;
            n();
            c cVar2 = this.f286646n;
            cVar2.e();
            cVar2.f286634j = true;
            f(this.f286655w, this.f286656x);
        }
        this.B = false;
    }

    public void n() {
        List list = this.f286647o;
        if (list == null) {
            return;
        }
        List list2 = this.f286648p;
        if (list2 == null) {
            this.f286648p = new ArrayList();
        } else {
            list2.clear();
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            this.f286648p.add((c) it.next());
        }
    }
}
