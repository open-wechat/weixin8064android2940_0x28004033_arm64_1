package com.tencent.mm.chatting;

import android.os.Bundle;
import android.os.SystemClock;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.c1;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.ui.component.UIComponentFragment;
import com.tencent.mm.view.RefreshLoadMoreLayout;
import d05.z;
import ht4.f0;
import ht4.q0;
import ie0.a;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import je0.c;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import oh5.g;
import oh5.h;
import oh5.n;
import ph5.r0;
import wm.b;
import wm.d;
import wm.e;
import wm.f;
import wm.i;
import wm.u;

@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b&\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\u00020\u0003:\u0002\u0006\u0007B\u0007\u00a2\u0006\u0004\b\u0004\u0010\u0005\u00a8\u0006\b"}, d2 = {"Lcom/tencent/mm/chatting/BasePrivateMsgConvListFragment;", "Lht4/f0;", "CONVERSATION", "Lcom/tencent/mm/ui/component/UIComponentFragment;", "<init>", "()V", "wm/a", "wm/b", "common-lib_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes9.dex */
public abstract class BasePrivateMsgConvListFragment<CONVERSATION extends f0> extends UIComponentFragment {

    /* renamed from: v */
    public static final /* synthetic */ int f61658v = 0;

    /* renamed from: n */
    public b f61659n;

    /* renamed from: o */
    public final g f61660o = h.a(new wm.g(this));

    /* renamed from: p */
    public final g f61661p = h.a(new f(this));

    /* renamed from: q */
    public final g f61662q = h.a(new e(this));

    /* renamed from: r */
    public final g f61663r = h.a(new wm.h(this));

    /* renamed from: s */
    public final g f61664s = h.a(new d(this));

    /* renamed from: t */
    public long f61665t;

    /* renamed from: u */
    public u f61666u;

    @Override // com.tencent.mm.ui.component.UIComponentFragment
    /* renamed from: O */
    public Set getF116373n() {
        return r0.f327433d;
    }

    @Override // com.tencent.mm.ui.component.UIComponentFragment
    public void T() {
        a.a("com/tencent/mm/chatting/BasePrivateMsgConvListFragment", "com/tencent/mm/ui/component/UIComponentFragment", "onUserVisibleFocused", "()V", this);
        super.T();
        a.h(this, "com/tencent/mm/chatting/BasePrivateMsgConvListFragment", "com/tencent/mm/ui/component/UIComponentFragment", "onUserVisibleFocused", "()V");
    }

    @Override // com.tencent.mm.ui.component.UIComponentFragment
    public void U() {
        a.a("com/tencent/mm/chatting/BasePrivateMsgConvListFragment", "com/tencent/mm/ui/component/UIComponentFragment", "onUserVisibleUnFocused", "()V", this);
        super.U();
        a.h(this, "com/tencent/mm/chatting/BasePrivateMsgConvListFragment", "com/tencent/mm/ui/component/UIComponentFragment", "onUserVisibleUnFocused", "()V");
    }

    public void W() {
    }

