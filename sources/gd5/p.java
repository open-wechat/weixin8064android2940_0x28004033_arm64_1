package gd5;

/* loaded from: classes10.dex */
public class p {

    /* renamed from: b, reason: collision with root package name */
    public static p f237620b;

    /* renamed from: a, reason: collision with root package name */
    public final c f237621a;

    public p() {
        this.f237621a = null;
        try {
            this.f237621a = (c) Class.forName("com.tencent.soter.core.model.SoterExParameterProvider").getDeclaredMethod("getInstance", new Class[0]).invoke(null, new Object[0]);
            h.c("SoterExParameters", "soter: get system SoterExParameterProvider class success", new Object[0]);
        } catch (Exception unused) {
            h.c("SoterExParameters", "soter: get system SoterExParameterProvider class fail", new Object[0]);
            if (dd5.a.g() != 1) {
                h.b("SoterExParameters", "soter: SoterExParameters updateExtraParam fail, SoterCoreType is not TREBLE", new Object[0]);
                return;
            }
            this.f237621a = new q();
            hd5.b bVar = dd5.a.f210295c;
            if (bVar != null) {
                bVar.t();
            } else {
                h.b("SoterExParameters", "soter: SoterExParameters updateExtraParam fail, SoterCore.getImpl is null", new Object[0]);
            }
        }
    }

    public static p a() {
        p pVar;
        p pVar2 = f237620b;
        if (pVar2 != null) {
            return pVar2;
        }
        synchronized (p.class) {
            if (f237620b == null) {
                f237620b = new p();
            }
            pVar = f237620b;
        }
        return pVar;
    }

    public Object b(String str, Object obj) {
        c cVar = this.f237621a;
        if (cVar == null) {
            return null;
        }
        ((q) cVar).getClass();
        synchronized (q.class) {
            if ("fingerprint_type".equals(str)) {
                int i16 = q.f237622a;
                if (i16 != 0) {
                    obj = Integer.valueOf(i16);
                }
            } else {
                if (!"fingerprint_hardware_position".equals(str)) {
                    return null;
                }
                int[] iArr = q.f237623b;
                if (iArr != null) {
                    obj = iArr;
                }
            }
            return obj;
        }
    }
}
