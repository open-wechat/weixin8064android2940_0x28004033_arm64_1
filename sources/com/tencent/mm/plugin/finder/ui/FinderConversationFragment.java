package com.tencent.mm.plugin.finder.ui;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.FinderSysNotificationEvent;
import com.tencent.mm.plugin.finder.storage.a30;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.ui.MMFragmentActivity;
import com.tencent.wcdb.core.Database;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import wq4.al2;
import wq4.oc2;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/plugin/finder/ui/FinderConversationFragment;", "Lcom/tencent/mm/plugin/finder/ui/FinderBaseConversationFragment;", "<init>", "()V", "plugin-finder_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes9.dex */
public final class FinderConversationFragment extends FinderBaseConversationFragment {
    public static final /* synthetic */ int I = 0;
    public fk2.u5 E;
    public final FinderConversationFragment$notificationListener$1 H;
    public final oh5.g C = oh5.h.a(new x2(this));
    public final t32.t D = a30.f119328e.a();
    public final int[] F = {4};
    public final int G = 1;

    /* JADX WARN: Type inference failed for: r1v0, types: [com.tencent.mm.plugin.finder.ui.FinderConversationFragment$notificationListener$1] */
    public FinderConversationFragment() {
        final com.tencent.mm.app.b0 b0Var = com.tencent.mm.app.b0.f50648d;
        this.H = new IListener<FinderSysNotificationEvent>(b0Var) { // from class: com.tencent.mm.plugin.finder.ui.FinderConversationFragment$notificationListener$1
            {
                this.__eventId = 1367267480;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) throws IllegalAccessException, IOException, IllegalArgumentException, InvocationTargetException {
                FinderSysNotificationEvent event = (FinderSysNotificationEvent) iEvent;
                kotlin.jvm.internal.o.g(event, "event");
                dl.hd hdVar = event.f51674g;
                if (hdVar == null) {
                    return true;
                }
                com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderBaseConversationFragment", "[notificationListener] brief:" + hdVar.f213024a + ", time:" + hdVar.f213025b, null);
                int i16 = FinderConversationFragment.I;
                FinderConversationFragment finderConversationFragment = this.f120838d;
                finderConversationFragment.s0();
                View view = finderConversationFragment.f193371h;
                if (view == null) {
                    return true;
                }
                view.post(new s2(finderConversationFragment));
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
        t32.i0 i0Var = new t32.i0(this);
        i0Var.f360399s = new t32.l0(o2.f121872d);
        i0Var.f360398r = new t32.g0(this, new p2(this), new q2(this));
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
        fk2.u5 u5Var = this.E;
        if (u5Var != null) {
            u5Var.f230592d = null;
            fk2.b bVar = u5Var.f230595g;
            if (bVar != null) {
                bVar.f230211a = false;
                bVar.f230212b = null;
            }
            u5Var.f230663h = null;
        }
        dead();
    }

    @Override // com.tencent.mm.plugin.finder.ui.FinderBaseConversationFragment, com.tencent.mm.chatting.BasePrivateMsgConvListFragment, com.tencent.mm.ui.component.UIComponentFragment, com.tencent.mm.hellhoundlib.fragments.HellAndroidXFragment, androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        View view = this.f193371h;
        if (view != null) {
            view.post(new w2(this));
        }
    }

    @Override // com.tencent.mm.plugin.finder.ui.FinderBaseConversationFragment, com.tencent.mm.chatting.BasePrivateMsgConvListFragment, com.tencent.mm.ui.component.UIComponentFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) throws IllegalAccessException, IOException, IllegalArgumentException, InvocationTargetException {
        kotlin.jvm.internal.o.g(view, "view");
        if (b0() instanceof t32.i0) {
            String string = getString(R.string.cqn);
            t32.t tVar = this.D;
            tVar.f360518y1 = string;
            tVar.field_sessionId = "finder_system_message";
            x90.x xVar = (x90.x) bv4.n0.c(x90.x.class);
            Context context = com.tencent.mm.sdk.platformtools.a3.f181960a;
            String str = tVar.f360518y1;
            if (str == null) {
                str = "";
            }
            ((w90.e) xVar).getClass();
            tVar.f360517x1 = com.tencent.mm.pluginsdk.ui.span.a0.i(context, str);
            s0();
            wm.a aVarB0 = b0();
            kotlin.jvm.internal.o.e(aVarB0, "null cannot be cast to non-null type com.tencent.mm.plugin.finder.conv.FinderConversationFirstFixAdapter");
            ((t32.i0) aVarB0).f360444t.add(tVar);
        }
        super.onViewCreated(view, bundle);
        fk2.u5 u5Var = new fk2.u5();
        fk2.b bVar = u5Var.f230595g;
        if (bVar != null) {
            bVar.f230212b = new r2(this);
        }
        RecyclerView conversationRecyclerView = ((y32.h) ((oh5.n) this.C).getValue()).f429156b;
        kotlin.jvm.internal.o.f(conversationRecyclerView, "conversationRecyclerView");
        u5Var.f230592d = conversationRecyclerView;
        conversationRecyclerView.f(u5Var);
        fk2.b bVar2 = u5Var.f230595g;
        if (bVar2 != null) {
            bVar2.f230211a = true;
        }
        if (conversationRecyclerView.getAdapter() instanceof t32.i0) {
            androidx.recyclerview.widget.c2 adapter = conversationRecyclerView.getAdapter();
            kotlin.jvm.internal.o.e(adapter, "null cannot be cast to non-null type com.tencent.mm.plugin.finder.conv.FinderConversationFirstFixAdapter");
            u5Var.f230663h = (t32.i0) adapter;
        }
        this.E = u5Var;
    }

