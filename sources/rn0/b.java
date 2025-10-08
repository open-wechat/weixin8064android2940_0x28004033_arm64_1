package rn0;

import com.tencent.mm.sdk.platformtools.x8;
import java.util.Map;

/* loaded from: classes7.dex */
public class b extends h {
    public String A;
    public String B;
    public String C;

    /* renamed from: b */
    public String f347190b;

    /* renamed from: c */
    public String f347191c;

    /* renamed from: d */
    public String f347192d;

    /* renamed from: e */
    public String f347193e;

    /* renamed from: f */
    public String f347194f;

    /* renamed from: g */
    public String f347195g;

    /* renamed from: h */
    public String f347196h;

    /* renamed from: i */
    public String f347197i;

    /* renamed from: j */
    public String f347198j;

    /* renamed from: k */
    public String f347199k;

    /* renamed from: l */
    public String f347200l;

    /* renamed from: m */
    public String f347201m;

    /* renamed from: n */
    public String f347202n;

    /* renamed from: o */
    public String f347203o;

    /* renamed from: p */
    public String f347204p;

    /* renamed from: q */
    public String f347205q;

    /* renamed from: r */
    public String f347206r;

    /* renamed from: s */
    public String f347207s;

    /* renamed from: t */
    public String f347208t;

    /* renamed from: u */
    public String f347209u;

    /* renamed from: v */
    public String f347210v;

    /* renamed from: w */
    public String f347211w;

    /* renamed from: x */
    public String f347212x;

    /* renamed from: y */
    public String f347213y;

    /* renamed from: z */
    public String f347214z;

    @Override // rn0.h
    public h a() {
        return new b();
    }

    @Override // rn0.h
    public void c(StringBuilder sb6, q qVar, String str, dm.g gVar, int i16, int i17) {
    }

    @Override // rn0.h
    public void d(Map map, q qVar) {
        int i16 = qVar.f347435i;
        if (i16 == 2002 || i16 == 2003) {
            f(map, "templateid");
            f(map, "senderurl");
            this.f347190b = f(map, "sendernativeurl");
            f(map, "receiverurl");
            this.f347191c = f(map, "receivernativeurl");
            this.f347192d = f(map, "iconurl");
            this.f347193e = f(map, "darkiconurl");
            f(map, "miniiconurl");
            f(map, "backgroundurl");
            f(map, "backgroundname");
            f(map, "backgroundcolor");
            this.f347194f = f(map, "receivertitle");
            this.f347195g = f(map, "sendertitle");
            this.f347199k = f(map, "senderdes");
            this.f347200l = f(map, "receiverdes");
            f(map, "sceneid");
            this.f347202n = f(map, "paymsgid");
            this.f347196h = f(map, "titlecolor");
            this.f347209u = f(map, "titlecolordark");
            this.f347210v = f(map, "realtitlecolordark");
            this.f347201m = f(map, "descolor");
            this.f347211w = f(map, "descolordark");
            this.f347212x = f(map, "realdescolordark");
            this.f347197i = f(map, "senderscenetext");
            this.f347198j = f(map, "receiverscenetext");
            this.f347214z = f(map, "scenetextcolor");
            this.f347213y = f(map, "scenetextcolordark");
            this.f347203o = f(map, "senderbackgroundname");
            this.f347204p = f(map, "senderbackgroundurl");
            this.f347205q = f(map, "senderbackgroundurldark");
            this.f347206r = f(map, "receiverbackgroundname");
            this.f347207s = f(map, "receiverbackgroundurl");
            this.f347208t = f(map, "receiverbackgroundurldark");
            this.A = f(map, "seperatorcolor");
            this.B = f(map, "seperatorcolordark");
            this.C = f(map, "thirdc2crouteinfo");
        }
    }

    public final String f(Map map, String str) {
        String str2 = (String) map.get(".msg.appmsg.wcpaythirdinfo." + str);
        boolean z16 = x8.f182599a;
        return str2 == null ? "" : str2;
    }
}
