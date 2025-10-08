package tl3;

import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.i8;
import nt0.g9;

/* loaded from: classes9.dex */
public final class a0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f365479d;

    public a0(String str) {
        this.f365479d = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        i8 i8Var = new i8();
        rn0.q qVar = new rn0.q();
        bm3.a aVar = new bm3.a();
        i0 i0Var = i0.f365530a;
        String toUser = this.f365479d;
        kotlin.jvm.internal.o.g(toUser, "toUser");
        String string = i0.f365535f.getString(toUser, null);
        cm3.k kVar = cm3.l.E;
        cm3.i iVarB = string == null ? kVar.b() : kVar.f(string);
        aVar.f17003b = iVarB;
        qVar.f347435i = 1077936177;
        qVar.f(aVar);
        qVar.f347423f = a3.f181960a.getString(R.string.giz);
        qVar.f347439j = a3.f181960a.getString(R.string.f48243gj0);
        i8Var.g1(rn0.q.t(qVar, null, null));
        i8Var.setType(1077936177);
        i8Var.p1(0);
        i8Var.G1(toUser);
        i8Var.h1(g9.o(toUser));
        long jX = g9.x(i8Var);
        dm3.a.f(3, 1, "", toUser, iVarB.d());
        m2.j("MicroMsg.QuickRingtoneHelper", "insert ringtone msg %d", Long.valueOf(jX));
    }
}
