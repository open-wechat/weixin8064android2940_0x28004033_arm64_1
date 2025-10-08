package com.tencent.mm.ui.component;

import android.content.Context;
import android.content.res.Configuration;
import android.os.Bundle;
import android.os.Looper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.c1;
import androidx.lifecycle.l1;
import androidx.lifecycle.n;
import com.tencent.mm.hellhoundlib.fragments.HellAndroidXFragment;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.component.UIComponent;
import com.tencent.mm.ui.component.UIComponentFragment;
import d05.m0;
import d05.n0;
import d05.t;
import d05.v0;
import d05.z;
import di5.l;
import java.lang.reflect.Field;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.internal.o;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b&\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/ui/component/UIComponentFragment;", "Landroidx/fragment/app/Fragment;", "<init>", "()V", "weui-native-android-uic_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes9.dex */
public abstract class UIComponentFragment extends HellAndroidXFragment {

    /* renamed from: m */
    public static final /* synthetic */ int f193366m = 0;

    /* renamed from: d */
    public int f193367d;

    /* renamed from: f */
    public UIComponent f193369f;

    /* renamed from: g */
    public l1 f193370g;

    /* renamed from: h */
    public View f193371h;

    /* renamed from: e */
    public final HashSet f193368e = new HashSet();

    /* renamed from: i */
    public final LinkedList f193372i = new LinkedList();

    private final void P(l1 l1Var, l1 l1Var2, l lVar) throws IllegalAccessException, NoSuchFieldException, SecurityException, IllegalArgumentException {
        if (l1Var == null) {
            return;
        }
        Field declaredField = l1.class.getDeclaredField("a");
        declaredField.setAccessible(true);
        Object obj = declaredField.get(l1Var);
        o.e(obj, "null cannot be cast to non-null type java.util.HashMap<kotlin.Any, kotlin.Any>{ kotlin.collections.TypeAliasesKt.HashMap<kotlin.Any, kotlin.Any> }");
        Object obj2 = declaredField.get(l1Var2);
        o.e(obj2, "null cannot be cast to non-null type java.util.HashMap<kotlin.Any, kotlin.Any>{ kotlin.collections.TypeAliasesKt.HashMap<kotlin.Any, kotlin.Any> }");
        HashMap map = (HashMap) obj2;
        for (Map.Entry entry : ((HashMap) obj).entrySet()) {
            if (((Boolean) lVar.invoke(entry.getValue())).booleanValue()) {
                map.put(entry.getKey(), entry.getValue());
            }
        }
    }

    public c1 N(Class modelClass) {
        o.g(modelClass, "modelClass");
        c1 c1VarA = z.f207384a.b(this).a(modelClass);
        o.f(c1VarA, "get(...)");
        return c1VarA;
    }

    /* renamed from: O */
    public abstract Set getF116373n();

    public final void S() {
        if (getLifecycle().b().compareTo(n.INITIALIZED) > 0) {
            l1 l1Var = this.f193370g;
            l1 viewModel = super.getViewModel();
            o.f(viewModel, "getViewModelStore(...)");
            P(l1Var, viewModel, n0.f207362d);
        }
    }

    public void T() {
        if (!o.b(Thread.currentThread(), Looper.getMainLooper().getThread())) {
            throw new IllegalStateException("Check failed.".toString());
        }
        if (this.f193367d != 1) {
            Runnable runnable = new Runnable() { // from class: d05.l0$$a
                @Override // java.lang.Runnable
                public final void run() {
                    int i16 = UIComponentFragment.f193366m;
                    UIComponentFragment this$0 = this.f207360d;
                    kotlin.jvm.internal.o.g(this$0, "this$0");
                    String str = "[onViewFocused] " + this$0.getClass().getSimpleName() + '@' + this$0.hashCode() + " focusState=" + this$0.f193367d;
                    Object[] objArr = new Object[0];
                    if (t.f207369a != null) {
                        Object[] obj = Arrays.copyOf(objArr, 0);
                        kotlin.jvm.internal.o.g(obj, "obj");
                        m2.j("MicroMsg.UIComponentFragment", str, obj);
                    }
                    Iterator it = this$0.f193368e.iterator();
                    while (it.hasNext()) {
                        ((UIComponent) it.next()).onUserVisibleFocused();
                    }
                }
            };
            if (isResumed()) {
                runnable.run();
            } else {
                Object[] objArr = new Object[0];
                if (t.f207369a != null) {
                    Object[] obj = Arrays.copyOf(objArr, 0);
                    o.g(obj, "obj");
                    m2.s("MicroMsg.UIComponentFragment", "[onUserVisibleFocused] wait to fragment resume.", obj);
                }
                this.f193372i.add(runnable);
            }
            this.f193367d = 1;
        }
    }

