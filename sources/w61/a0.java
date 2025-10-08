package w61;

import com.tencent.mm.sdk.platformtools.m2;
import com.tenpay.tsm.TSMException;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.json.JSONException;

/* loaded from: classes14.dex */
public final class a0 {
    public a0(kotlin.jvm.internal.i iVar) {
    }

    public static final byte[] a(a0 a0Var, String str) {
        a0Var.getClass();
        if (str.length() % 2 != 0) {
            return null;
        }
        List listT0 = wk5.p0.t0(str, 2);
        ArrayList arrayList = new ArrayList(ph5.d0.q(listT0, 10));
        Iterator it = ((ArrayList) listT0).iterator();
        while (it.hasNext()) {
            String str2 = (String) it.next();
            wk5.a.a(16);
            arrayList.add(Byte.valueOf((byte) Integer.parseInt(str2, 16)));
        }
        return ph5.n0.L0(arrayList);
    }

    public static final y b(a0 a0Var, r rVar) {
        y xVar;
        a0Var.getClass();
        f51.d dVar = f51.f.f225949d;
        try {
            ge.n runtime = rVar.f389150a.getRuntime();
            if (runtime == null) {
                m2.e("MicroMsg.AppBrand.SmCryptoInvoker", "getSmStorage, runtime is null", null);
                xVar = new w(new s(dVar, null, 2, null));
            } else {
                d dVarA = s1.f389158a.a(runtime);
                xVar = dVarA != null ? new x(dVarA) : new w(new s(dVar, null, 2, null));
            }
            return xVar;
        } catch (TSMException e16) {
            m2.n("MicroMsg.AppBrand.SmCryptoInvoker", e16, "getSmStorage failure", new Object[0]);
            return new w(a0Var.h(e16));
        } catch (Exception e17) {
            m2.n("MicroMsg.AppBrand.SmCryptoInvoker", e17, "getSmStorage failure", new Object[0]);
            return new w(new s(dVar, null, 2, null));
        }
    }

    public static final y c(a0 a0Var, r rVar, String str) throws JSONException {
        k kVar;
        a0Var.getClass();
        f51.d dVar = f51.f.f225952g;
        try {
            j jVar = k.f389130g;
            int i16 = rVar.f389151b.getInt(str);
            jVar.getClass();
            k[] kVarArrValues = k.values();
            int length = kVarArrValues.length;
            int i17 = 0;
            while (true) {
                if (i17 >= length) {
                    kVar = null;
                    break;
                }
                kVar = kVarArrValues[i17];
                if (kVar.f389132d == i16) {
                    break;
                }
                i17++;
            }
            if (kVar != null) {
                return new x(kVar);
            }
            m2.e("MicroMsg.AppBrand.SmCryptoInvoker", "parseCipherMode, null", null);
            return new w(new s(dVar, null, 2, null));
        } catch (JSONException e16) {
            m2.n("MicroMsg.AppBrand.SmCryptoInvoker", e16, "parseCipherMode failure", new Object[0]);
            return new w(new s(dVar, null, 2, null));
        } catch (Exception e17) {
            m2.n("MicroMsg.AppBrand.SmCryptoInvoker", e17, "parseCipherMode failure", new Object[0]);
            return new w(new s(f51.f.f225949d, null, 2, null));
        }
    }

    public static final y d(a0 a0Var, r rVar, String str) throws JSONException {
        a0Var.getClass();
        try {
            Object obj = rVar.f389151b.get(str);
            kotlin.jvm.internal.o.e(obj, "null cannot be cast to non-null type java.nio.ByteBuffer");
            return new x(zc1.h.a((ByteBuffer) obj));
        } catch (JSONException e16) {
            m2.n("MicroMsg.AppBrand.SmCryptoInvoker", e16, "parseNativeBuffer failure", new Object[0]);
            return new w(new s(f51.f.f225952g, null, 2, null));
        } catch (Exception e17) {
            m2.n("MicroMsg.AppBrand.SmCryptoInvoker", e17, "parseNativeBuffer failure", new Object[0]);
            return new w(new s(f51.f.f225949d, null, 2, null));
        }
    }

    public static final y e(a0 a0Var, r rVar, String str) throws JSONException {
        o oVar;
        a0Var.getClass();
        f51.d dVar = f51.f.f225952g;
        try {
            n nVar = o.f389139g;
            int i16 = rVar.f389151b.getInt(str);
            nVar.getClass();
            o[] oVarArrValues = o.values();
            int length = oVarArrValues.length;
            int i17 = 0;
            while (true) {
                if (i17 >= length) {
                    oVar = null;
                    break;
                }
                oVar = oVarArrValues[i17];
                if (oVar.f389141d == i16) {
                    break;
                }
                i17++;
            }
            if (oVar != null) {
                return new x(oVar);
            }
            m2.e("MicroMsg.AppBrand.SmCryptoInvoker", "parseSignMode, null", null);
            return new w(new s(dVar, null, 2, null));
        } catch (JSONException e16) {
            m2.n("MicroMsg.AppBrand.SmCryptoInvoker", e16, "parseSignMode failure", new Object[0]);
            return new w(new s(dVar, null, 2, null));
        } catch (Exception e17) {
            m2.n("MicroMsg.AppBrand.SmCryptoInvoker", e17, "parseSignMode failure", new Object[0]);
            return new w(new s(f51.f.f225949d, null, 2, null));
        }
    }

    public static final y f(a0 a0Var, r rVar, String str) throws JSONException {
        m mVar;
        a0Var.getClass();
        f51.d dVar = f51.f.f225952g;
        try {
            l lVar = m.f389135f;
            int i16 = rVar.f389151b.getInt(str);
            lVar.getClass();
            m[] mVarArrValues = m.values();
            int length = mVarArrValues.length;
            int i17 = 0;
            while (true) {
                if (i17 >= length) {
                    mVar = null;
                    break;
                }
                mVar = mVarArrValues[i17];
                if (mVar.f389137d == i16) {
                    break;
                }
                i17++;
            }
            if (mVar != null) {
                return new x(mVar);
            }
            m2.e("MicroMsg.AppBrand.SmCryptoInvoker", "parseSm2KeyFormat, null", null);
            return new w(new s(dVar, null, 2, null));
        } catch (JSONException e16) {
            m2.n("MicroMsg.AppBrand.SmCryptoInvoker", e16, "parseSm2KeyFormat failure", new Object[0]);
            return new w(new s(dVar, null, 2, null));
        } catch (Exception e17) {
            m2.n("MicroMsg.AppBrand.SmCryptoInvoker", e17, "parseSm2KeyFormat failure", new Object[0]);
            return new w(new s(f51.f.f225949d, null, 2, null));
        }
    }

    public static final y g(a0 a0Var, r rVar, String str) {
        a0Var.getClass();
        try {
            return new x(rVar.f389151b.getString(str));
        } catch (JSONException e16) {
            m2.n("MicroMsg.AppBrand.SmCryptoInvoker", e16, "parseString failure", new Object[0]);
            return new w(new s(f51.f.f225952g, null, 2, null));
        } catch (Exception e17) {
            m2.n("MicroMsg.AppBrand.SmCryptoInvoker", e17, "parseString failure", new Object[0]);
            return new w(new s(f51.f.f225949d, null, 2, null));
        }
    }

    public final s h(TSMException tSMException) {
        return new s(new f51.d(8, "fail:" + tSMException.errCode), null, 2, null);
    }
}