    @Override // com.tencent.mm.plugin.finder.ui.FinderBaseConversationFragment
    public void q0() {
        fk2.u5 u5Var = this.E;
        boolean z16 = false;
        if (u5Var != null && u5Var.a()) {
            z16 = true;
        }
        if (z16) {
            r0();
        }
    }

    public final void r0() {
        String stringExtra;
        Intent intent;
        al2 al2VarJ3 = null;
        q12.b bVarV2 = k12.a.v2(k12.b.f285577e, false, 1, null);
        int i16 = bVarV2 != null ? bVarV2.field_systemMsgCount : 0;
        if (i16 > 0) {
            ((fk2.f3) bv4.n0.c(fk2.f3.class)).gc(i16, 1L);
            bv4.m mVarC = bv4.n0.c(fk2.f3.class);
            kotlin.jvm.internal.o.f(mVarC, "getService(...)");
            fk2.f3 f3Var = (fk2.f3) mVarC;
            FragmentActivity activity = getActivity();
            if (activity != null) {
                jz jzVar = activity instanceof MMFragmentActivity ? (jz) d05.z.f207384a.a((AppCompatActivity) activity).a(jz.class) : null;
                if (jzVar != null) {
                    al2VarJ3 = jzVar.J3();
                }
            }
            fk2.f3.ob(f3Var, "11", 4, 1, 5, 0, i16, null, null, 0L, al2VarJ3, 0, 0, 3520, null);
        } else {
            ((fk2.f3) bv4.n0.c(fk2.f3.class)).gc(0, 1L);
        }
        FragmentActivity activity2 = getActivity();
        if (activity2 == null || (intent = activity2.getIntent()) == null || (stringExtra = intent.getStringExtra("key_context_id")) == null) {
            stringExtra = "";
        }
        ((fk2.f3) bv4.n0.c(fk2.f3.class)).xg(stringExtra, 0);
    }

    public final void s0() throws IllegalAccessException, IOException, IllegalArgumentException, InvocationTargetException {
        Object obj;
        boolean zB = zo.y.f446449t.b();
        t32.t tVar = this.D;
        if (zB) {
            tVar.field_updateTime = rg0.j1.u().d().t(com.tencent.mm.storage.y2.USERINFO_FINDER_LATEST_NOTIFICATION_TIME_LONG_SYNC, 0L) * 1000;
            tVar.field_digest = rg0.j1.u().d().v(com.tencent.mm.storage.y2.USERINFO_FINDER_LATEST_NOTIFICATION_BRIEF_STRING_SYNC, "");
            com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderBaseConversationFragment", "newSysMsg, digest: " + tVar.field_digest, null);
            obj = null;
        } else {
            ArrayList arrayList = new ArrayList();
            dl2.x xVar = dl2.y.f214881a;
            List listB = xVar.b(Database.DictDefaultMatchValue, 1, (32 & 4) != 0 ? new int[0] : this.F, this.G, (String) ((oh5.n) this.f120813w).getValue(), (32 & 32) != 0 ? 0 : 0);
            ArrayList arrayList2 = new ArrayList();
            Iterator it = listB.iterator();
            while (it.hasNext()) {
                sf2.g gVarJ = xVar.j((gl.dd) it.next());
                if (gVarJ != null) {
                    arrayList2.add(gVarJ);
                }
            }
            arrayList.addAll(arrayList2);
            if (!arrayList.isEmpty()) {
                oc2 oc2Var = ((sf2.g) arrayList.get(0)).f355358d.field_notify;
                tVar.field_updateTime = rg0.j1.u().d().t(com.tencent.mm.storage.y2.USERINFO_FINDER_LATEST_NOTIFICATION_TIME_LONG_SYNC, ((sf2.g) arrayList.get(0)).f355358d.field_createTime) * 1000;
                tVar.field_digest = rg0.j1.u().d().v(com.tencent.mm.storage.y2.USERINFO_FINDER_LATEST_NOTIFICATION_BRIEF_STRING_SYNC, oc2Var.getString(0));
                obj = null;
                com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderBaseConversationFragment", "sysMsg, digest: " + tVar.field_digest, null);
            } else {
                obj = null;
            }
        }
        q12.b bVarV2 = k12.a.v2(k12.b.f285577e, false, 1, obj);
        tVar.field_unReadCount = bVarV2 != null ? bVarV2.field_systemMsgCount : 0;
        tVar.field_readStatus = 0;
    }
}
