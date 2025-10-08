package com.tencent.mm.plugin.finder.ui;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.FinderWxSysNotificationEvent;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import java.util.Set;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/plugin/finder/ui/FinderWxConversationFragment;", "Lcom/tencent/mm/plugin/finder/ui/FinderBaseConversationFragment;", "<init>", "()V", "plugin-finder_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes9.dex */
public final class FinderWxConversationFragment extends FinderBaseConversationFragment {
    public static final /* synthetic */ int E = 0;
    public final t32.t C = new t32.t();
    public final FinderWxConversationFragment$notificationListener$1 D;

    /* JADX WARN: Type inference failed for: r1v0, types: [com.tencent.mm.plugin.finder.ui.FinderWxConversationFragment$notificationListener$1] */
    public FinderWxConversationFragment() {
        final com.tencent.mm.app.b0 b0Var = com.tencent.mm.app.b0.f50648d;
        this.D = new IListener<FinderWxSysNotificationEvent>(b0Var) { // from class: com.tencent.mm.plugin.finder.ui.FinderWxConversationFragment$notificationListener$1
            {
                this.__eventId = -562898023;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                FinderWxSysNotificationEvent event = (FinderWxSysNotificationEvent) iEvent;
                kotlin.jvm.internal.o.g(event, "event");
                dl.sd sdVar = event.f51685g;
                if (sdVar == null) {
                    return true;
                }
                com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderBaseConversationFragment", "[notificationListener] brief:" + sdVar.f214084a + ", time:" + sdVar.f214085b + ", count:" + sdVar.f214086c, null);
                FinderWxConversationFragment finderWxConversationFragment = this.f121144d;
                t32.t tVar = finderWxConversationFragment.C;
                tVar.field_unReadCount = sdVar.f214086c;
                tVar.field_updateTime = ((long) sdVar.f214085b) * 1000;
                tVar.field_readStatus = 0;
                tVar.field_digest = sdVar.f214084a;
                View view = finderWxConversationFragment.f193371h;
                if (view == null) {
                    return true;
                }
                view.post(new dj(finderWxConversationFragment));
                return true;
            }
        };
    }

    @Override // com.tencent.mm.chatting.BasePrivateMsgConvListFragment, com.tencent.mm.ui.component.UIComponentFragment
    public Set O() {
        return ph5.o1.a(zl2.j.class);
    }

    @Override // com.tencent.mm.plugin.finder.ui.FinderBaseConversationFragment, com.tencent.mm.chatting.BasePrivateMsgConvListFragment
    public wm.a Y() {
        Bundle arguments = getArguments();
        int i16 = arguments != null ? arguments.getInt("KEY_TALKER_TYPE", -1) : -1;
        Bundle arguments2 = getArguments();
        int i17 = arguments2 != null ? arguments2.getInt("KEY_TALKER_SCENE", -1) : -1;
        t32.i0 i0Var = new t32.i0(this);
        i0Var.f360399s = new t32.l0(aj.f121205d);
        i0Var.f360398r = new t32.g0(this, new bj(this), new cj(this));
        i0Var.f360397q = i17;
        i0Var.f360396p = i16;
        return i0Var;
    }

    @Override // com.tencent.mm.plugin.finder.ui.FinderBaseConversationFragment, androidx.fragment.app.Fragment
    public void onActivityResult(int i16, int i17, Intent intent) {
        if (i16 == 1 && i17 == 1) {
            wm.a aVarB0 = b0();
            kotlin.jvm.internal.o.e(aVarB0, "null cannot be cast to non-null type com.tencent.mm.plugin.finder.conv.FinderConversationAdapter");
            ((t32.b0) aVarB0).F("findersayhisessionholder");
        }
    }

