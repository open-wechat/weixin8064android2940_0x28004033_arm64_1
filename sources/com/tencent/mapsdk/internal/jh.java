package com.tencent.mapsdk.internal;

import com.tencent.mapsdk.internal.je;

/* loaded from: classes15.dex */
public class jh implements Cloneable {

    /* renamed from: d */
    private static final jk<Integer> f31421d = new jc();

    /* renamed from: e */
    private static final jk<Number> f31422e = new ja();

    /* renamed from: a */
    int f31423a;

    /* renamed from: b */
    Class<?> f31424b;

    /* renamed from: c */
    jf f31425c;

    /* renamed from: f */
    private jk f31426f;

    /* renamed from: g */
    private Object f31427g;

    public static class a extends jh {

        /* renamed from: d */
        jb f31428d;

        /* renamed from: e */
        double f31429e;

        private a(int i16, jb jbVar) {
            super(i16, (byte) 0);
            this.f31424b = Float.TYPE;
            this.f31425c = jbVar;
            this.f31428d = jbVar;
        }

        @Override // com.tencent.mapsdk.internal.jh
        /* renamed from: c, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public a clone() {
            a aVar = (a) super.clone();
            aVar.f31428d = (jb) aVar.f31425c;
            return aVar;
        }

        @Override // com.tencent.mapsdk.internal.jh
        public final Object b() {
            return Double.valueOf(this.f31429e);
        }

        @Override // com.tencent.mapsdk.internal.jh
        public final void a(double... dArr) {
            super.a(dArr);
            this.f31428d = (jb) this.f31425c;
        }

        @Override // com.tencent.mapsdk.internal.jh
        public final void a(float f16) {
            this.f31429e = this.f31428d.b(f16);
        }

        public a(int i16, double... dArr) {
            super(i16, (byte) 0);
            a(dArr);
        }

        @Override // com.tencent.mapsdk.internal.jh
        public final void a(it itVar) {
            if (itVar != null) {
                itVar.a(this.f31423a, Double.valueOf(this.f31429e));
            }
        }
    }

    public static class b extends jh {

        /* renamed from: d */
        jd f31430d;

        /* renamed from: e */
        int f31431e;

        private b(int i16, jd jdVar) {
            super(i16, (byte) 0);
            this.f31424b = Integer.TYPE;
            this.f31425c = jdVar;
            this.f31430d = jdVar;
        }

        @Override // com.tencent.mapsdk.internal.jh
        /* renamed from: c */
        public b clone() {
            b bVar = (b) super.clone();
            bVar.f31430d = (jd) bVar.f31425c;
            return bVar;
        }

        @Override // com.tencent.mapsdk.internal.jh
        public final Object b() {
            return Integer.valueOf(this.f31431e);
        }

        @Override // com.tencent.mapsdk.internal.jh
        public final void a(int... iArr) {
            super.a(iArr);
            this.f31430d = (jd) this.f31425c;
        }

        @Override // com.tencent.mapsdk.internal.jh
        public final void a(float f16) {
            this.f31431e = this.f31430d.b(f16);
        }

        public b(int i16, int... iArr) {
            super(i16, (byte) 0);
            a(iArr);
        }

        @Override // com.tencent.mapsdk.internal.jh
        public final void a(it itVar) {
            if (itVar != null) {
                itVar.a(this.f31423a, Integer.valueOf(this.f31431e));
            }
        }
    }

    public /* synthetic */ jh(int i16, byte b16) {
        this(i16);
    }

    public static jh a(int i16, int... iArr) {
        return new b(i16, iArr);
    }

    private void c() {
        if (this.f31426f == null) {
            Class<?> cls = this.f31424b;
            this.f31426f = cls == Integer.class ? f31421d : cls == Double.class ? f31422e : null;
        }
        jk jkVar = this.f31426f;
        if (jkVar != null) {
            this.f31425c.f31419f = jkVar;
        }
    }

    private int d() {
        return this.f31423a;
    }

    public Object b() {
        return this.f31427g;
    }

    public String toString() {
        return this.f31423a + ": " + this.f31425c.toString();
    }

