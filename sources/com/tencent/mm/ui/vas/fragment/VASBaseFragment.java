package com.tencent.mm.ui.vas.fragment;

import android.content.Context;
import android.content.res.Configuration;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.c1;
import androidx.lifecycle.l1;
import com.tencent.mm.hellhoundlib.fragments.HellAndroidXFragment;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.component.UIComponent;
import d05.v0;
import d05.z;
import java.lang.reflect.Field;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import ph5.n0;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b&\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/ui/vas/fragment/VASBaseFragment;", "Landroidx/fragment/app/Fragment;", "<init>", "()V", "libmmui_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes9.dex */
public abstract class VASBaseFragment extends HellAndroidXFragment {

    /* renamed from: e */
    public int f197752e;

    /* renamed from: g */
    public UIComponent f197754g;

    /* renamed from: h */
    public l1 f197755h;

    /* renamed from: i */
    public View f197756i;

    /* renamed from: m */
    public boolean f197757m;

    /* renamed from: d */
    public final String f197751d = "MicroMsg.VAS.VASBaseFragment@" + hashCode();

    /* renamed from: f */
    public final HashSet f197753f = new HashSet();

    /* renamed from: n */
    public final LinkedList f197758n = new LinkedList();

    public c1 N(Class modelClass) {
        o.g(modelClass, "modelClass");
        c1 c1VarA = z.f207384a.b(this).a(modelClass);
        o.f(c1VarA, "get(...)");
        return c1VarA;
    }

    /* renamed from: O, reason: from getter */
    public String getF197739o() {
        return this.f197751d;
    }

    public abstract Set P();

    public void S(HashSet set) {
        o.g(set, "set");
        Set setP = P();
        if (setP != null) {
            set.addAll(n0.O0(setP));
        }
    }

    public void c(int i16, int i17) {
        getF197739o();
    }

    public int getLayoutId() {
        UIComponent uIComponent = this.f197754g;
        if (uIComponent != null) {
            return uIComponent.getLayoutId();
        }
        return 0;
    }

