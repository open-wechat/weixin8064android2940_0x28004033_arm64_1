package com.tencent.mm.plugin.finder.viewmodel.component;

import android.app.Activity;
import android.os.Bundle;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.MemberStatusEvent;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.plugin.finder.ui.FinderHomeUI;
import com.tencent.mm.plugin.finder.ui.fragment.FinderHomeTabFragment;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.ui.component.UIComponent;
import com.tencent.mm.view.RefreshLoadMoreLayout;

/* loaded from: classes2.dex */
public final class cz extends UIComponent {

    /* renamed from: d */
    public BaseFinderFeed f126041d;

    /* renamed from: e */
    public final bz f126042e;

    /* renamed from: f */
    public final l52.j0 f126043f;

    /* renamed from: g */
    public final String f126044g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cz(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
        this.f126042e = new bz(this);
        this.f126043f = new l52.j0();
        this.f126044g = "FinderRecoverPageUIC_" + hashCode() + '_' + System.currentTimeMillis();
    }

    public static final RecyclerView B3(cz czVar) {
        View viewFindViewById;
        if (czVar.getActivity() instanceof FinderHomeUI) {
            AppCompatActivity activity = czVar.getActivity();
            kotlin.jvm.internal.o.g(activity, "activity");
            View view = ((FinderHomeUIC) d05.z.f207384a.a(activity).a(FinderHomeUIC.class)).getActiveFragment().getView();
            viewFindViewById = view != null ? view.findViewById(R.id.m6e) : null;
        } else {
            viewFindViewById = czVar.findViewById(R.id.m6e);
        }
        RefreshLoadMoreLayout refreshLoadMoreLayout = viewFindViewById instanceof RefreshLoadMoreLayout ? (RefreshLoadMoreLayout) viewFindViewById : null;
        if (refreshLoadMoreLayout != null) {
            return refreshLoadMoreLayout.getRecyclerView();
        }
        return null;
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onCreateAfter(Bundle bundle) {
        super.onCreateAfter(bundle);
        boolean z16 = getActivity() instanceof FinderHomeUI;
        bz bzVar = this.f126042e;
        if (z16) {
            AppCompatActivity activity = getActivity();
            kotlin.jvm.internal.o.g(activity, "activity");
            for (FinderHomeTabFragment finderHomeTabFragment : ((FinderHomeUIC) d05.z.f207384a.a(activity).a(FinderHomeUIC.class)).getFragments()) {
                Activity context = getContext();
                kotlin.jvm.internal.o.g(context, "context");
                d05.z zVar = d05.z.f207384a;
                if (!(context instanceof AppCompatActivity)) {
                    throw new IllegalStateException("Check failed.".toString());
                }
                h42.c cVarL3 = ((jz) zVar.a((AppCompatActivity) context).a(jz.class)).L3(finderHomeTabFragment.f121580p);
                if (cVarL3 != null) {
                    cVarL3.a(bzVar);
                }
            }
        } else {
            Activity context2 = getContext();
            kotlin.jvm.internal.o.g(context2, "context");
            d05.z zVar2 = d05.z.f207384a;
            if (!(context2 instanceof AppCompatActivity)) {
                throw new IllegalStateException("Check failed.".toString());
            }
            Object objA = zVar2.a((AppCompatActivity) context2).a(jz.class);
            kotlin.jvm.internal.o.f(objA, "get(...)");
            h42.c cVarO0 = pp2.k9.O0((pp2.k9) objA, 0, 1, null);
            if (cVarO0 != null) {
                cVarO0.a(bzVar);
            }
        }
        final AppCompatActivity activity2 = getActivity();
        new IListener<MemberStatusEvent>(activity2) { // from class: com.tencent.mm.plugin.finder.viewmodel.component.FinderRecoverPageUIC$onCreateAfter$2
            {
                this.__eventId = -616994146;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                b32.s1 contact;
                MemberStatusEvent event = (MemberStatusEvent) iEvent;
                kotlin.jvm.internal.o.g(event, "event");
                cz czVar = this.f125622d;
                BaseFinderFeed baseFinderFeed = czVar.f126041d;
                if (baseFinderFeed == null || (contact = baseFinderFeed.getContact()) == null) {
                    return false;
                }
                String strO0 = contact.O0();
                dl.sj sjVar = event.f51841g;
                strO0.equals(sjVar.f214101b);
                if (ff2.f.f228669a.d(Integer.valueOf(sjVar.f214102c))) {
                    return false;
                }
                czVar.f126043f.c();
                return false;
            }
        };
        l52.j0 j0Var = this.f126043f;
        j0Var.getClass();
        String recoverPageKey = this.f126044g;
        kotlin.jvm.internal.o.g(recoverPageKey, "recoverPageKey");
        qr.d1 d1Var = (qr.d1) bv4.n0.c(qr.d1.class);
        if (d1Var == null) {
            com.tencent.mm.sdk.platformtools.m2.s("Finder.FinderRecoverPageHelper", "ISecRecoveryDataService is null, skip", null);
            return;
        }
        j0Var.f295915a = recoverPageKey;
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderRecoverPageHelper", "start register, recoverPageKey: ".concat(recoverPageKey), null);
        ((so3.y) d1Var).aa(recoverPageKey, 2, j0Var);
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onDestroy() {
        this.f126043f.getClass();
        String recoverPageKey = this.f126044g;
        kotlin.jvm.internal.o.g(recoverPageKey, "recoverPageKey");
        qr.d1 d1Var = (qr.d1) bv4.n0.c(qr.d1.class);
        if (d1Var == null) {
            com.tencent.mm.sdk.platformtools.m2.s("Finder.FinderRecoverPageHelper", "ISecRecoveryDataService is null, skip", null);
        } else {
            com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderRecoverPageHelper", "removeRecoverPage start unregister, recoverPageKey: ".concat(recoverPageKey), null);
            ((so3.y) d1Var).fa(recoverPageKey, 2);
        }
    }
}
