package com.tencent.mm.pluginsdk.event;

import com.tencent.mm.app.b0;
import com.tencent.mm.autogen.events.NetSceneResponseEvent;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import dl.vk;
import java.util.HashMap;
import rg0.j1;

/* loaded from: classes14.dex */
public abstract class OnSceneEndProxy<T extends IEvent> extends IListener<T> implements u0 {

    /* renamed from: e */
    public static final HashMap f178482e = new HashMap();

    /* renamed from: d */
    public int f178483d;

    static {
        new HashMap();
    }

    public OnSceneEndProxy() {
        super(b0.f50648d);
        this.f178483d = 0;
    }

    public void d() {
        if (this.f178483d == 0) {
            j1.d().a(i(), this);
        }
        this.f178483d++;
    }

    public abstract n1 e(IEvent iEvent);

    public abstract IEvent f(int i16, int i17, String str, n1 n1Var, IEvent iEvent);

    public void h(IEvent iEvent) {
        n1 n1VarE = e(iEvent);
        if (n1VarE != null) {
            j1.d().g(n1VarE);
            f178482e.put(n1VarE, iEvent);
        }
    }

    public abstract int i();

    public void j() {
        int i16 = this.f178483d;
        if (i16 == 0) {
            return;
        }
        int i17 = i16 - 1;
        this.f178483d = i17;
        if (i17 == 0) {
            j1.d().s(i(), this);
        }
    }

    @Override // com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, n1 n1Var) {
        IEvent iEvent;
        if (i() != n1Var.getType() || (iEvent = (IEvent) f178482e.remove(n1Var)) == null) {
            return;
        }
        NetSceneResponseEvent netSceneResponseEvent = new NetSceneResponseEvent();
        IEvent iEventF = f(i16, i17, str, n1Var, iEvent);
        vk vkVar = netSceneResponseEvent.f51870g;
        vkVar.f214380d = iEventF;
        vkVar.f214377a = i16;
        vkVar.f214378b = i17;
        vkVar.f214379c = str;
        netSceneResponseEvent.e();
    }
}
