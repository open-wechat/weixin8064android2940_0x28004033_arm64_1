package com.tencent.mapsdk.internal;

import java.io.UnsupportedEncodingException;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes11.dex */
public final class h extends p {

    /* renamed from: k */
    static byte[] f31132k = null;

    /* renamed from: l */
    static Map<String, String> f31133l = null;

    /* renamed from: m */
    static final /* synthetic */ boolean f31134m = true;

    /* renamed from: a */
    public short f31135a;

    /* renamed from: b */
    public byte f31136b;

    /* renamed from: c */
    public int f31137c;

    /* renamed from: d */
    public int f31138d;

    /* renamed from: e */
    public String f31139e;

    /* renamed from: f */
    public String f31140f;

    /* renamed from: g */
    public byte[] f31141g;

    /* renamed from: h */
    public int f31142h;

    /* renamed from: i */
    public Map<String, String> f31143i;

    /* renamed from: j */
    public Map<String, String> f31144j;

    public h() {
        this.f31135a = (short) 0;
        this.f31136b = (byte) 0;
        this.f31137c = 0;
        this.f31138d = 0;
        this.f31139e = null;
        this.f31140f = null;
        this.f31142h = 0;
    }

    public final Object clone() {
        try {
            return super.clone();
        } catch (CloneNotSupportedException unused) {
            if (f31134m) {
                return null;
            }
            throw new AssertionError();
        }
    }

    @Override // com.tencent.mapsdk.internal.p
    public final void display(StringBuilder sb6, int i16) {
        k kVar = new k(sb6, i16);
        kVar.a(this.f31135a, "iVersion");
        kVar.a(this.f31136b, "cPacketType");
        kVar.a(this.f31137c, "iMessageType");
        kVar.a(this.f31138d, "iRequestId");
        kVar.a(this.f31139e, "sServantName");
        kVar.a(this.f31140f, "sFuncName");
        kVar.a(this.f31141g, "sBuffer");
        kVar.a(this.f31142h, "iTimeout");
        kVar.a((Map) this.f31143i, "context");
        kVar.a((Map) this.f31144j, "status");
    }

    public final boolean equals(Object obj) {
        h hVar = (h) obj;
        return q.a(1, (int) hVar.f31135a) && q.a(1, (int) hVar.f31136b) && q.a(1, hVar.f31137c) && q.a(1, hVar.f31138d) && q.a((Object) 1, (Object) hVar.f31139e) && q.a((Object) 1, (Object) hVar.f31140f) && q.a((Object) 1, (Object) hVar.f31141g) && q.a(1, hVar.f31142h) && q.a((Object) 1, (Object) hVar.f31143i) && q.a((Object) 1, (Object) hVar.f31144j);
    }

    @Override // com.tencent.mapsdk.internal.p
    public final void readFrom(m mVar) {
        try {
            this.f31135a = mVar.a(this.f31135a, 1, true);
            this.f31136b = mVar.a(this.f31136b, 2, true);
            this.f31137c = mVar.a(this.f31137c, 3, true);
            this.f31138d = mVar.a(this.f31138d, 4, true);
            this.f31139e = mVar.b(5, true);
            this.f31140f = mVar.b(6, true);
            if (f31132k == null) {
                f31132k = new byte[]{0};
            }
            this.f31141g = mVar.c(7, true);
            this.f31142h = mVar.a(this.f31142h, 8, true);
            if (f31133l == null) {
                HashMap map = new HashMap();
                f31133l = map;
                map.put("", "");
            }
            this.f31143i = (Map) mVar.a((m) f31133l, 9, true);
            if (f31133l == null) {
                HashMap map2 = new HashMap();
                f31133l = map2;
                map2.put("", "");
            }
            this.f31144j = (Map) mVar.a((m) f31133l, 10, true);
        } catch (Exception e16) {
            System.out.println("RequestPacket decode error " + i.a(this.f31141g));
            throw new RuntimeException(e16);
        }
    }

    @Override // com.tencent.mapsdk.internal.p
    public final void writeTo(n nVar) throws UnsupportedEncodingException {
        nVar.a(this.f31135a, 1);
        nVar.a(this.f31136b, 2);
        nVar.a(this.f31137c, 3);
        nVar.a(this.f31138d, 4);
        nVar.a(this.f31139e, 5);
        nVar.a(this.f31140f, 6);
        nVar.a(this.f31141g, 7);
        nVar.a(this.f31142h, 8);
        nVar.a((Map) this.f31143i, 9);
        nVar.a((Map) this.f31144j, 10);
    }

    private h(short s16, byte b16, int i16, int i17, String str, String str2, byte[] bArr, int i18, Map<String, String> map, Map<String, String> map2) {
        this.f31135a = s16;
        this.f31136b = b16;
        this.f31137c = i16;
        this.f31138d = i17;
        this.f31139e = str;
        this.f31140f = str2;
        this.f31141g = bArr;
        this.f31142h = i18;
        this.f31143i = map;
        this.f31144j = map2;
    }
}
