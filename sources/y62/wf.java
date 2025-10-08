package y62;

import com.tencent.mm.autogen.events.FinderGamePostEvent;
import wq4.hu1;

/* loaded from: classes3.dex */
public final class wf implements com.tencent.mm.pluginsdk.model.app.t4 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ag f432066a;

    public wf(ag agVar) {
        this.f432066a = agVar;
    }

    @Override // com.tencent.mm.pluginsdk.model.app.t4
    public final void a(boolean z16, boolean z17) {
        if (z16) {
            if (com.tencent.mm.plugin.finder.assist.x2.f97170b == 18) {
                com.tencent.mm.plugin.finder.assist.x2.f97169a.b(6);
            }
            ag agVar = this.f432066a;
            ((zd2.l1) agVar.business(zd2.l1.class)).E3((hu1) ((kotlinx.coroutines.flow.g3) ((zd2.z0) agVar.business(zd2.z0.class)).f444362f).getValue());
            FinderGamePostEvent finderGamePostEvent = new FinderGamePostEvent();
            finderGamePostEvent.f51625g.f213266a = true;
            finderGamePostEvent.e();
        }
    }
}
