package com.tencent.mm.plugin.finder.presenter.contract;

import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.c2;
import com.tencent.mm.autogen.events.FinderMentionUpdateEvent;
import com.tencent.mm.plugin.finder.presenter.contract.FinderNotifyContractNew;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.view.RefreshLoadMoreLayout;
import com.tencent.shadow.core.common.HostConstants;
import d05.e;
import di5.a;
import dl.kc;
import gl.dd;
import hi2.a1;
import hi2.z0;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import kotlin.jvm.internal.q;
import oh5.f0;
import ph5.c0;
import sf2.g;

@Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n\u00a2\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Loh5/f0;", "invoke", "()V", "<anonymous>"}, k = 3, mv = {1, 9, 0})
/* loaded from: classes2.dex */
final class FinderNotifyContractNew$NotifyPresenter$msgUpdateListener$1$callback$1 extends q implements a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderNotifyContractNew.NotifyPresenter f116257d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ FinderMentionUpdateEvent f116258e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ long f116259f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ long f116260g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FinderNotifyContractNew$NotifyPresenter$msgUpdateListener$1$callback$1(FinderNotifyContractNew.NotifyPresenter notifyPresenter, FinderMentionUpdateEvent finderMentionUpdateEvent, long j16, long j17) {
        super(0);
        this.f116257d = notifyPresenter;
        this.f116258e = finderMentionUpdateEvent;
        this.f116259f = j16;
        this.f116260g = j17;
    }

    /* JADX WARN: Type inference failed for: r3v0 */
    /* JADX WARN: Type inference failed for: r3v1, types: [java.lang.Object[], java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r3v17 */
    @Override // di5.a
    public Object invoke() throws Throwable {
        String str;
        RecyclerView recyclerView;
        c2 adapter;
        RecyclerView recyclerView2;
        c2 adapter2;
        FinderNotifyContractNew.NotifyPresenter notifyPresenter = this.f116257d;
        a1 a1Var = notifyPresenter.f116243t;
        ?? r36 = 0;
        String str2 = HostConstants.LOADER_APPID;
        if (a1Var == null) {
            o.o(HostConstants.LOADER_APPID);
            throw null;
        }
        Iterator it = ((ArrayList) a1Var.f261755d).iterator();
        int i16 = 0;
        while (it.hasNext()) {
            Object next = it.next();
            int i17 = i16 + 1;
            if (i16 < 0) {
                Throwable th6 = r36;
                c0.p();
                throw th6;
            }
            g gVar = (g) next;
            FinderMentionUpdateEvent finderMentionUpdateEvent = this.f116258e;
            kc kcVar = finderMentionUpdateEvent.f51651g;
            int i18 = kcVar.f213410d;
            int i19 = notifyPresenter.f116234h;
            if (i18 == 2) {
                String str3 = kcVar.f213411e;
                m2.j(FinderNotifyContractNew.NotifyPresenter.B, "msgUpdateListener: FollowEvent index " + i16 + " tabIndex" + i19 + ", finderUsername=" + str3, r36);
                if (str3 == null || str3.length() == 0) {
                    break;
                }
                if (o.b(str3, gVar.f355358d.field_username)) {
                    FinderNotifyContractNew.NotifyViewCallback notifyViewCallback = notifyPresenter.f116245v;
                    if (notifyViewCallback == null) {
                        o.o("viewCallback");
                        throw r36;
                    }
                    RefreshLoadMoreLayout refreshLoadMoreLayout = notifyViewCallback.f116275g;
                    if (refreshLoadMoreLayout != null && (recyclerView2 = refreshLoadMoreLayout.getRecyclerView()) != null && (adapter2 = recyclerView2.getAdapter()) != null) {
                        adapter2.notifyItemChanged(i16, 2);
                    }
                }
                str = str2;
            } else {
                dd ddVar = gVar.f355358d;
                str = str2;
                if (ddVar.field_id == this.f116259f || ddVar.field_svrMentionId == this.f116260g) {
                    m2.j(FinderNotifyContractNew.NotifyPresenter.B, "msgUpdateListener event index " + i16 + " tabIndex" + i19, null);
                    kc kcVar2 = finderMentionUpdateEvent.f51651g;
                    int i26 = kcVar2.f213410d;
                    dd ddVar2 = gVar.f355358d;
                    if (i26 == 0) {
                        a1 a1Var2 = notifyPresenter.f116243t;
                        if (a1Var2 == null) {
                            o.o(str);
                            throw null;
                        }
                        e.launch$default(a1Var2, null, null, new z0(ddVar2.field_id, null, null, false, a1Var2, null), 3, null);
                    } else if (i26 == 1) {
                        ddVar2.F0(kcVar2.f213409c);
                        a1 a1Var3 = notifyPresenter.f116243t;
                        if (a1Var3 == null) {
                            o.o(str);
                            throw null;
                        }
                        ((ArrayList) a1Var3.f261755d).set(i16, gVar);
                        FinderNotifyContractNew.NotifyViewCallback notifyViewCallback2 = notifyPresenter.f116245v;
                        if (notifyViewCallback2 == null) {
                            o.o("viewCallback");
                            throw null;
                        }
                        RefreshLoadMoreLayout refreshLoadMoreLayout2 = notifyViewCallback2.f116275g;
                        if (refreshLoadMoreLayout2 != null && (recyclerView = refreshLoadMoreLayout2.getRecyclerView()) != null && (adapter = recyclerView.getAdapter()) != null) {
                            adapter.notifyItemChanged(i16, 1);
                        }
                    } else {
                        continue;
                    }
                }
            }
            i16 = i17;
            str2 = str;
            r36 = 0;
        }
        return f0.f319900a;
    }
}
