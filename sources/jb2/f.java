package jb2;

import android.content.Context;
import bv4.n0;
import com.tencent.mm.modelbase.l;
import com.tencent.mm.plugin.finder.live.plugin.i;
import com.tencent.mm.protobuf.g;
import com.tencent.mm.protocal.protobuf.FinderContact;
import com.tencent.mm.sdk.platformtools.m2;
import g32.i4;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.o;
import kotlinx.coroutines.internal.b0;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.p1;
import md2.j4;
import pp2.b5;
import wq4.mh1;
import wq4.nh1;
import wq4.tb1;
import wq4.th1;
import wq4.xa1;
import zd2.v0;
import zd2.x0;

/* loaded from: classes.dex */
public final class f implements a {

    /* renamed from: a */
    public final i f279037a;

    public f(i plugin) {
        o.g(plugin, "plugin");
        this.f279037a = plugin;
    }

    public Object a(e eVar, Continuation continuation) {
        m2.j("MicIntercomService", "requestCloseMicIntercom " + eVar, null);
        mh1 mh1Var = new mh1();
        mh1Var.set(1, i4.f235504a.a(8733));
        i iVar = this.f279037a;
        Context context = iVar.f106919f.getContext();
        o.f(context, "getContext(...)");
        mh1Var.set(8, np2.c.e(context));
        mh1Var.set(5, Long.valueOf(((x0) iVar.P0(x0.class)).f444313m));
        tb2.e eVar2 = tb2.e.f363001m;
        mh1Var.set(2, g.b(eVar2 != null ? ((x0) eVar2.a(x0.class)).f444314n : null));
        mh1Var.set(4, Long.valueOf(((x0) iVar.P0(x0.class)).f444317q.getLong(0)));
        mh1Var.set(7, Integer.valueOf(((v0) iVar.P0(v0.class)).Q ? 3 : ((v0) iVar.P0(v0.class)).D4() ? 1 : 2));
        tb2.e eVar3 = tb2.e.f363001m;
        mh1Var.set(6, eVar3 != null ? ((x0) eVar3.a(x0.class)).f444321u : null);
        xa1 xa1Var = new xa1();
        th1 th1Var = new th1();
        FinderContact finderContact = new FinderContact();
        finderContact.setUsername(eVar.f279035c);
        th1Var.set(0, finderContact);
        xa1Var.set(0, th1Var);
        xa1Var.set(7, eVar.f279036d);
        tb1 tb1Var = new tb1();
        tb1Var.set(0, eVar.f279034b);
        tb1Var.set(1, Integer.valueOf(eVar.f279033a));
        xa1Var.set(4, g.b(tb1Var.toByteArray()));
        xa1Var.set(1, 20060);
        xa1Var.set(2, j4.f304079a.m());
        mh1Var.set(3, xa1Var);
        l lVar = new l();
        lVar.f66577d = 8733;
        lVar.f66576c = "/cgi-bin/micromsg-bin/finderliveclosemicintercom";
        lVar.f66574a = mh1Var;
        lVar.f66575b = new nh1();
        com.tencent.mm.modelbase.o oVarA = lVar.a();
        com.tencent.mm.modelbase.i iVarAa = ((q42.e) ((b5) n0.c(b5.class))).aa();
        iVarAa.k(oVarA);
        o0 o0Var = p1.f293214a;
        return m82.g.a(iVarAa, b0.f293133a, continuation);
    }
}