    private jh(int i16) {
        this.f31425c = null;
        this.f31423a = i16;
    }

    public static jh a(int i16, double... dArr) {
        return new a(i16, dArr);
    }

    public static jh a(int i16, Object... objArr) {
        jh jhVar = new jh(i16);
        jhVar.a(objArr);
        jhVar.a((jk) null);
        return jhVar;
    }

    public void a(int... iArr) {
        this.f31424b = Integer.TYPE;
        int length = iArr.length;
        je.b[] bVarArr = new je.b[Math.max(length, 2)];
        if (length == 1) {
            bVarArr[0] = new je.b();
            bVarArr[1] = (je.b) je.a(1.0f, iArr[0]);
        } else {
            bVarArr[0] = (je.b) je.a(0.0f, iArr[0]);
            for (int i16 = 1; i16 < length; i16++) {
                bVarArr[i16] = (je.b) je.a(i16 / (length - 1), iArr[i16]);
            }
        }
        this.f31425c = new jd(bVarArr);
    }

    public void a(double... dArr) {
        this.f31424b = Double.TYPE;
        int length = dArr.length;
        je.a[] aVarArr = new je.a[Math.max(length, 2)];
        if (length == 1) {
            aVarArr[0] = new je.a();
            aVarArr[1] = (je.a) je.a(1.0f, dArr[0]);
        } else {
            aVarArr[0] = (je.a) je.a(0.0f, dArr[0]);
            for (int i16 = 1; i16 < length; i16++) {
                aVarArr[i16] = (je.a) je.a(i16 / (length - 1), dArr[i16]);
            }
        }
        this.f31425c = new jb(aVarArr);
    }

    private void a(je... jeVarArr) {
        int length = jeVarArr.length;
        je[] jeVarArr2 = new je[Math.max(length, 2)];
        for (int i16 = 0; i16 < length; i16++) {
            jeVarArr2[i16] = jeVarArr[i16];
        }
        this.f31425c = new jf(jeVarArr2);
    }

    public final void a(Object... objArr) {
        this.f31424b = objArr[0].getClass();
        this.f31425c = jf.a(objArr);
    }

    @Override // 
    /* renamed from: a */
    public jh clone() {
        try {
            jh jhVar = (jh) super.clone();
            jhVar.f31423a = this.f31423a;
            jhVar.f31425c = this.f31425c.clone();
            jhVar.f31426f = this.f31426f;
            return jhVar;
        } catch (CloneNotSupportedException unused) {
            return null;
        }
    }

    public void a(it itVar) {
        if (itVar != null) {
            itVar.a(this.f31423a, b());
        }
    }

    public final void a(jk jkVar) {
        this.f31426f = jkVar;
        this.f31425c.f31419f = jkVar;
    }

    public void a(float f16) {
        this.f31427g = this.f31425c.a(f16);
    }

    private void a(int i16) {
        this.f31423a = i16;
    }

    private static jh a(int i16, je... jeVarArr) {
        jf jfVar;
        int length = jeVarArr.length;
        int i17 = 0;
        boolean z16 = false;
        boolean z17 = false;
        boolean z18 = false;
        for (je jeVar : jeVarArr) {
            if (jeVar instanceof je.a) {
                z16 = true;
            } else if (jeVar instanceof je.b) {
                z17 = true;
            } else {
                z18 = true;
            }
        }
        if (z16 && !z17 && !z18) {
            je.a[] aVarArr = new je.a[length];
            while (i17 < length) {
                aVarArr[i17] = (je.a) jeVarArr[i17];
                i17++;
            }
            jfVar = new jb(aVarArr);
        } else if (z17 && !z16 && !z18) {
            je.b[] bVarArr = new je.b[length];
            while (i17 < length) {
                bVarArr[i17] = (je.b) jeVarArr[i17];
                i17++;
            }
            jfVar = new jd(bVarArr);
        } else {
            jfVar = new jf(jeVarArr);
        }
        jh jhVar = new jh(i16);
        jhVar.f31425c = jfVar;
        return jhVar;
    }
}
