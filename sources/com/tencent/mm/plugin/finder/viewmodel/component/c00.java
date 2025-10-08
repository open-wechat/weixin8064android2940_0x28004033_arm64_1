package com.tencent.mm.plugin.finder.viewmodel.component;

import android.os.Bundle;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.FinderContinueWatchEvent;
import com.tencent.mm.plugin.finder.view.SpringBackLayout;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.ui.component.UIComponent;
import com.tencent.mm.view.recyclerview.WxRecyclerAdapter;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes.dex */
public class c00 extends UIComponent {

    /* renamed from: d, reason: collision with root package name */
    public IListener f125914d;

    /* renamed from: e, reason: collision with root package name */
    public RecyclerView f125915e;

    /* renamed from: f, reason: collision with root package name */
    public View f125916f;

    /* renamed from: g, reason: collision with root package name */
    public final ArrayList f125917g;

    /* renamed from: h, reason: collision with root package name */
    public WxRecyclerAdapter f125918h;

    /* renamed from: i, reason: collision with root package name */
    public int f125919i;

    /* renamed from: m, reason: collision with root package name */
    public com.tencent.mm.protobuf.g f125920m;

    /* renamed from: n, reason: collision with root package name */
    public String f125921n;

    /* renamed from: o, reason: collision with root package name */
    public int f125922o;

    /* renamed from: p, reason: collision with root package name */
    public boolean f125923p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c00(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
        this.f125917g = new ArrayList();
        this.f125921n = "";
    }

    public final void B3() {
        if ((!this.f125917g.isEmpty()) && this.f125922o == 1) {
            RecyclerView recyclerView = this.f125915e;
            if (recyclerView != null) {
                recyclerView.setVisibility(0);
            }
            View view = this.f125916f;
            if (view == null) {
                return;
            }
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(0);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/viewmodel/component/FinderSelfContinueWatchUIC", "updateList", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/finder/viewmodel/component/FinderSelfContinueWatchUIC", "updateList", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            return;
        }
        RecyclerView recyclerView2 = this.f125915e;
        if (recyclerView2 != null) {
            recyclerView2.setVisibility(8);
        }
        View view2 = this.f125916f;
        if (view2 == null) {
            return;
        }
        ArrayList arrayList2 = new ArrayList();
        ThreadLocal threadLocal2 = je0.c.f279565a;
        arrayList2.add(8);
        Collections.reverse(arrayList2);
        ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/finder/viewmodel/component/FinderSelfContinueWatchUIC", "updateList", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(view2, "com/tencent/mm/plugin/finder/viewmodel/component/FinderSelfContinueWatchUIC", "updateList", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }

    /* JADX WARN: Type inference failed for: r4v11, types: [com.tencent.mm.plugin.finder.viewmodel.component.FinderSelfContinueWatchUIC$onCreate$2] */
    @Override // com.tencent.mm.ui.component.UIComponent
    public void onCreate(Bundle bundle) {
        this.f125922o = rg0.j1.u().d().r(com.tencent.mm.storage.y2.USERINFO_ACCOUNT_SELF_CONTINUE_WATCH_INT_SYNC, 0);
        this.f125916f = findViewById(R.id.tuu);
        this.f125915e = (RecyclerView) findViewById(R.id.sop);
        new oz().b(this.f125915e);
        RecyclerView recyclerView = this.f125915e;
        if (recyclerView != null) {
            recyclerView.setLayoutManager(new LinearLayoutManager(getContext(), 0, false));
        }
        sz szVar = new sz(new c75.s() { // from class: com.tencent.mm.plugin.finder.viewmodel.component.FinderSelfContinueWatchUIC$onCreate$2
            @Override // c75.s
            public c75.r getItemConvert(int type) {
                return new rz(this.this$0);
            }
        }, this.f125917g);
        this.f125918h = szVar;
        RecyclerView recyclerView2 = this.f125915e;
        if (recyclerView2 != null) {
            recyclerView2.setAdapter(szVar);
        }
        SpringBackLayout springBackLayout = (SpringBackLayout) findViewById(R.id.soq);
        if (springBackLayout != null) {
            springBackLayout.setMoveToEdgeCallback(new uz(springBackLayout, this));
        }
        final AppCompatActivity activity = getActivity();
        IListener<FinderContinueWatchEvent> iListener = new IListener<FinderContinueWatchEvent>(activity) { // from class: com.tencent.mm.plugin.finder.viewmodel.component.FinderSelfContinueWatchUIC$onCreate$4
            {
                this.__eventId = 785522696;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                FinderContinueWatchEvent event = (FinderContinueWatchEvent) iEvent;
                kotlin.jvm.internal.o.g(event, "event");
                ah0.v.V(new vz(event, this.f125623d));
                return true;
            }
        };
        this.f125914d = iListener;
        iListener.alive();
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onDestroy() {
        IListener iListener = this.f125914d;
        if (iListener != null) {
            iListener.dead();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c00(Fragment fragment) {
        super(fragment);
        kotlin.jvm.internal.o.g(fragment, "fragment");
        this.f125917g = new ArrayList();
        this.f125921n = "";
    }
}
