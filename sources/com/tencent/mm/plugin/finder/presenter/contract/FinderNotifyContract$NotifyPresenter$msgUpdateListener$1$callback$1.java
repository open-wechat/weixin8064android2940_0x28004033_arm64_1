package com.tencent.mm.plugin.finder.presenter.contract;

import com.tencent.mm.autogen.events.FinderMentionUpdateEvent;
import com.tencent.mm.plugin.finder.presenter.contract.FinderNotifyContract;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.view.recyclerview.WxRecyclerAdapter;
import di5.a;
import dl.kc;
import gl.dd;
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
final class FinderNotifyContract$NotifyPresenter$msgUpdateListener$1$callback$1 extends q implements a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderNotifyContract.NotifyPresenter f116136d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ FinderMentionUpdateEvent f116137e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ long f116138f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ long f116139g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FinderNotifyContract$NotifyPresenter$msgUpdateListener$1$callback$1(FinderNotifyContract.NotifyPresenter notifyPresenter, FinderMentionUpdateEvent finderMentionUpdateEvent, long j16, long j17) {
        super(0);
        this.f116136d = notifyPresenter;
        this.f116137e = finderMentionUpdateEvent;
        this.f116138f = j16;
        this.f116139g = j17;
    }

    @Override // di5.a
    public Object invoke() {
        Iterator it;
        WxRecyclerAdapter wxRecyclerAdapter;
        FinderNotifyContract.NotifyPresenter notifyPresenter = this.f116136d;
        Iterator it5 = notifyPresenter.f116093q.iterator();
        int i16 = 0;
        loop0: while (it5.hasNext()) {
            Object next = it5.next();
            int i17 = i16 + 1;
            if (i16 < 0) {
                c0.p();
                throw null;
            }
            ArrayList arrayList = (ArrayList) next;
            int i18 = 0;
            for (Object obj : arrayList) {
                int i19 = i18 + 1;
                if (i18 < 0) {
                    c0.p();
                    throw null;
                }
                g gVar = (g) obj;
                FinderMentionUpdateEvent finderMentionUpdateEvent = this.f116137e;
                kc kcVar = finderMentionUpdateEvent.f51651g;
                int i26 = kcVar.f213410d;
                ArrayList arrayList2 = notifyPresenter.f116091o;
                String str = notifyPresenter.f116086g;
                FinderNotifyContract.NotifyPresenter notifyPresenter2 = notifyPresenter;
                if (i26 == 2) {
                    String str2 = kcVar.f213411e;
                    m2.j(str, "msgUpdateListener: FollowEvent index " + i18 + " tabIndex" + i16 + ", finderUsername=" + str2, null);
                    if (str2 == null || str2.length() == 0) {
                        break loop0;
                    }
                    if (o.b(str2, gVar.f355358d.field_username) && (wxRecyclerAdapter = ((FinderNotifyContract.NotifyViewCallback) arrayList2.get(i16)).f116164m) != null) {
                        wxRecyclerAdapter.notifyItemChanged(i18, 2);
                    }
                    it = it5;
                } else {
                    dd ddVar = gVar.f355358d;
                    it = it5;
                    if (ddVar.field_id == this.f116138f || ddVar.field_svrMentionId == this.f116139g) {
                        m2.j(str, "msgUpdateListener event index " + i18 + " tabIndex" + i16, null);
                        kc kcVar2 = finderMentionUpdateEvent.f51651g;
                        int i27 = kcVar2.f213410d;
                        if (i27 == 0) {
                            WxRecyclerAdapter wxRecyclerAdapter2 = ((FinderNotifyContract.NotifyViewCallback) arrayList2.get(i16)).f116164m;
                            if (wxRecyclerAdapter2 != null) {
                                wxRecyclerAdapter2.notifyItemChanged(i18);
                            }
                        } else if (i27 == 1) {
                            gVar.f355358d.F0(kcVar2.f213409c);
                            arrayList.set(i18, gVar);
                            WxRecyclerAdapter wxRecyclerAdapter3 = ((FinderNotifyContract.NotifyViewCallback) arrayList2.get(i16)).f116164m;
                            if (wxRecyclerAdapter3 != null) {
                                wxRecyclerAdapter3.notifyItemChanged(i18, 1);
                            }
                        }
                    }
                }
                i18 = i19;
                notifyPresenter = notifyPresenter2;
                it5 = it;
            }
            i16 = i17;
        }
        return f0.f319900a;
    }
}