    public final void X() {
        int itemCount = b0().getItemCount();
        g gVar = this.f61662q;
        if (itemCount == 0) {
            View view = (View) ((n) gVar).getValue();
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = c.f279565a;
            arrayList.add(0);
            Collections.reverse(arrayList);
            a.d(view, arrayList.toArray(), "com/tencent/mm/chatting/BasePrivateMsgConvListFragment", "checkEmpty", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            a.f(view, "com/tencent/mm/chatting/BasePrivateMsgConvListFragment", "checkEmpty", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            c0().setVisibility(8);
            return;
        }
        View view2 = (View) ((n) gVar).getValue();
        ArrayList arrayList2 = new ArrayList();
        ThreadLocal threadLocal2 = c.f279565a;
        arrayList2.add(8);
        Collections.reverse(arrayList2);
        a.d(view2, arrayList2.toArray(), "com/tencent/mm/chatting/BasePrivateMsgConvListFragment", "checkEmpty", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
        a.f(view2, "com/tencent/mm/chatting/BasePrivateMsgConvListFragment", "checkEmpty", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        c0().setVisibility(0);
    }

    public abstract wm.a Y();

    public abstract List Z();

    public final wm.a b0() {
        return (wm.a) ((n) this.f61664s).getValue();
    }

    public final RefreshLoadMoreLayout c0() {
        return (RefreshLoadMoreLayout) ((n) this.f61663r).getValue();
    }

    public abstract b d0();

    public final b e0() {
        b bVar = this.f61659n;
        if (bVar != null) {
            return bVar;
        }
        o.o("dataSource");
        throw null;
    }

    public abstract View f0();

    public int h0() {
        return 0;
    }

    public abstract View j0();

    public u k0() {
        FragmentActivity activity = getActivity();
        o.d(activity);
        z zVar = z.f207384a;
        if (!(activity instanceof AppCompatActivity)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        c1 c1VarA = zVar.a((AppCompatActivity) activity).a(u.class);
        o.f(c1VarA, "get(...)");
        return (u) c1VarA;
    }

    public abstract RecyclerView l0();

    public abstract RefreshLoadMoreLayout n0();

    public void o0(long j16) {
    }

    @Override // com.tencent.mm.ui.component.UIComponentFragment, androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle bundle) {
        super.onActivityCreated(bundle);
    }

    @Override // com.tencent.mm.hellhoundlib.fragments.HellAndroidXFragment, androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        e0().c().remove(b0());
        Iterator it = Z().iterator();
        while (it.hasNext()) {
            ((q0) it.next()).remove(b0());
        }
    }

    @Override // com.tencent.mm.ui.component.UIComponentFragment, com.tencent.mm.hellhoundlib.fragments.HellAndroidXFragment, androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        X();
    }

    @Override // com.tencent.mm.ui.component.UIComponentFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        o.g(view, "view");
        super.onViewCreated(view, bundle);
        this.f61665t = SystemClock.uptimeMillis();
        u uVarK0 = k0();
        o.g(uVarK0, "<set-?>");
        this.f61666u = uVarK0;
        RecyclerView recyclerView = (RecyclerView) ((n) this.f61660o).getValue();
        recyclerView.setLayoutManager(new LinearLayoutManager(recyclerView.getContext()));
        recyclerView.setAdapter(b0());
        b bVarD0 = d0();
        o.g(bVarD0, "<set-?>");
        this.f61659n = bVarD0;
        e0().c().add(b0());
        Iterator it = Z().iterator();
        while (it.hasNext()) {
            ((q0) it.next()).add(b0());
        }
        c0().setActionCallback(new i(this));
        g gVar = this.f61661p;
        View view2 = (View) ((n) gVar).getValue();
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = c.f279565a;
        arrayList.add(0);
        Collections.reverse(arrayList);
        a.d(view2, arrayList.toArray(), "com/tencent/mm/chatting/BasePrivateMsgConvListFragment", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view2.setVisibility(((Integer) arrayList.get(0)).intValue());
        a.f(view2, "com/tencent/mm/chatting/BasePrivateMsgConvListFragment", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        List listB = e0().b();
        b0().w(true, listB);
        W();
        if (h0() > listB.size()) {
            c0().setEnableLoadMore(false);
        }
        o0(SystemClock.uptimeMillis() - this.f61665t);
        View view3 = (View) ((n) gVar).getValue();
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(8);
        Collections.reverse(arrayList2);
        a.d(view3, arrayList2.toArray(), "com/tencent/mm/chatting/BasePrivateMsgConvListFragment", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view3.setVisibility(((Integer) arrayList2.get(0)).intValue());
        a.f(view3, "com/tencent/mm/chatting/BasePrivateMsgConvListFragment", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        X();
    }
}