    public void U() {
        if (!o.b(Thread.currentThread(), Looper.getMainLooper().getThread())) {
            throw new IllegalStateException("Check failed.".toString());
        }
        if (this.f193367d != 2) {
            String str = "[onViewUnFocused] " + getClass().getSimpleName() + '@' + hashCode();
            Object[] objArr = new Object[0];
            if (t.f207369a != null) {
                Object[] obj = Arrays.copyOf(objArr, objArr.length);
                o.g(obj, "obj");
                m2.j("MicroMsg.UIComponentFragment", str, obj);
            }
            Iterator it = this.f193368e.iterator();
            while (it.hasNext()) {
                ((UIComponent) it.next()).onUserVisibleUnFocused();
            }
            this.f193367d = 2;
        }
    }

    public void V(HashSet set) {
        o.g(set, "set");
        Set f116373n = getF116373n();
        if (f116373n != null) {
            set.addAll(ph5.n0.O0(f116373n));
        }
    }

    public int getLayoutId() {
        UIComponent uIComponent = this.f193369f;
        if (uIComponent != null) {
            return uIComponent.getLayoutId();
        }
        return 0;
    }

    @Override // androidx.fragment.app.Fragment, androidx.lifecycle.m1
    /* renamed from: getViewModelStore */
    public l1 getViewModel() {
        l1 l1Var = this.f193370g;
        if (l1Var != null) {
            return l1Var;
        }
        v0 v0Var = new v0(false, 1, null);
        this.f193370g = v0Var;
        return v0Var;
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle bundle) {
        super.onActivityCreated(bundle);
        String str = "[onActivityCreated] " + getClass().getSimpleName() + '@' + hashCode();
        Object[] objArr = new Object[0];
        if (t.f207369a != null) {
            Object[] obj = Arrays.copyOf(objArr, objArr.length);
            o.g(obj, "obj");
            m2.j("MicroMsg.UIComponentFragment", str, obj);
        }
        HashSet hashSet = this.f193368e;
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
        String str = "[onAttach] " + getClass().getSimpleName() + '@' + hashCode();
        Object[] objArr = new Object[0];
        if (t.f207369a != null) {
            Object[] obj = Arrays.copyOf(objArr, objArr.length);
            o.g(obj, "obj");
            m2.j("MicroMsg.UIComponentFragment", str, obj);
        }
    }

