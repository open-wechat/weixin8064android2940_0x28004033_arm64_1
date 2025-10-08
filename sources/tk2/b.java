package tk2;

import android.content.Intent;
import bv4.n0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import di5.l;
import java.util.LinkedList;
import java.util.Map;
import kotlin.jvm.internal.o;
import kotlin.jvm.internal.q;
import nd2.a1;
import nd2.b1;
import nd2.e1;
import nd2.h3;
import nd2.t0;
import nd2.y0;
import nd2.z0;
import nt0.w1;
import oh5.f0;
import pp2.f7;

/* loaded from: classes3.dex */
public final class b extends q implements l {

    /* renamed from: d */
    public static final b f365177d = new b();

    public b() {
        super(1);
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        Intent intent = (Intent) obj;
        o.g(intent, "intent");
        ((t0) ((f7) n0.c(f7.class))).getClass();
        String stringExtra = intent.getStringExtra("gift_id");
        int iD1 = x8.D1(intent.getStringExtra("count"), 0);
        if (iD1 < 1) {
            iD1 = 1;
        }
        long jE1 = x8.E1(intent.getStringExtra("delay"));
        boolean z16 = x8.D1(intent.getStringExtra("isSelf"), 0) == 1;
        String stringExtra2 = intent.getStringExtra("comboId");
        b1 b1VarB = null;
        m2.j("FinderLiveGiftCmd", "gift_id " + stringExtra + " count " + iD1 + " delay: " + jE1 + " isSelf:" + z16 + " comboId:" + stringExtra2, null);
        Object key = h3.f310165d;
        for (Map.Entry entry : e1.f310143c.entrySet()) {
            if (o.b(((z0) entry.getValue()).f310263a, stringExtra)) {
                key = entry.getKey();
            }
        }
        LinkedList linkedList = new LinkedList();
        e1 e1Var = e1.f310141a;
        a1 a1Var = (a1) e1.f310144d.get(key);
        if (a1Var != null) {
            b1VarB = ((y0) a1Var).b(iD1);
            b1VarB.f310119d = jE1;
        }
        if (z16 && b1VarB != null) {
            b1VarB.f310121f = true;
            b1VarB.f310120e = w1.m();
        }
        if (!x8.K0(stringExtra2) && b1VarB != null) {
            o.d(stringExtra2);
            b1VarB.f310118c = stringExtra2;
        }
        linkedList.offerLast(b1VarB);
        e1Var.a(linkedList, false);
        return f0.f319900a;
    }
}
