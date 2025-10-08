package ov2;

import com.tencent.mm.plugin.game.luggage.ui.circle.AtSomeoneView;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.LinkedList;

/* loaded from: classes9.dex */
public class h implements com.tencent.mm.ipcinvoker.wx_extension.v {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ n f322633a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ AtSomeoneView f322634b;

    public h(AtSomeoneView atSomeoneView, n nVar) {
        this.f322634b = atSomeoneView;
        this.f322633a = nVar;
    }

    @Override // com.tencent.mm.ipcinvoker.wx_extension.v
    public void a(int i16, int i17, String str, com.tencent.mm.modelbase.o oVar) {
        m2.j("MicroMsg.AtSomeoneView", "do GetRemindUserListResponse errType: %s, errCode: %s", Integer.valueOf(i16), Integer.valueOf(i17));
        n nVar = this.f322633a;
        if (i16 != 0 || i17 != 0 || oVar == null) {
            m2.e("MicroMsg.AtSomeoneView", "cgi request fail", null);
            if (nVar != null) {
                nVar.getClass();
                return;
            }
            return;
        }
        xt2.b bVar = (xt2.b) oVar.f66621b.f66604a;
        AtSomeoneView atSomeoneView = this.f322634b;
        ((LinkedList) atSomeoneView.f131557e2).addAll(bVar.f427608d);
        ((LinkedList) atSomeoneView.f131558f2).addAll(bVar.f427609e);
        if (bVar.f427611g) {
            atSomeoneView.f131560h2.putByteArray("context", bVar.f427610f.g());
            atSomeoneView.k1(nVar);
        } else {
            atSomeoneView.m1(atSomeoneView.f131557e2, atSomeoneView.f131558f2);
            if (nVar != null) {
                ((c) nVar).a(true);
            }
        }
    }
}
