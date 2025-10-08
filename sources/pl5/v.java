package pl5;

import com.tencent.mm.plugin.appbrand.jsapi.u5;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import javax.net.ssl.SSLSocket;

/* loaded from: classes14.dex */
public final class v {

    /* renamed from: e, reason: collision with root package name */
    public static final v f328633e;

    /* renamed from: f, reason: collision with root package name */
    public static final v f328634f;

    /* renamed from: a, reason: collision with root package name */
    public final boolean f328635a;

    /* renamed from: b, reason: collision with root package name */
    public final boolean f328636b;

    /* renamed from: c, reason: collision with root package name */
    public final String[] f328637c;

    /* renamed from: d, reason: collision with root package name */
    public final String[] f328638d;

    static {
        r rVar = r.f328597q;
        r rVar2 = r.f328598r;
        r rVar3 = r.f328599s;
        r rVar4 = r.f328600t;
        r rVar5 = r.f328601u;
        r rVar6 = r.f328591k;
        r rVar7 = r.f328593m;
        r rVar8 = r.f328592l;
        r rVar9 = r.f328594n;
        r rVar10 = r.f328596p;
        r rVar11 = r.f328595o;
        r[] rVarArr = {rVar, rVar2, rVar3, rVar4, rVar5, rVar6, rVar7, rVar8, rVar9, rVar10, rVar11};
        r[] rVarArr2 = {rVar, rVar2, rVar3, rVar4, rVar5, rVar6, rVar7, rVar8, rVar9, rVar10, rVar11, r.f328589i, r.f328590j, r.f328587g, r.f328588h, r.f328585e, r.f328586f, r.f328584d};
        u uVar = new u(true);
        uVar.b(rVarArr);
        e1 e1Var = e1.TLS_1_3;
        e1 e1Var2 = e1.TLS_1_2;
        uVar.d(e1Var, e1Var2);
        uVar.f328625d = true;
        new v(uVar);
        u uVar2 = new u(true);
        uVar2.b(rVarArr2);
        e1 e1Var3 = e1.TLS_1_1;
        e1 e1Var4 = e1.TLS_1_0;
        uVar2.d(e1Var, e1Var2, e1Var3, e1Var4);
        uVar2.f328625d = true;
        f328633e = new v(uVar2);
        u uVar3 = new u(true);
        uVar3.b(rVarArr2);
        uVar3.d(e1Var4);
        uVar3.f328625d = true;
        new v(uVar3);
        f328634f = new v(new u(false));
    }

    public v(u uVar) {
        this.f328635a = uVar.f328622a;
        this.f328637c = uVar.f328623b;
        this.f328638d = uVar.f328624c;
        this.f328636b = uVar.f328625d;
    }

    public boolean a(SSLSocket sSLSocket) {
        if (!this.f328635a) {
            return false;
        }
        String[] strArr = this.f328638d;
        if (strArr != null && !ql5.e.p(ql5.e.f338041f, strArr, sSLSocket.getEnabledProtocols())) {
            return false;
        }
        String[] strArr2 = this.f328637c;
        return strArr2 == null || ql5.e.p(r.f328582b, strArr2, sSLSocket.getEnabledCipherSuites());
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof v)) {
            return false;
        }
        if (obj == this) {
            return true;
        }
        v vVar = (v) obj;
        boolean z16 = vVar.f328635a;
        boolean z17 = this.f328635a;
        if (z17 != z16) {
            return false;
        }
        return !z17 || (Arrays.equals(this.f328637c, vVar.f328637c) && Arrays.equals(this.f328638d, vVar.f328638d) && this.f328636b == vVar.f328636b);
    }

    public int hashCode() {
        if (this.f328635a) {
            return ((((u5.CTRL_INDEX + Arrays.hashCode(this.f328637c)) * 31) + Arrays.hashCode(this.f328638d)) * 31) + (!this.f328636b ? 1 : 0);
        }
        return 17;
    }

    public String toString() {
        String string;
        List listUnmodifiableList;
        if (!this.f328635a) {
            return "ConnectionSpec()";
        }
        List listUnmodifiableList2 = null;
        String string2 = "[all enabled]";
        String[] strArr = this.f328637c;
        if (strArr != null) {
            if (strArr != null) {
                ArrayList arrayList = new ArrayList(strArr.length);
                for (String str : strArr) {
                    arrayList.add(r.a(str));
                }
                listUnmodifiableList = Collections.unmodifiableList(arrayList);
            } else {
                listUnmodifiableList = null;
            }
            string = listUnmodifiableList.toString();
        } else {
            string = "[all enabled]";
        }
        String[] strArr2 = this.f328638d;
        if (strArr2 != null) {
            if (strArr2 != null) {
                ArrayList arrayList2 = new ArrayList(strArr2.length);
                for (String str2 : strArr2) {
                    arrayList2.add(e1.a(str2));
                }
                listUnmodifiableList2 = Collections.unmodifiableList(arrayList2);
            }
            string2 = listUnmodifiableList2.toString();
        }
        return "ConnectionSpec(cipherSuites=" + string + ", tlsVersions=" + string2 + ", supportsTlsExtensions=" + this.f328636b + ")";
    }
}