    @Override // androidx.fragment.app.Fragment, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration newConfig) {
        o.g(newConfig, "newConfig");
        super.onConfigurationChanged(newConfig);
        String str = "[onConfigurationChanged] " + getClass().getSimpleName() + '@' + hashCode();
        Object[] objArr = new Object[0];
        if (t.f207369a != null) {
            Object[] obj = Arrays.copyOf(objArr, objArr.length);
            o.g(obj, "obj");
            m2.j("MicroMsg.UIComponentFragment", str, obj);
        }
        Iterator it = this.f193368e.iterator();
        while (it.hasNext()) {
            ((UIComponent) it.next()).onConfigurationChanged(newConfig);
        }
    }

    @Override // com.tencent.mm.hellhoundlib.fragments.HellAndroidXFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) throws IllegalAccessException, NoSuchFieldException, SecurityException, IllegalArgumentException {
        StringBuilder sb6 = new StringBuilder("[onCreate] ");
        sb6.append(getClass().getSimpleName());
        sb6.append('@');
        sb6.append(hashCode());
        sb6.append(" uiComponents=");
        HashSet uiComponents = this.f193368e;
        sb6.append(uiComponents);
        String string = sb6.toString();
        boolean z16 = false;
        Object[] objArr = new Object[0];
        if (t.f207369a != null) {
            Object[] obj = Arrays.copyOf(objArr, objArr.length);
            o.g(obj, "obj");
            m2.j("MicroMsg.UIComponentFragment", string, obj);
        }
        P(super.getViewModel(), getViewModel(), m0.f207361d);
        o.g(uiComponents, "uiComponents");
        HashSet hashSet = new HashSet();
        V(hashSet);
        Iterator it = hashSet.iterator();
        while (it.hasNext()) {
            UIComponent uIComponent = (UIComponent) N((Class) it.next());
            uiComponents.add(uIComponent);
            if (uIComponent.getLayoutId() != 0) {
                this.f193369f = uIComponent;
                if (z16) {
                    throw new RuntimeException("already layout uic[" + this.f193369f + "], no more than one layout uic.");
                }
                z16 = true;
            }
        }
        Iterator it5 = uiComponents.iterator();
        while (it5.hasNext()) {
            ((UIComponent) it5.next()).setArguments(getArguments());
        }
        super.onCreate(bundle);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        o.g(inflater, "inflater");
        View viewInflate = LayoutInflater.from(getContext()).inflate(getLayoutId(), viewGroup, false);
        StringBuilder sb6 = new StringBuilder("[onCreateView] ");
        sb6.append(getClass().getSimpleName());
        sb6.append('@');
        sb6.append(hashCode());
        sb6.append(" uiComponents=");
        HashSet<UIComponent> hashSet = this.f193368e;
        sb6.append(hashSet);
        String string = sb6.toString();
        Object[] objArr = new Object[0];
        if (t.f207369a != null) {
            Object[] obj = Arrays.copyOf(objArr, objArr.length);
            o.g(obj, "obj");
            m2.j("MicroMsg.UIComponentFragment", string, obj);
        }
        for (UIComponent uIComponent : hashSet) {
            o.d(viewInflate);
            uIComponent.setRootView(viewInflate);
        }
        this.f193371h = viewInflate;
        Iterator it = hashSet.iterator();
        while (it.hasNext()) {
            ((UIComponent) it.next()).onCreateBefore(bundle);
        }
        return viewInflate;
    }

    @Override // com.tencent.mm.hellhoundlib.fragments.HellAndroidXFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        HashSet hashSet = this.f193368e;
        Iterator it = hashSet.iterator();
        while (it.hasNext()) {
            ((UIComponent) it.next()).onPreDestroyed();
        }
        super.onDestroyView();
        String str = "[onDestroyView] " + getClass().getSimpleName() + '@' + hashCode();
        Object[] objArr = new Object[0];
        if (t.f207369a != null) {
            Object[] obj = Arrays.copyOf(objArr, objArr.length);
            o.g(obj, "obj");
            m2.j("MicroMsg.UIComponentFragment", str, obj);
        }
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
    public void onPause() {
        super.onPause();
        String str = "[onPause] " + getClass().getSimpleName() + '@' + hashCode();
        Object[] objArr = new Object[0];
        if (t.f207369a != null) {
            Object[] obj = Arrays.copyOf(objArr, objArr.length);
            o.g(obj, "obj");
            m2.j("MicroMsg.UIComponentFragment", str, obj);
        }
        Iterator it = this.f193368e.iterator();
        while (it.hasNext()) {
            ((UIComponent) it.next()).onPause();
        }
    }

    @Override // com.tencent.mm.hellhoundlib.fragments.HellAndroidXFragment, androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        String str = "[onResume] " + getClass().getSimpleName() + '@' + hashCode();
        Object[] objArr = new Object[0];
        if (t.f207369a != null) {
            Object[] obj = Arrays.copyOf(objArr, objArr.length);
            o.g(obj, "obj");
            m2.j("MicroMsg.UIComponentFragment", str, obj);
        }
        Iterator it = this.f193368e.iterator();
        while (it.hasNext()) {
            ((UIComponent) it.next()).onResume();
        }
        LinkedList linkedList = this.f193372i;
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
        Iterator it = this.f193368e.iterator();
        while (it.hasNext()) {
            ((UIComponent) it.next()).onSaveInstanceState(outState);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onStart() {
        super.onStart();
        String str = "[onStart] " + getClass().getSimpleName() + '@' + hashCode();
        Object[] objArr = new Object[0];
        if (t.f207369a != null) {
            Object[] obj = Arrays.copyOf(objArr, objArr.length);
            o.g(obj, "obj");
            m2.j("MicroMsg.UIComponentFragment", str, obj);
        }
        Iterator it = this.f193368e.iterator();
        while (it.hasNext()) {
            ((UIComponent) it.next()).onStart();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onStop() {
        super.onStop();
        String str = "[onStop] " + getClass().getSimpleName() + '@' + hashCode();
        Object[] objArr = new Object[0];
        if (t.f207369a != null) {
            Object[] obj = Arrays.copyOf(objArr, objArr.length);
            o.g(obj, "obj");
            m2.j("MicroMsg.UIComponentFragment", str, obj);
        }
        Iterator it = this.f193368e.iterator();
        while (it.hasNext()) {
            ((UIComponent) it.next()).onStop();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        o.g(view, "view");
        super.onViewCreated(view, bundle);
        String str = "[onViewCreated] " + getClass().getSimpleName() + '@' + hashCode();
        Object[] objArr = new Object[0];
        if (t.f207369a != null) {
            Object[] obj = Arrays.copyOf(objArr, objArr.length);
            o.g(obj, "obj");
            m2.j("MicroMsg.UIComponentFragment", str, obj);
        }
        Iterator it = this.f193368e.iterator();
        while (it.hasNext()) {
            ((UIComponent) it.next()).onViewCreated(view);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewStateRestored(Bundle bundle) {
        super.onViewStateRestored(bundle);
        Iterator it = this.f193368e.iterator();
        while (it.hasNext()) {
            ((UIComponent) it.next()).onRestoreInstanceState(bundle);
        }
    }
}
