package ov2;

import com.tencent.mm.plugin.game.luggage.ui.circle.AtSomeoneView;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.LinkedList;
import java.util.List;
import rg0.j1;

/* loaded from: classes9.dex */
public class g implements a65.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ n f322630a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ AtSomeoneView f322631b;

    public g(AtSomeoneView atSomeoneView, n nVar) {
        this.f322631b = atSomeoneView;
        this.f322630a = nVar;
    }

    @Override // a65.a
    public Object call(Object obj) {
        com.tencent.mm.protobuf.f fVar;
        com.tencent.mm.modelbase.f fVar2 = (com.tencent.mm.modelbase.f) obj;
        m2.j("MicroMsg.AtSomeoneView", "do GetRemindUserListResponse errtype: %s, errcode: %s", Integer.valueOf(fVar2.f66520a), Integer.valueOf(fVar2.f66521b));
        if (fVar2.f66520a == 0 && fVar2.f66521b == 0 && (fVar = fVar2.f66523d) != null) {
            ((LinkedList) this.f322631b.f131557e2).addAll(((xt2.b) fVar).f427608d);
            ((LinkedList) this.f322631b.f131558f2).addAll(((xt2.b) fVar2.f66523d).f427609e);
            if (((xt2.b) fVar2.f66523d).f427611g) {
                o oVar = p.f322660d;
                if (oVar.a().size() != 0) {
                    AtSomeoneView atSomeoneView = this.f322631b;
                    atSomeoneView.m1(atSomeoneView.f131557e2, oVar.a());
                    n nVar = this.f322630a;
                    if (nVar != null) {
                        ((c) nVar).a(true);
                    }
                } else {
                    this.f322631b.f131560h2.putByteArray("context", ((xt2.b) fVar2.f66523d).f427610f.g());
                    this.f322631b.k1(this.f322630a);
                }
            } else {
                AtSomeoneView atSomeoneView2 = this.f322631b;
                atSomeoneView2.m1(atSomeoneView2.f131557e2, atSomeoneView2.f131558f2);
                List normalFriends = this.f322631b.f131558f2;
                kotlin.jvm.internal.o.g(normalFriends, "normalFriends");
                if (p.f322661e == null) {
                    synchronized (p.class) {
                        if (p.f322661e == null) {
                            p.f322661e = new p(null);
                        }
                    }
                }
                p pVar = p.f322661e;
                if (pVar == null) {
                    kotlin.jvm.internal.o.o("instance");
                    throw null;
                }
                pVar.f322662a = j1.b().h();
                p pVar2 = p.f322661e;
                if (pVar2 == null) {
                    kotlin.jvm.internal.o.o("instance");
                    throw null;
                }
                pVar2.f322663b = normalFriends;
                p pVar3 = p.f322661e;
                if (pVar3 == null) {
                    kotlin.jvm.internal.o.o("instance");
                    throw null;
                }
                pVar3.f322664c = System.currentTimeMillis();
                n nVar2 = this.f322630a;
                if (nVar2 != null) {
                    ((c) nVar2).a(true);
                }
            }
        } else {
            m2.e("MicroMsg.AtSomeoneView", "cgi request fail", null);
            AtSomeoneView atSomeoneView3 = this.f322631b;
            atSomeoneView3.m1(atSomeoneView3.f131557e2, p.f322660d.a());
        }
        return null;
    }
}
