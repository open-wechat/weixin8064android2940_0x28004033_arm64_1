package d32;

import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import com.tencent.mm.ui.MMActivity;
import java.util.Map;
import ph5.c1;
import sf2.j5;
import wq4.jp1;

/* loaded from: classes2.dex */
public final class d implements tq1.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ g f207750a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ j5 f207751b;

    public d(g gVar, j5 j5Var) {
        this.f207750a = gVar;
        this.f207751b = j5Var;
    }

    @Override // tq1.a
    public final Map b(String str) {
        oh5.l[] lVarArr = new oh5.l[5];
        g gVar = this.f207750a;
        MMActivity context = gVar.f101159d;
        kotlin.jvm.internal.o.g(context, "context");
        jz jzVar = (jz) d05.z.f207384a.a(context).a(jz.class);
        lVarArr[0] = new oh5.l("behaviour_session_id", jzVar != null ? jzVar.f126833p : null);
        MMActivity activity = gVar.f101159d;
        kotlin.jvm.internal.o.g(activity, "activity");
        lVarArr[1] = new oh5.l("finder_context_id", String.valueOf(((jz) d05.z.f207384a.a(activity).a(jz.class)).f126832o));
        MMActivity activity2 = gVar.f101159d;
        kotlin.jvm.internal.o.g(activity2, "activity");
        lVarArr[2] = new oh5.l("finder_tab_context_id", ((jz) d05.z.f207384a.a(activity2).a(jz.class)).f126838r);
        jp1 liveInfo = ((BaseFinderFeed) this.f207751b).getFeedObject().getLiveInfo();
        lVarArr[3] = new oh5.l("live_enter_status", liveInfo != null ? Integer.valueOf(liveInfo.getInteger(2)) : null);
        lVarArr[4] = new oh5.l("share_username", "");
        return c1.j(lVarArr);
    }
}
