package com.tencent.mm.plugin.finder.presenter.contract;

import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.c2;
import com.tencent.mm.autogen.events.FinderThanksUpdateEvent;
import com.tencent.mm.plugin.finder.presenter.contract.FinderNotifyContractNew;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.view.RefreshLoadMoreLayout;
import com.tencent.shadow.core.common.HostConstants;
import di5.a;
import dl.ld;
import gl.dd;
import hi2.a1;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import kotlin.jvm.internal.q;
import oh5.f0;
import ph5.c0;
import sf2.g;

@Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n\u00a2\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Loh5/f0;", "invoke", "()V", "<anonymous>"}, k = 3, mv = {1, 9, 0})
/* loaded from: classes2.dex */
final class FinderNotifyContractNew$NotifyPresenter$thanksUpdateListener$1$callback$1 extends q implements a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Long f116265d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f116266e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ FinderNotifyContractNew.NotifyPresenter f116267f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Integer f116268g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ FinderThanksUpdateEvent f116269h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FinderNotifyContractNew$NotifyPresenter$thanksUpdateListener$1$callback$1(Long l16, String str, FinderNotifyContractNew.NotifyPresenter notifyPresenter, Integer num, FinderThanksUpdateEvent finderThanksUpdateEvent) {
        super(0);
        this.f116265d = l16;
        this.f116266e = str;
        this.f116267f = notifyPresenter;
        this.f116268g = num;
        this.f116269h = finderThanksUpdateEvent;
    }

    @Override // di5.a
    public Object invoke() {
        RecyclerView recyclerView;
        c2 adapter;
        String str = FinderNotifyContractNew.NotifyPresenter.B;
        StringBuilder sb6 = new StringBuilder("thanksUpdateListener event objectID:");
        Long l16 = this.f116265d;
        sb6.append(l16);
        sb6.append(" wxUsername:");
        String str2 = this.f116266e;
        sb6.append(str2);
        m2.j(str, sb6.toString(), null);
        FinderNotifyContractNew.NotifyPresenter notifyPresenter = this.f116267f;
        a1 a1Var = notifyPresenter.f116243t;
        if (a1Var == null) {
            o.o(HostConstants.LOADER_APPID);
            throw null;
        }
        int i16 = 0;
        for (Object obj : a1Var.f261755d) {
            int i17 = i16 + 1;
            if (i16 < 0) {
                c0.p();
                throw null;
            }
            g gVar = (g) obj;
            int i18 = gVar.f355358d.field_type;
            Integer num = this.f116268g;
            boolean z16 = i18 == 2 && num != null && num.intValue() == 2;
            dd ddVar = gVar.f355358d;
            boolean z17 = ddVar.field_type == 15 && num != null && num.intValue() == 3;
            boolean z18 = ddVar.field_type == 33 && num != null && num.intValue() == 5;
            if (z16 || z17 || z18) {
                long j16 = ddVar.field_objectId;
                if (l16 != null && j16 == l16.longValue() && o.b(ddVar.field_contact.getUsername(), str2)) {
                    m2.j(FinderNotifyContractNew.NotifyPresenter.B, "thanksUpdateListener event index " + i16, null);
                    ld ldVar = this.f116269h.f51678g;
                    ddVar.F0(ldVar != null && ldVar.f213500b);
                    a1 a1Var2 = notifyPresenter.f116243t;
                    if (a1Var2 == null) {
                        o.o(HostConstants.LOADER_APPID);
                        throw null;
                    }
                    a1Var2.f261755d.set(i16, gVar);
                    FinderNotifyContractNew.NotifyViewCallback notifyViewCallback = notifyPresenter.f116245v;
                    if (notifyViewCallback == null) {
                        o.o("viewCallback");
                        throw null;
                    }
                    RefreshLoadMoreLayout refreshLoadMoreLayout = notifyViewCallback.f116275g;
                    if (refreshLoadMoreLayout != null && (recyclerView = refreshLoadMoreLayout.getRecyclerView()) != null && (adapter = recyclerView.getAdapter()) != null) {
                        adapter.notifyItemChanged(i16, 1);
                    }
                }
            }
            i16 = i17;
        }
        return f0.f319900a;
    }
}