    @Override // androidx.fragment.app.Fragment, androidx.lifecycle.m1
    /* renamed from: getViewModelStore */
    public l1 getViewModel() {
        l1 l1Var = this.f197755h;
        if (l1Var != null) {
            return l1Var;
        }
        v0 v0Var = new v0(false, 1, null);
        this.f197755h = v0Var;
        return v0Var;
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle bundle) {
        super.onActivityCreated(bundle);
        m2.j(getF197739o(), "[onActivityCreated] " + getClass().getSimpleName() + '@' + hashCode(), null);
        if (this.f197757m) {
            return;
        }
        this.f197757m = true;
        HashSet hashSet = this.f197753f;
        Iterator it = hashSet.iterator();
        while (it.hasNext()) {
            ((UIComponent) it.next()).onCreate(bundle);
        }
        Iterator it5 = hashSet.iterator();
        while (it5.hasNext()) {
            ((UIComponent) it5.next()).onCreateAfter(bundle);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onAttach(Context context) {
        o.g(context, "context");
        super.onAttach(context);
        m2.j(getF197739o(), "[onAttach] " + getClass().getSimpleName() + '@' + hashCode(), null);
        l1 viewModel = super.getViewModel();
        l1 viewModel2 = getViewModel();
        if (viewModel != null) {
            Field declaredField = l1.class.getDeclaredField("a");
            declaredField.setAccessible(true);
            Object obj = declaredField.get(viewModel);
            o.e(obj, "null cannot be cast to non-null type java.util.HashMap<kotlin.Any, kotlin.Any>{ kotlin.collections.TypeAliasesKt.HashMap<kotlin.Any, kotlin.Any> }");
            Object obj2 = declaredField.get(viewModel2);
            o.e(obj2, "null cannot be cast to non-null type java.util.HashMap<kotlin.Any, kotlin.Any>{ kotlin.collections.TypeAliasesKt.HashMap<kotlin.Any, kotlin.Any> }");
            HashMap map = (HashMap) obj2;
            for (Map.Entry entry : ((HashMap) obj).entrySet()) {
                Object it = entry.getValue();
                o.g(it, "it");
                if (Boolean.TRUE.booleanValue()) {
                    map.put(entry.getKey(), entry.getValue());
                }
            }
        }
        HashSet uiComponents = this.f197753f;
        o.g(uiComponents, "uiComponents");
        HashSet hashSet = new HashSet();
        S(hashSet);
        Iterator it5 = hashSet.iterator();
        boolean z16 = false;
        while (it5.hasNext()) {
            UIComponent uIComponent = (UIComponent) N((Class) it5.next());
            uiComponents.add(uIComponent);
            if (uIComponent.getLayoutId() != 0) {
                this.f197754g = uIComponent;
                if (z16) {
                    throw new RuntimeException("already layout uic[" + this.f197754g + "], no more than one layout uic.");
                }
                z16 = true;
            }
        }
        Iterator it6 = uiComponents.iterator();
        while (it6.hasNext()) {
            ((UIComponent) it6.next()).setArguments(getArguments());
        }
    }

    @Override // androidx.fragment.app.Fragment, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration newConfig) {
        o.g(newConfig, "newConfig");
        super.onConfigurationChanged(newConfig);
        m2.j(getF197739o(), "[onConfigurationChanged] " + getClass().getSimpleName() + '@' + hashCode(), null);
        Iterator it = this.f197753f.iterator();
        while (it.hasNext()) {
            ((UIComponent) it.next()).onConfigurationChanged(newConfig);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        o.g(inflater, "inflater");
        View viewInflate = LayoutInflater.from(getContext()).inflate(getLayoutId(), viewGroup, false);
        String f197751d = getF197739o();
        StringBuilder sb6 = new StringBuilder("[onCreateView] ");
        sb6.append(getClass().getSimpleName());
        sb6.append('@');
        sb6.append(hashCode());
        sb6.append(" uiComponents=");
        HashSet<UIComponent> hashSet = this.f197753f;
        sb6.append(hashSet);
        m2.j(f197751d, sb6.toString(), null);
        for (UIComponent uIComponent : hashSet) {
            o.d(viewInflate);
            uIComponent.setRootView(viewInflate);
        }
        this.f197756i = viewInflate;
        Iterator it = hashSet.iterator();
        while (it.hasNext()) {
            ((UIComponent) it.next()).onCreateBefore(bundle);
        }
        return viewInflate;
    }

    @Override // com.tencent.mm.hellhoundlib.fragments.HellAndroidXFragment, androidx.fragment.app.Fragment
    public void onDestroy() {
        if (this.f197756i == null) {
            getF197739o();
            hashCode();
            super.onDestroy();
            return;
        }
        HashSet hashSet = this.f197753f;
        Iterator it = hashSet.iterator();
        while (it.hasNext()) {
            ((UIComponent) it.next()).onPreDestroyed();
        }
        super.onDestroy();
        m2.j(getF197739o(), "[onDestroy] " + getClass().getSimpleName() + '@' + hashCode(), null);
        Iterator it5 = hashSet.iterator();
        while (it5.hasNext()) {
            ((UIComponent) it5.next()).onDestroy();
        }
        Iterator it6 = hashSet.iterator();
        while (it6.hasNext()) {
            ((UIComponent) it6.next()).onPostDestroyed();
        }
    }

    @Override // com.tencent.mm.hellhoundlib.fragments.HellAndroidXFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
    }

    @Override // com.tencent.mm.hellhoundlib.fragments.HellAndroidXFragment, androidx.fragment.app.Fragment
    public void onPause() {
        super.onPause();
        m2.j(getF197739o(), "[onPause] " + getClass().getSimpleName() + '@' + hashCode(), null);
        Iterator it = this.f197753f.iterator();
        while (it.hasNext()) {
            ((UIComponent) it.next()).onPause();
        }
    }

    @Override // com.tencent.mm.hellhoundlib.fragments.HellAndroidXFragment, androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        m2.j(getF197739o(), "[onResume] " + getClass().getSimpleName() + '@' + hashCode(), null);
        Iterator it = this.f197753f.iterator();
        while (it.hasNext()) {
            ((UIComponent) it.next()).onResume();
        }
        LinkedList linkedList = this.f197758n;
        Iterator it5 = linkedList.iterator();
        while (it5.hasNext()) {
            ((Runnable) it5.next()).run();
        }
        linkedList.clear();
    }

    @Override // androidx.fragment.app.Fragment
    public void onSaveInstanceState(Bundle outState) {
        o.g(outState, "outState");
        super.onSaveInstanceState(outState);
        Iterator it = this.f197753f.iterator();
        while (it.hasNext()) {
            ((UIComponent) it.next()).onSaveInstanceState(outState);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onStart() {
        super.onStart();
        m2.j(getF197739o(), "[onStart] " + getClass().getSimpleName() + '@' + hashCode(), null);
        Iterator it = this.f197753f.iterator();
        while (it.hasNext()) {
            ((UIComponent) it.next()).onStart();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onStop() {
        super.onStop();
        m2.j(getF197739o(), "[onStop] " + getClass().getSimpleName() + '@' + hashCode(), null);
        Iterator it = this.f197753f.iterator();
        while (it.hasNext()) {
            ((UIComponent) it.next()).onStop();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        o.g(view, "view");
        super.onViewCreated(view, bundle);
        m2.j(getF197739o(), "[onViewCreated] " + getClass().getSimpleName() + '@' + hashCode(), null);
        Iterator it = this.f197753f.iterator();
        while (it.hasNext()) {
            ((UIComponent) it.next()).onViewCreated(view);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewStateRestored(Bundle bundle) {
        super.onViewStateRestored(bundle);
        Iterator it = this.f197753f.iterator();
        while (it.hasNext()) {
            ((UIComponent) it.next()).onRestoreInstanceState(bundle);
        }
    }
}
