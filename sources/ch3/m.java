package ch3;

import android.content.Context;
import bv4.n0;
import ch3.j;
import ch3.m;
import com.tencent.mm.app.b0;
import com.tencent.mm.autogen.events.FMessageConversationStateOpEvent;
import com.tencent.mm.autogen.events.RadarSayHiMsgEvent;
import com.tencent.mm.plugin.messenger.foundation.u1;
import com.tencent.mm.plugin.radar.model.RadarAddContact$onFMsgInfoNotify$1;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.q3;
import com.tencent.mm.storage.d3;
import com.tencent.mm.storage.h8;
import com.tencent.mm.storage.o3;
import dl.j9;
import ht4.x0;
import ht4.y0;
import java.util.HashMap;
import java.util.LinkedList;
import kotlin.jvm.internal.o;
import r53.i3;
import rg0.j1;
import xp4.d4;

/* loaded from: classes7.dex */
public final class m implements x0 {

    /* renamed from: d */
    public final c f23848d;

    /* renamed from: e */
    public final Context f23849e;

    /* renamed from: f */
    public final LinkedList f23850f;

    /* renamed from: g */
    public final HashMap f23851g;

    /* renamed from: h */
    public final RadarAddContact$onFMsgInfoNotify$1 f23852h;

    /* renamed from: i */
    public final g f23853i;

    /* renamed from: m */
    public final q3 f23854m;

    public m(c delegate, Context context) {
        kotlin.jvm.internal.o.g(delegate, "delegate");
        kotlin.jvm.internal.o.g(context, "context");
        this.f23848d = delegate;
        this.f23849e = context;
        this.f23850f = new LinkedList();
        this.f23851g = new HashMap();
        this.f23852h = new IListener<RadarSayHiMsgEvent>(b0.f50648d) { // from class: com.tencent.mm.plugin.radar.model.RadarAddContact$onFMsgInfoNotify$1
            public RadarAddContact$onFMsgInfoNotify$1(b0 b0Var) {
                super(b0Var);
                this.__eventId = -2067027249;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                RadarSayHiMsgEvent event = (RadarSayHiMsgEvent) iEvent;
                o.g(event, "event");
                String str = event.f51989g.f213431a;
                h8 h8VarF = h8.f(str);
                m mVar = this.f145755d;
                d3 d3VarA = m.a(mVar, h8VarF);
                mVar.f(d3VarA);
                o.d(str);
                HashMap map = mVar.f23851g;
                map.put(d3VarA.h1(), str);
                map.put(d3VarA.Q0(), str);
                o3 o3VarFa = ((u1) ((i3) j1.s(i3.class))).fa();
                if (!o3VarFa.j0(d3VarA.Q0())) {
                    o3VarFa.l0(d3VarA);
                }
                mVar.f23854m.post(new j(mVar, d3VarA));
                return false;
            }
        };
        this.f23853i = new g(this);
        this.f23854m = new q3();
    }

    public static final d3 a(m mVar, h8 h8Var) {
        mVar.getClass();
        d3 d3Var = new d3();
        if (h8Var != null) {
            d3Var.c2(h8Var.f183435a);
            d3Var.P1(h8Var.f183458x);
            d3Var.u1(h8Var.f183436b);
            d3Var.U1(h8Var.f183437c);
            d3Var.W1(h8Var.f183439e);
            d3Var.X1(h8Var.f183438d);
            d3Var.g3(h8Var.f183449o);
            d3Var.h3(h8Var.f183450p);
            d3Var.c3(h8Var.d());
            d3Var.O2(h8Var.a());
        } else {
            m2.e("MicroMsg.RadarAddContact", "verify is null! must be parsed error before!", null);
        }
        return d3Var;
    }

    public static final void b(m mVar, String str, int i16) {
        mVar.getClass();
        FMessageConversationStateOpEvent fMessageConversationStateOpEvent = new FMessageConversationStateOpEvent();
        j9 j9Var = fMessageConversationStateOpEvent.f51573g;
        j9Var.getClass();
        j9Var.f213264b = str;
        j9Var.f213263a = i16;
        fMessageConversationStateOpEvent.e();
    }

    public final long c(String username) {
        kotlin.jvm.internal.o.g(username, "username");
        long jCurrentTimeMillis = System.currentTimeMillis();
        b bVar = new b(this, new f(this, username, jCurrentTimeMillis));
        LinkedList linkedList = new LinkedList();
        linkedList.add(48);
        nh5.a.g(null, username.length() > 0);
        j1.d().a(30, bVar);
        bVar.f23819f = linkedList;
        bVar.f23820g = username;
        LinkedList linkedList2 = bVar.f23818e;
        linkedList2.add(username);
        ((fr.a) ((gr.k) n0.c(gr.k.class))).getClass();
        new d4(this.f23849e, null).g(linkedList2, linkedList);
        return jCurrentTimeMillis;
    }

    public final e d(String username) {
        kotlin.jvm.internal.o.g(username, "username");
        d3 d3VarN = ((u1) ((i3) j1.s(i3.class))).fa().n(username, true);
        LinkedList linkedList = this.f23850f;
        return (d3VarN == null || ((int) d3VarN.f61774x2) == 0) ? linkedList.contains(username) ? e.f23823e : e.f23822d : d3VarN.u2() ? e.f23824f : this.f23851g.containsKey(username) ? e.f23825g : linkedList.contains(username) ? e.f23823e : e.f23822d;
    }

    public final void e(d3 d3Var) {
        f(d3Var);
        HashMap map = this.f23851g;
        map.remove(d3Var.h1());
        map.remove(d3Var.Q0());
        this.f23854m.post(new i(this, d3Var));
    }

    public final void f(d3 d3Var) {
        LinkedList linkedList = this.f23850f;
        if (linkedList.contains(d3Var.h1())) {
            linkedList.remove(d3Var.h1());
        }
        if (linkedList.contains(d3Var.Q0())) {
            linkedList.remove(d3Var.Q0());
        }
    }

    @Override // ht4.x0
    public void g(int i16, y0 stg, Object obj) {
        kotlin.jvm.internal.o.g(stg, "stg");
        if (obj == null || !(obj instanceof String)) {
            m2.e("MicroMsg.RadarAddContact", "onNotifyChange obj not String event:%d stg:%s obj:%s", Integer.valueOf(i16), stg, obj);
            return;
        }
        d3 d3VarN = ((u1) ((i3) j1.s(i3.class))).fa().n((String) obj, true);
        if (d3VarN == null || !d3VarN.u2()) {
            return;
        }
        e(d3VarN);
    }
}