    @Override // com.tencent.mm.ui.component.UIComponentFragment, com.tencent.mm.hellhoundlib.fragments.HellAndroidXFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) throws IllegalAccessException, NoSuchFieldException, SecurityException, IllegalArgumentException {
        super.onCreate(bundle);
        alive();
    }

    @Override // com.tencent.mm.plugin.finder.ui.FinderBaseConversationFragment, com.tencent.mm.chatting.BasePrivateMsgConvListFragment, com.tencent.mm.hellhoundlib.fragments.HellAndroidXFragment, androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        pp2.z7 z7VarU = ((dz0.w6) bv4.n0.c(dz0.w6.class)).ke().U();
        Context context = getContext();
        ((com.tencent.mm.plugin.finder.extension.reddot.b1) z7VarU).h(context != null ? np2.c.e(context) : null, pp2.y7.f329631m);
        dead();
    }

    @Override // com.tencent.mm.plugin.finder.ui.FinderBaseConversationFragment, com.tencent.mm.chatting.BasePrivateMsgConvListFragment, com.tencent.mm.ui.component.UIComponentFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        kotlin.jvm.internal.o.g(view, "view");
        int iR = rg0.j1.u().d().r(com.tencent.mm.storage.y2.USERINFO_FINDER_WX_PRIVATE_SYS_MSG_TIME_INT_SYNC, 0);
        if ((b0() instanceof t32.i0) && iR > 0) {
            String string = getString(R.string.cqn);
            t32.t tVar = this.C;
            tVar.f360518y1 = string;
            tVar.field_sessionId = "finder_wx_system_message";
            x90.x xVar = (x90.x) bv4.n0.c(x90.x.class);
            Context context = com.tencent.mm.sdk.platformtools.a3.f181960a;
            String str = tVar.f360518y1;
            if (str == null) {
                str = "";
            }
            ((w90.e) xVar).getClass();
            tVar.f360517x1 = com.tencent.mm.pluginsdk.ui.span.a0.i(context, str);
            r0(false);
            wm.a aVarB0 = b0();
            kotlin.jvm.internal.o.e(aVarB0, "null cannot be cast to non-null type com.tencent.mm.plugin.finder.conv.FinderConversationFirstFixAdapter");
            ((t32.i0) aVarB0).f360444t.add(tVar);
        }
        super.onViewCreated(view, bundle);
    }

    public final void r0(boolean z16) {
        int iR = rg0.j1.u().d().r(com.tencent.mm.storage.y2.USERINFO_FINDER_WX_PRIVATE_SYS_MSG_TIME_INT_SYNC, 0);
        String strV = rg0.j1.u().d().v(com.tencent.mm.storage.y2.USERINFO_FINDER_WX_PRIVATE_SYS_MSG_BRIEF_STRING_SYNC, "");
        com.tencent.mm.storage.r2 r2VarD = rg0.j1.u().d();
        com.tencent.mm.storage.y2 y2Var = com.tencent.mm.storage.y2.USERINFO_FINDER_WX_PRIVATE_SYS_MSG_UNREAD_COUNT_INT_SYNC;
        int iR2 = r2VarD.r(y2Var, 0);
        if (iR > 0) {
            long j16 = iR * 1000;
            t32.t tVar = this.C;
            tVar.field_updateTime = j16;
            tVar.field_digest = strV;
            tVar.f360518y1 = getString(R.string.cqn);
            x90.x xVar = (x90.x) bv4.n0.c(x90.x.class);
            Context context = com.tencent.mm.sdk.platformtools.a3.f181960a;
            String str = tVar.f360518y1;
            String str2 = str != null ? str : "";
            ((w90.e) xVar).getClass();
            tVar.f360517x1 = com.tencent.mm.pluginsdk.ui.span.a0.i(context, str2);
            tVar.field_unReadCount = iR2;
            tVar.field_readStatus = 0;
            if (z16) {
                tVar.field_unReadCount = 0;
                rg0.j1.u().d().x(y2Var, 0);
            }
            View view = this.f193371h;
            if (view != null) {
                view.post(new ej(this));
            }
        }
    }
}
