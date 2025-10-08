package ha1;

import java.util.Iterator;
import kotlin.jvm.internal.o;
import org.json.JSONObject;
import ph5.k1;
import ph5.l1;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes8.dex */
public final class c {

    /* renamed from: g, reason: collision with root package name */
    public static final b f260219g;

    /* renamed from: h, reason: collision with root package name */
    public static final c f260220h;

    /* renamed from: i, reason: collision with root package name */
    public static final c f260221i;

    /* renamed from: m, reason: collision with root package name */
    public static final /* synthetic */ c[] f260222m;

    /* renamed from: n, reason: collision with root package name */
    public static final /* synthetic */ wh5.a f260223n;

    /* renamed from: d, reason: collision with root package name */
    public final String f260224d;

    /* renamed from: e, reason: collision with root package name */
    public final String f260225e;

    /* renamed from: f, reason: collision with root package name */
    public final int f260226f;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:14:0x007e  */
    static {
        /*
            ha1.c r6 = new ha1.c
            java.lang.String r1 = "Default"
            r2 = 0
            java.lang.String r3 = ""
            java.lang.String r4 = "/cgi-bin/mmbiz-bin/js-operatewxdata"
            r5 = 1133(0x46d, float:1.588E-42)
            r0 = r6
            r0.<init>(r1, r2, r3, r4, r5)
            ha1.c.f260220h = r6
            ha1.c r0 = new ha1.c
            java.lang.String r8 = "Important"
            r9 = 1
            java.lang.String r10 = "isImportant"
            java.lang.String r11 = "/cgi-bin/mmbiz-bin/js-operatewxdata-vip"
            r12 = 1912(0x778, float:2.679E-42)
            r7 = r0
            r7.<init>(r8, r9, r10, r11, r12)
            ha1.c r1 = new ha1.c
            java.lang.String r14 = "KeepAlive"
            r15 = 2
            java.lang.String r16 = "keepAlive"
            java.lang.String r17 = "/cgi-bin/mmbiz-bin/js-operatewxdata-keepalive"
            r18 = 4602(0x11fa, float:6.449E-42)
            r13 = r1
            r13.<init>(r14, r15, r16, r17, r18)
            ha1.c.f260221i = r1
            ha1.c r2 = new ha1.c
            java.lang.String r8 = "Quic"
            r9 = 3
            java.lang.String r10 = "useQuic"
            java.lang.String r11 = "/cgi-bin/mmbiz-bin/js-operatewxdata-quic"
            r12 = 26843(0x68db, float:3.7615E-41)
            r7 = r2
            r7.<init>(r8, r9, r10, r11, r12)
            ha1.c[] r0 = new ha1.c[]{r6, r0, r1, r2}
            ha1.c.f260222m = r0
            wh5.a r0 = wh5.b.a(r0)
            ha1.c.f260223n = r0
            ha1.b r1 = new ha1.b
            r2 = 0
            r1.<init>(r2)
            ha1.c.f260219g = r1
            ph5.h r0 = (ph5.h) r0
            ph5.e r1 = new ph5.e
            r1.<init>(r0)
        L5c:
            boolean r0 = r1.hasNext()
            if (r0 == 0) goto L99
            java.lang.Object r0 = r1.next()
            ha1.c r0 = (ha1.c) r0
            ha1.c r3 = ha1.c.f260220h
            r4 = 0
            r5 = 1
            if (r0 == r3) goto L7e
            java.lang.String r3 = r0.f260224d
            int r3 = r3.length()
            if (r3 <= 0) goto L78
            r3 = r5
            goto L79
        L78:
            r3 = r4
        L79:
            if (r3 == 0) goto L7c
            goto L7e
        L7c:
            r3 = r4
            goto L7f
        L7e:
            r3 = r5
        L7f:
            nh5.a.g(r2, r3)
            java.lang.String r3 = r0.f260225e
            int r3 = r3.length()
            if (r3 <= 0) goto L8c
            r3 = r5
            goto L8d
        L8c:
            r3 = r4
        L8d:
            nh5.a.g(r2, r3)
            int r0 = r0.f260226f
            if (r0 <= 0) goto L95
            r4 = r5
        L95:
            nh5.a.g(r2, r4)
            goto L5c
        L99:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: ha1.c.<clinit>():void");
    }

    public c(String str, int i16, String str2, String str3, int i17) {
        this.f260224d = str2;
        this.f260225e = str3;
        this.f260226f = i17;
    }

    public static final c a(JSONObject jSONObject) {
        c cVar;
        f260219g.getClass();
        c cVar2 = f260220h;
        if (jSONObject == null) {
            return cVar2;
        }
        wh5.a aVar = f260223n;
        o.g(aVar, "<this>");
        Iterator it = new l1(aVar).iterator();
        do {
            k1 k1Var = (k1) it;
            if (!k1Var.hasNext()) {
                return cVar2;
            }
            cVar = (c) k1Var.next();
            if (cVar == cVar2) {
                break;
            }
        } while (!jSONObject.optBoolean(cVar.f260224d, false));
        return cVar;
    }

    public static c valueOf(String str) {
        return (c) Enum.valueOf(c.class, str);
    }

    public static c[] values() {
        return (c[]) f260222m.clone();
    }
}
