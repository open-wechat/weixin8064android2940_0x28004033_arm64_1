package uj5;

import com.tencent.mapsdk.internal.rv;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* loaded from: classes14.dex */
public final class n {

    /* renamed from: d, reason: collision with root package name */
    public static final n f373493d = new n(true);

    /* renamed from: a, reason: collision with root package name */
    public final w0 f373494a;

    /* renamed from: b, reason: collision with root package name */
    public boolean f373495b;

    /* renamed from: c, reason: collision with root package name */
    public boolean f373496c = false;

    public n() {
        int i16 = w0.f373533i;
        this.f373494a = new p0(16);
    }

    public static int c(g1 g1Var, Object obj) throws UnsupportedEncodingException {
        switch (g1Var.ordinal()) {
            case 0:
                ((Double) obj).doubleValue();
                return 8;
            case 1:
                ((Float) obj).floatValue();
                return 4;
            case 2:
                return j.g(((Long) obj).longValue());
            case 3:
                return j.g(((Long) obj).longValue());
            case 4:
                return j.c(((Integer) obj).intValue());
            case 5:
                ((Long) obj).longValue();
                return 8;
            case 6:
                ((Integer) obj).intValue();
                return 4;
            case 7:
                ((Boolean) obj).booleanValue();
                return 1;
            case 8:
                try {
                    byte[] bytes = ((String) obj).getBytes(rv.f32703b);
                    return j.f(bytes.length) + bytes.length;
                } catch (UnsupportedEncodingException e16) {
                    throw new RuntimeException("UTF-8 not supported.", e16);
                }
            case 9:
                return ((h0) obj).getSerializedSize();
            case 10:
                return j.e((h0) obj);
            case 11:
                if (obj instanceof g) {
                    g gVar = (g) obj;
                    return j.f(gVar.size()) + gVar.size();
                }
                byte[] bArr = (byte[]) obj;
                return j.f(bArr.length) + bArr.length;
            case 12:
                return j.f(((Integer) obj).intValue());
            case 13:
                return obj instanceof w ? j.c(((w) obj).getNumber()) : j.c(((Integer) obj).intValue());
            case 14:
                ((Integer) obj).intValue();
                return 4;
            case 15:
                ((Long) obj).longValue();
                return 8;
            case 16:
                int iIntValue = ((Integer) obj).intValue();
                return j.f((iIntValue >> 31) ^ (iIntValue << 1));
            case 17:
                long jLongValue = ((Long) obj).longValue();
                return j.g((jLongValue >> 63) ^ (jLongValue << 1));
            default:
                throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
        }
    }

    public static int d(m mVar, Object obj) {
        t tVar = (t) mVar;
        g1 g1Var = tVar.f373517e;
        int i16 = tVar.f373516d;
        if (!tVar.f373518f) {
            int iH = j.h(i16);
            if (g1Var == g1.f373456h) {
                iH *= 2;
            }
            return iH + c(g1Var, obj);
        }
        int iC = 0;
        if (tVar.f373519g) {
            Iterator it = ((List) obj).iterator();
            while (it.hasNext()) {
                iC += c(g1Var, it.next());
            }
            return j.h(i16) + iC + j.f(iC);
        }
        for (Object obj2 : (List) obj) {
            int iH2 = j.h(i16);
            if (g1Var == g1.f373456h) {
                iH2 *= 2;
            }
            iC += iH2 + c(g1Var, obj2);
        }
        return iC;
    }

