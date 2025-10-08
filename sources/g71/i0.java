package g71;

import android.text.TextUtils;
import java.io.IOException;
import java.net.HttpURLConnection;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* loaded from: classes8.dex */
public final class i0 implements g {

    /* renamed from: a, reason: collision with root package name */
    public final g f236489a;

    /* renamed from: b, reason: collision with root package name */
    public final f f236490b;

    /* renamed from: c, reason: collision with root package name */
    public boolean f236491c;

    /* renamed from: d, reason: collision with root package name */
    public boolean f236492d;

    /* renamed from: e, reason: collision with root package name */
    public String f236493e = "";

    public i0(g gVar, f fVar) {
        gVar.getClass();
        this.f236489a = gVar;
        fVar.getClass();
        this.f236490b = fVar;
    }

    @Override // g71.g
    public int a(byte[] bArr, int i16, int i17) throws IOException {
        int iA = this.f236489a.a(bArr, i16, i17);
        if (iA <= 0 || this.f236491c) {
            return iA;
        }
        try {
            if (this.f236492d) {
                ((f71.d) this.f236490b).e(bArr, i16, iA);
            }
        } catch (f71.c e16) {
            this.f236491c = true;
            j71.g.p(5, e(), "error write dataSink " + e16.toString(), e16);
        }
        return iA;
    }

    @Override // g71.g
    public long available() {
        return this.f236489a.available();
    }

    @Override // g71.g
    public long b(i iVar) throws f71.c {
        h71.b bVar;
        long j16;
        long j17;
        long j18;
        boolean z16;
        List<String> list;
        i iVar2 = iVar;
        g gVar = this.f236489a;
        long jB = gVar.b(iVar2);
        h71.b bVarA = h71.b.f259553c;
        boolean z17 = false;
        if (gVar instanceof y) {
            long jD = gVar.d();
            n nVar = (n) ((y) gVar);
            HttpURLConnection httpURLConnection = nVar.f236518k;
            Map<String, List<String>> headerFields = httpURLConnection == null ? null : httpURLConnection.getHeaderFields();
            j71.d dVar = nVar.f236516i;
            if (dVar != null) {
                j71.c cVar = (j71.c) dVar;
                Map<String, List<String>> mapUnmodifiableMap = headerFields;
                if (mapUnmodifiableMap != null && (list = mapUnmodifiableMap.get("Content-Type")) != null && list.size() > 0) {
                    String str = list.get(0);
                    if (str.equals("application/octet-stream")) {
                        String str2 = cVar.f278071b;
                        if (!TextUtils.isEmpty(str2)) {
                            HashMap map = new HashMap();
                            for (Map.Entry<String, List<String>> entry : mapUnmodifiableMap.entrySet()) {
                                if (entry.getKey() == null || !entry.getKey().equals("Content-Type")) {
                                    map.put(entry.getKey(), entry.getValue());
                                } else {
                                    ArrayList arrayList = new ArrayList();
                                    arrayList.add(str2);
                                    map.put("Content-Type", arrayList);
                                    j71.g.p(5, cVar.f278070a, "fix Content-Type from " + str + " to " + str2, null);
                                }
                            }
                            mapUnmodifiableMap = Collections.unmodifiableMap(map);
                        }
                    }
                }
                headerFields = mapUnmodifiableMap;
            }
            List<String> list2 = headerFields.get("Content-Type");
            if (list2 == null || list2.isEmpty()) {
                z17 = false;
            } else {
                z17 = false;
                bVarA = h71.b.a(list2.get(0));
            }
            bVar = bVarA;
            j16 = jD;
        } else {
            bVar = bVarA;
            j16 = -1;
        }
        if (iVar2.f236484d != -1 || jB == -1) {
            j17 = j16;
            j18 = jB;
            z16 = z17;
        } else {
            j17 = j16;
            j18 = jB;
            z16 = z17;
            iVar2 = new i(iVar2.f236481a, iVar2.f236482b, iVar2.f236483c, jB, iVar2.f236485e, iVar2.f236486f, iVar2.f236487g, iVar2.f236488h);
        }
        this.f236491c = z16;
        long j19 = j17;
        if (j19 != -1) {
            try {
                f71.d dVar2 = (f71.d) this.f236490b;
                dVar2.getClass();
                if (iVar2.f236484d != -1) {
                    z16 = true;
                }
                j71.a.a(z16);
                dVar2.f226172i = j19;
                dVar2.f226173j = bVar;
                try {
                    dVar2.f226167d = iVar2;
                    dVar2.f226171h = 0L;
                    dVar2.d();
                    this.f236492d = true;
                } catch (IOException e16) {
                    throw new f71.c(e16);
                }
            } catch (f71.c e17) {
                this.f236491c = true;
                j71.g.p(5, e(), "error open dataSink " + e17.toString(), e17);
            }
        } else {
            this.f236491c = true;
        }
        return j18;
    }

    @Override // g71.g
    public h71.b c() {
        return this.f236489a.c();
    }

    @Override // g71.g
    public void close() {
        f fVar = this.f236490b;
        try {
            this.f236489a.close();
            try {
                if (this.f236492d) {
                    ((f71.d) fVar).a();
                }
            } catch (f71.c e16) {
                j71.g.p(5, e(), "error close dataSink " + e16.toString(), e16);
            }
        } catch (Throwable th6) {
            try {
                if (this.f236492d) {
                    ((f71.d) fVar).a();
                }
            } catch (f71.c e17) {
                j71.g.p(5, e(), "error close dataSink " + e17.toString(), e17);
            }
            throw th6;
        }
    }

    @Override // g71.g
    public long d() {
        return this.f236489a.d();
    }

    public String e() {
        return this.f236493e + "TeeDataSource";
    }
}
