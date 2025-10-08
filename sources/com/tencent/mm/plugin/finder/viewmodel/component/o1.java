package com.tencent.mm.plugin.finder.viewmodel.component;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.autogen.events.ActivityToggleAnimEndEvent;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.ui.component.UIComponent;
import com.tencent.mm.view.RefreshLoadMoreLayout;
import com.tencent.mm.view.recyclerview.WxRecyclerAdapter;
import kotlin.Result;
import kotlin.ResultKt;

/* loaded from: classes2.dex */
public final class o1 extends UIComponent {

    /* renamed from: d */
    public final oh5.g f127241d;

    /* renamed from: e */
    public boolean f127242e;

    /* renamed from: f */
    public boolean f127243f;

    /* renamed from: g */
    public boolean f127244g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o1(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
        this.f127241d = oh5.h.a(new m1(activity));
        this.f127242e = B3();
    }

    public final boolean B3() {
        return ((Boolean) this.f127241d.getValue()).booleanValue();
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onBeforeFinish(Intent intent) {
        ((dz0.w8) ((y00.v0) bv4.n0.c(y00.v0.class))).aa(getActivity());
        super.onBeforeFinish(intent);
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onCreateAfter(Bundle bundle) {
        final AppCompatActivity activity = getActivity();
        new IListener<ActivityToggleAnimEndEvent>(activity) { // from class: com.tencent.mm.plugin.finder.viewmodel.component.FinderActivityToggleAnimUIC$onCreateAfter$1
            {
                this.__eventId = 2063121603;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                RefreshLoadMoreLayout refreshLoadMoreLayoutH;
                ActivityToggleAnimEndEvent event = (ActivityToggleAnimEndEvent) iEvent;
                kotlin.jvm.internal.o.g(event, "event");
                o1 o1Var = this.f125445d;
                if (o1Var.getActivity().hashCode() == event.f51313g.f212876a) {
                    com.tencent.mm.sdk.platformtools.m2.j("Finder.ActivityToggleAnimUIC", "ActivityToggleAnimEndEvent: notify resize banner and adjust seekbar", null);
                    ((pp2.f5) bv4.n0.c(pp2.f5.class)).getClass();
                    View rootView = o1Var.getRootView();
                    ViewGroup viewGroup = rootView instanceof ViewGroup ? (ViewGroup) rootView : null;
                    if (viewGroup != null && (refreshLoadMoreLayoutH = j42.a1.h(viewGroup)) != null) {
                        androidx.recyclerview.widget.c2 adapter = refreshLoadMoreLayoutH.getRecyclerView().getAdapter();
                        WxRecyclerAdapter wxRecyclerAdapter = adapter instanceof WxRecyclerAdapter ? (WxRecyclerAdapter) adapter : null;
                        if (wxRecyclerAdapter != null && wxRecyclerAdapter.getItemCount() > 0) {
                            wxRecyclerAdapter.notifyItemRangeChanged(0, wxRecyclerAdapter.getItemCount(), new oh5.l(30, 1));
                        }
                    }
                }
                return false;
            }
        }.alive();
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public boolean onInterceptFinish() {
        Object objM311constructorimpl;
        if (!this.f127244g && !this.f127243f && this.f127242e) {
            try {
                Result.Companion companion = Result.INSTANCE;
                ((dz0.w8) ((y00.v0) bv4.n0.c(y00.v0.class))).aa(getActivity());
                z22.x.f(getActivity(), 0L, new n1(this), 1, null);
                objM311constructorimpl = Result.m311constructorimpl(oh5.f0.f319900a);
            } catch (Throwable th6) {
                Result.Companion companion2 = Result.INSTANCE;
                objM311constructorimpl = Result.m311constructorimpl(ResultKt.createFailure(th6));
            }
            Throwable thM314exceptionOrNullimpl = Result.m314exceptionOrNullimpl(objM311constructorimpl);
            if (thM314exceptionOrNullimpl != null) {
                com.tencent.mm.sdk.platformtools.m2.o("Finder.ActivityToggleAnimUIC", "", thM314exceptionOrNullimpl);
                this.f127242e = false;
                getActivity().finish();
            }
        }
        return (this.f127244g || this.f127243f || !this.f127242e) ? false : true;
    }
}
