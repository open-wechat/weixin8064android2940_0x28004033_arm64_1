package com.tencent.mm.ui.chatting.search.multi.fragment;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentActivity;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.component.UIComponentFragment;
import cz4.d;
import cz4.j;
import cz4.z;
import d05.u;
import ie0.a;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Set;
import je0.c;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import ph5.r0;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/ui/chatting/search/multi/fragment/FTSMultiImageResultFragment;", "Lcom/tencent/mm/ui/component/UIComponentFragment;", "<init>", "()V", "app_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes6.dex */
public final class FTSMultiImageResultFragment extends UIComponentFragment {

    /* renamed from: n */
    public View f190160n;

    @Override // com.tencent.mm.ui.component.UIComponentFragment
    /* renamed from: O */
    public Set getF116373n() {
        return r0.f327433d;
    }

    @Override // com.tencent.mm.ui.component.UIComponentFragment
    public void T() {
        a.a("com/tencent/mm/ui/chatting/search/multi/fragment/FTSMultiImageResultFragment", "com/tencent/mm/ui/component/UIComponentFragment", "onUserVisibleFocused", "()V", this);
        super.T();
        u uVar = u.f207372a;
        FragmentActivity activity = getActivity();
        o.d(activity);
        if (((z) uVar.b(activity).a(z.class)).f207297n) {
            FragmentActivity activity2 = getActivity();
            o.d(activity2);
            int iE3 = ((z) uVar.b(activity2).a(z.class)).E3();
            bz4.a aVar = bz4.a.f18829a;
            FragmentActivity activity3 = getActivity();
            o.d(activity3);
            aVar.f(iE3, iE3, ((z) uVar.b(activity3).a(z.class)).C3());
        }
        a.h(this, "com/tencent/mm/ui/chatting/search/multi/fragment/FTSMultiImageResultFragment", "com/tencent/mm/ui/component/UIComponentFragment", "onUserVisibleFocused", "()V");
    }

    @Override // com.tencent.mm.ui.component.UIComponentFragment
    public void U() {
        a.a("com/tencent/mm/ui/chatting/search/multi/fragment/FTSMultiImageResultFragment", "com/tencent/mm/ui/component/UIComponentFragment", "onUserVisibleUnFocused", "()V", this);
        super.U();
        a.h(this, "com/tencent/mm/ui/chatting/search/multi/fragment/FTSMultiImageResultFragment", "com/tencent/mm/ui/component/UIComponentFragment", "onUserVisibleUnFocused", "()V");
    }

    @Override // com.tencent.mm.ui.component.UIComponentFragment
    public int getLayoutId() {
        return R.layout.bcr;
    }

    @Override // com.tencent.mm.ui.component.UIComponentFragment, androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        View view;
        o.g(inflater, "inflater");
        m2.j("MicroMsg.UIComponentFragment", "onCreateView", null);
        u uVar = u.f207372a;
        FragmentActivity activity = getActivity();
        o.d(activity);
        if (!((z) uVar.b(activity).a(z.class)).G3() && (view = this.f190160n) != null) {
            o.d(view);
            return view;
        }
        m2.j("MicroMsg.UIComponentFragment", "onCreateView >> inflate view", null);
        this.f190160n = super.onCreateView(inflater, viewGroup, bundle);
        FragmentActivity activity2 = getActivity();
        o.d(activity2);
        boolean zG3 = ((z) uVar.b(activity2).a(z.class)).G3();
        m2.j("MicroMsg.UIComponentFragment", "initFirstTime >> " + zG3, null);
        if (zG3) {
            FragmentActivity activity3 = getActivity();
            o.d(activity3);
            z zVar = (z) uVar.b(activity3).a(z.class);
            View view2 = this.f190160n;
            o.d(view2);
            zVar.J3(view2);
        } else {
            FragmentActivity activity4 = getActivity();
            o.d(activity4);
            j jVar = (j) uVar.b(activity4).a(j.class);
            View view3 = this.f190160n;
            o.d(view3);
            jVar.getClass();
            m2.j("MicroMsg.FTSMultiImageQueryOpenUIC", "showOpenItemView", null);
            jVar.f207153e = view3.findViewById(R.id.gg5);
            View viewFindViewById = view3.findViewById(R.id.gfw);
            jVar.f207152d = viewFindViewById;
            if (viewFindViewById != null) {
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = c.f279565a;
                arrayList.add(0);
                Collections.reverse(arrayList);
                a.d(viewFindViewById, arrayList.toArray(), "com/tencent/mm/ui/chatting/search/multi/uic/FTSMultiImageQueryOpenUIC", "showOpenItemView", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                viewFindViewById.setVisibility(((Integer) arrayList.get(0)).intValue());
                a.f(viewFindViewById, "com/tencent/mm/ui/chatting/search/multi/uic/FTSMultiImageQueryOpenUIC", "showOpenItemView", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
            jVar.f207154f = view3;
            View view4 = jVar.f207153e;
            if (view4 != null) {
                view4.setOnClickListener(new d(jVar));
            }
        }
        View view5 = this.f190160n;
        o.d(view5);
        return view5;
    }
}