    public static Object i(h hVar, g1 g1Var, boolean z16) {
        byte[] bArrH;
        switch (g1Var.ordinal()) {
            case 0:
                return Double.valueOf(Double.longBitsToDouble(hVar.j()));
            case 1:
                return Float.valueOf(Float.intBitsToFloat(hVar.i()));
            case 2:
                return Long.valueOf(hVar.l());
            case 3:
                return Long.valueOf(hVar.l());
            case 4:
                return Integer.valueOf(hVar.k());
            case 5:
                return Long.valueOf(hVar.j());
            case 6:
                return Integer.valueOf(hVar.i());
            case 7:
                return Boolean.valueOf(hVar.l() != 0);
            case 8:
                if (!z16) {
                    int iK = hVar.k();
                    int i16 = hVar.f373463b;
                    int i17 = hVar.f373465d;
                    if (iK > i16 - i17 || iK <= 0) {
                        return iK == 0 ? "" : new String(hVar.h(iK), rv.f32703b);
                    }
                    String str = new String(hVar.f373462a, i17, iK, rv.f32703b);
                    hVar.f373465d += iK;
                    return str;
                }
                int iK2 = hVar.k();
                int i18 = hVar.f373465d;
                if (iK2 <= hVar.f373463b - i18 && iK2 > 0) {
                    hVar.f373465d = i18 + iK2;
                    bArrH = hVar.f373462a;
                } else {
                    if (iK2 == 0) {
                        return "";
                    }
                    bArrH = hVar.h(iK2);
                    i18 = 0;
                }
                if (b1.b(bArrH, i18, i18 + iK2) == 0) {
                    return new String(bArrH, i18, iK2, rv.f32703b);
                }
                throw new z("Protocol message had invalid UTF-8.");
            case 9:
                throw new IllegalArgumentException("readPrimitiveField() cannot handle nested groups.");
            case 10:
                throw new IllegalArgumentException("readPrimitiveField() cannot handle embedded messages.");
            case 11:
                return hVar.e();
            case 12:
                return Integer.valueOf(hVar.k());
            case 13:
                throw new IllegalArgumentException("readPrimitiveField() cannot handle enums.");
            case 14:
                return Integer.valueOf(hVar.i());
            case 15:
                return Long.valueOf(hVar.j());
            case 16:
                int iK3 = hVar.k();
                return Integer.valueOf((-(iK3 & 1)) ^ (iK3 >>> 1));
            case 17:
                long jL = hVar.l();
                return Long.valueOf((-(jL & 1)) ^ (jL >>> 1));
            default:
                throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0026  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void k(uj5.g1 r2, java.lang.Object r3) {
        /*
            r3.getClass()
            uj5.h1 r2 = r2.f373460d
            int r2 = r2.ordinal()
            r0 = 1
            r1 = 0
            switch(r2) {
                case 0: goto L38;
                case 1: goto L35;
                case 2: goto L32;
                case 3: goto L2f;
                case 4: goto L2c;
                case 5: goto L29;
                case 6: goto L1d;
                case 7: goto L14;
                case 8: goto Lf;
                default: goto Le;
            }
        Le:
            goto L3a
        Lf:
            boolean r2 = r3 instanceof uj5.h0
            if (r2 != 0) goto L27
            goto L26
        L14:
            boolean r2 = r3 instanceof java.lang.Integer
            if (r2 != 0) goto L27
            boolean r2 = r3 instanceof uj5.w
            if (r2 == 0) goto L26
            goto L27
        L1d:
            boolean r2 = r3 instanceof uj5.g
            if (r2 != 0) goto L27
            boolean r2 = r3 instanceof byte[]
            if (r2 == 0) goto L26
            goto L27
        L26:
            r0 = r1
        L27:
            r1 = r0
            goto L3a
        L29:
            boolean r1 = r3 instanceof java.lang.String
            goto L3a
        L2c:
            boolean r1 = r3 instanceof java.lang.Boolean
            goto L3a
        L2f:
            boolean r1 = r3 instanceof java.lang.Double
            goto L3a
        L32:
            boolean r1 = r3 instanceof java.lang.Float
            goto L3a
        L35:
            boolean r1 = r3 instanceof java.lang.Long
            goto L3a
        L38:
            boolean r1 = r3 instanceof java.lang.Integer
        L3a:
            if (r1 == 0) goto L3d
            return
        L3d:
            java.lang.IllegalArgumentException r2 = new java.lang.IllegalArgumentException
            java.lang.String r3 = "Wrong object type used with protocol message reflection."
            r2.<init>(r3)
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: uj5.n.k(uj5.g1, java.lang.Object):void");
    }

    public static void l(j jVar, g1 g1Var, int i16, Object obj) throws IOException {
        if (g1Var != g1.f373456h) {
            jVar.x(i16, g1Var.f373461e);
            m(jVar, g1Var, obj);
        } else {
            jVar.x(i16, 3);
            ((h0) obj).a(jVar);
            jVar.x(i16, 4);
        }
    }

    public static void m(j jVar, g1 g1Var, Object obj) throws IOException {
        switch (g1Var.ordinal()) {
            case 0:
                double dDoubleValue = ((Double) obj).doubleValue();
                jVar.getClass();
                jVar.u(Double.doubleToRawLongBits(dDoubleValue));
                break;
            case 1:
                float fFloatValue = ((Float) obj).floatValue();
                jVar.getClass();
                jVar.t(Float.floatToRawIntBits(fFloatValue));
                break;
            case 2:
                jVar.w(((Long) obj).longValue());
                break;
            case 3:
                jVar.w(((Long) obj).longValue());
                break;
            case 4:
                jVar.n(((Integer) obj).intValue());
                break;
            case 5:
                jVar.u(((Long) obj).longValue());
                break;
            case 6:
                jVar.t(((Integer) obj).intValue());
                break;
            case 7:
                jVar.q(((Boolean) obj).booleanValue() ? 1 : 0);
                break;
            case 8:
                jVar.getClass();
                byte[] bytes = ((String) obj).getBytes(rv.f32703b);
                jVar.v(bytes.length);
                jVar.s(bytes);
                break;
            case 9:
                jVar.getClass();
                ((h0) obj).a(jVar);
                break;
            case 10:
                jVar.p((h0) obj);
                break;
            case 11:
                if (!(obj instanceof g)) {
                    byte[] bArr = (byte[]) obj;
                    jVar.getClass();
                    jVar.v(bArr.length);
                    jVar.s(bArr);
                    break;
                } else {
                    g gVar = (g) obj;
                    jVar.getClass();
                    jVar.v(gVar.size());
                    jVar.r(gVar);
                    break;
                }
            case 12:
                jVar.v(((Integer) obj).intValue());
                break;
            case 13:
                if (!(obj instanceof w)) {
                    jVar.n(((Integer) obj).intValue());
                    break;
                } else {
                    jVar.n(((w) obj).getNumber());
                    break;
                }
            case 14:
                jVar.t(((Integer) obj).intValue());
                break;
            case 15:
                jVar.u(((Long) obj).longValue());
                break;
            case 16:
                int iIntValue = ((Integer) obj).intValue();
                jVar.v((iIntValue >> 31) ^ (iIntValue << 1));
                break;
            case 17:
                long jLongValue = ((Long) obj).longValue();
                jVar.w((jLongValue >> 63) ^ (jLongValue << 1));
                break;
        }
    }

    public void a(m mVar, Object obj) {
        List arrayList;
        if (!((t) mVar).f373518f) {
            throw new IllegalArgumentException("addRepeatedField() can only be called on repeated fields.");
        }
        k(((t) mVar).f373517e, obj);
        Object objE = e(mVar);
        if (objE == null) {
            arrayList = new ArrayList();
            this.f373494a.e(mVar, arrayList);
        } else {
            arrayList = (List) objE;
        }
        arrayList.add(obj);
    }

    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public n clone() {
        w0 w0Var;
        n nVar = new n();
        int i16 = 0;
        while (true) {
            w0Var = this.f373494a;
            if (i16 >= w0Var.f373535e.size()) {
                break;
            }
            Map.Entry entry = (Map.Entry) w0Var.f373535e.get(i16);
            nVar.j((m) entry.getKey(), entry.getValue());
            i16++;
        }
        for (Map.Entry entry2 : w0Var.c()) {
            nVar.j((m) entry2.getKey(), entry2.getValue());
        }
        nVar.f373496c = this.f373496c;
        return nVar;
    }

    public Object e(m mVar) {
        return this.f373494a.get(mVar);
    }

    public final boolean f(Map.Entry entry) {
        m mVar = (m) entry.getKey();
        if (((t) mVar).f373517e.f373460d != h1.MESSAGE) {
            return true;
        }
        if (!((t) mVar).f373518f) {
            Object value = entry.getValue();
            if (value instanceof h0) {
                return ((h0) value).isInitialized();
            }
            throw new IllegalArgumentException("Wrong object type used with protocol message reflection.");
        }
        Iterator it = ((List) entry.getValue()).iterator();
        while (it.hasNext()) {
            if (!((h0) it.next()).isInitialized()) {
                return false;
            }
        }
        return true;
    }

    public void g() {
        if (this.f373495b) {
            return;
        }
        p0 p0Var = (p0) this.f373494a;
        if (!p0Var.f373537g) {
            for (int i16 = 0; i16 < p0Var.f373535e.size(); i16++) {
                Map.Entry entry = (Map.Entry) p0Var.f373535e.get(i16);
                if (((t) ((m) entry.getKey())).f373518f) {
                    entry.setValue(Collections.unmodifiableList((List) entry.getValue()));
                }
            }
            for (Map.Entry entry2 : p0Var.c()) {
                if (((t) ((m) entry2.getKey())).f373518f) {
                    entry2.setValue(Collections.unmodifiableList((List) entry2.getValue()));
                }
            }
        }
        if (!p0Var.f373537g) {
            p0Var.f373536f = p0Var.f373536f.isEmpty() ? Collections.emptyMap() : Collections.unmodifiableMap(p0Var.f373536f);
            p0Var.f373537g = true;
        }
        this.f373495b = true;
    }

    public final void h(Map.Entry entry) {
        m mVar = (m) entry.getKey();
        Object value = entry.getValue();
        t tVar = (t) mVar;
        boolean z16 = tVar.f373518f;
        w0 w0Var = this.f373494a;
        if (z16) {
            Object objE = e(mVar);
            if (objE == null) {
                objE = new ArrayList();
            }
            for (Object obj : (List) value) {
                List list = (List) objE;
                if (obj instanceof byte[]) {
                    byte[] bArr = (byte[]) obj;
                    byte[] bArr2 = new byte[bArr.length];
                    System.arraycopy(bArr, 0, bArr2, 0, bArr.length);
                    obj = bArr2;
                }
                list.add(obj);
            }
            w0Var.e(mVar, objE);
            return;
        }
        if (tVar.f373517e.f373460d != h1.MESSAGE) {
            if (value instanceof byte[]) {
                byte[] bArr3 = (byte[]) value;
                byte[] bArr4 = new byte[bArr3.length];
                System.arraycopy(bArr3, 0, bArr4, 0, bArr3.length);
                value = bArr4;
            }
            w0Var.e(mVar, value);
            return;
        }
        Object objE2 = e(mVar);
        if (objE2 != null) {
            w0Var.e(mVar, ((p) ((h0) objE2).toBuilder()).b((v) ((h0) value)).build());
            return;
        }
        if (value instanceof byte[]) {
            byte[] bArr5 = (byte[]) value;
            byte[] bArr6 = new byte[bArr5.length];
            System.arraycopy(bArr5, 0, bArr6, 0, bArr5.length);
            value = bArr6;
        }
        w0Var.e(mVar, value);
    }

    public void j(m mVar, Object obj) {
        if (!((t) mVar).f373518f) {
            k(((t) mVar).f373517e, obj);
        } else {
            if (!(obj instanceof List)) {
                throw new IllegalArgumentException("Wrong object type used with protocol message reflection.");
            }
            ArrayList arrayList = new ArrayList();
            arrayList.addAll((List) obj);
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                k(((t) mVar).f373517e, it.next());
            }
            obj = arrayList;
        }
        this.f373494a.e(mVar, obj);
    }

    public n(boolean z16) {
        int i16 = w0.f373533i;
        this.f373494a = new p0(0);
        g();
    }
}
