package nd2;

import com.tencent.mm.protocal.protobuf.FinderContact;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;
import qb2.w6;
import wq4.th1;
import wq4.wc1;
import wq4.xa1;

/* loaded from: classes3.dex */
public final class b1 {

    /* renamed from: a */
    public final int f310116a;

    /* renamed from: d */
    public long f310119d;

    /* renamed from: e */
    public String f310120e;

    /* renamed from: f */
    public boolean f310121f;

    /* renamed from: b */
    public h3 f310117b = h3.f310165d;

    /* renamed from: c */
    public String f310118c = "";

    /* renamed from: g */
    public String f310122g = "";

    /* renamed from: h */
    public String f310123h = "";

    public b1(int i16) {
        this.f310116a = i16;
    }

    public final ld2.g1 a() {
        String string;
        wc1 wc1Var = new wc1();
        ld2.h1 h1Var = ld2.h1.f297670n;
        if (x8.K0(this.f310118c)) {
            StringBuilder sb6 = new StringBuilder();
            z0 z0Var = (z0) e1.f310143c.get(this.f310117b);
            sb6.append(z0Var != null ? z0Var.f310264b : null);
            sb6.append('_');
            sb6.append(UUID.randomUUID());
            string = sb6.toString();
        } else {
            string = this.f310118c;
        }
        xa1 xa1Var = new xa1();
        xa1Var.set(13, new th1());
        th1 th1Var = (th1) xa1Var.getCustom(13);
        boolean z16 = false;
        if (th1Var != null) {
            th1Var.set(0, new FinderContact());
        }
        th1 th1Var2 = (th1) xa1Var.getCustom(13);
        FinderContact finderContact = th1Var2 != null ? (FinderContact) th1Var2.getCustom(0) : null;
        if (finderContact != null) {
            String str = this.f310120e;
            if (str == null) {
                str = "\u6d4b\u8bd5" + hi5.e.f262034d.c();
            }
            finderContact.setNickname(str);
        }
        th1 th1Var3 = (th1) xa1Var.getCustom(13);
        if (th1Var3 != null) {
            tb2.e eVar = tb2.e.f363001m;
            th1Var3.set(11, eVar != null ? ((zd2.v0) eVar.a(zd2.v0.class)).f444155h : null);
        }
        xa1Var.set(2, this.f310123h);
        HashMap map = e1.f310143c;
        z0 z0Var2 = (z0) map.get(this.f310117b);
        wc1Var.set(0, z0Var2 != null ? z0Var2.f310263a : null);
        ld2.g1 g1Var = new ld2.g1(xa1Var);
        g1Var.f297630e = h1Var;
        g1Var.f297632g = wc1Var;
        g1Var.f297633h = string;
        g1Var.f297634i = 0;
        g1Var.f297635m = this.f310116a;
        g1Var.f297636n = ph5.z.E(e1.f310142b, this.f310117b) ? "PRECIOUS_GIFT_SCHEDULE_NORMAL" : "PRECIOUS_GIFT_SCHEDULE_NONE";
        g1Var.f297639q = this.f310121f;
        z0 z0Var3 = (z0) map.get(this.f310117b);
        g1Var.f297640r = z0Var3 != null ? z0Var3.f310263a : null;
        String str2 = this.f310122g;
        kotlin.jvm.internal.o.g(str2, "<set-?>");
        g1Var.f297641s = str2;
        if (!x8.K0(string) && (g1Var.f297634i > 1 || g1Var.f297635m > 1)) {
            z16 = true;
        }
        if (this.f310121f) {
            h1Var = (kotlin.jvm.internal.o.b(g1Var.f297636n, "PRECIOUS_GIFT_SCHEDULE_NORMAL") || kotlin.jvm.internal.o.b(g1Var.f297636n, "PRECIOUS_GIFT_SCHEDULE_AS_ATTACH_GIFT")) ? z16 ? ld2.h1.f297663d : ld2.h1.f297664e : z16 ? ld2.h1.f297665f : ld2.h1.f297666g;
        } else if (kotlin.jvm.internal.o.b(g1Var.f297636n, "PRECIOUS_GIFT_SCHEDULE_NORMAL") || kotlin.jvm.internal.o.b(g1Var.f297636n, "PRECIOUS_GIFT_SCHEDULE_AS_ATTACH_GIFT")) {
            h1Var = z16 ? ld2.h1.f297667h : ld2.h1.f297668i;
        } else if (z16) {
            h1Var = ld2.h1.f297669m;
        }
        g1Var.f297630e = h1Var;
        return g1Var;
    }

    public final b1 b(String str) {
        if (str == null) {
            str = "";
        }
        this.f310123h = str;
        return this;
    }

    public final b1 c(String str) {
        if (str == null) {
            str = "";
        }
        this.f310122g = str;
        return this;
    }

    public String toString() {
        StringBuilder sb6 = new StringBuilder();
        StringBuilder sb7 = new StringBuilder("giftName = ");
        w6 w6Var = w6.f335063a;
        Map map = w6.f335066d;
        e1 e1Var = e1.f310141a;
        HashMap map2 = e1.f310143c;
        z0 z0Var = (z0) map2.get(this.f310117b);
        z52.h hVar = (z52.h) map.get(z0Var != null ? z0Var.f310263a : null);
        sb7.append(hVar != null ? hVar.field_name : null);
        sb6.append(sb7.toString());
        sb6.append(", ");
        sb6.append("comboId = " + this.f310118c);
        sb6.append(", ");
        sb6.append("count = " + this.f310116a);
        sb6.append(", executeInMainThread = false, ");
        sb6.append("nickname = " + this.f310120e + " ,");
        sb6.append("isSelfSend = " + this.f310121f + " ,");
        StringBuilder sb8 = new StringBuilder("giftLocalName = ");
        z0 z0Var2 = (z0) map2.get(this.f310117b);
        sb8.append(z0Var2 != null ? z0Var2.f310264b : null);
        sb8.append(", ");
        sb6.append(sb8.toString());
        sb6.append("executeDelayMs = " + this.f310119d);
        sb6.append(", ");
        sb6.append("targetUserName = " + this.f310122g);
        sb6.append("\n");
        String string = sb6.toString();
        kotlin.jvm.internal.o.f(string, "toString(...)");
        return string;
    }
}
