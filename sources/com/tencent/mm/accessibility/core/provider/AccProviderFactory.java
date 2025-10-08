package com.tencent.mm.accessibility.core.provider;

import ah0.v;
import android.os.Bundle;
import android.view.MotionEvent;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import androidx.appcompat.app.AppCompatActivity;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.accessibility.base.ConstantsAccessibility;
import com.tencent.mm.accessibility.base.MMBaseAccessibilityConfig;
import com.tencent.mm.accessibility.base.MapExpandKt;
import com.tencent.mm.accessibility.base.ViewTag;
import com.tencent.mm.accessibility.core.ViewTagManager;
import com.tencent.mm.accessibility.core.area.AreaProvider;
import com.tencent.mm.accessibility.uitl.AccNodeUtil;
import com.tencent.mm.accessibility.uitl.AccUtil;
import com.tencent.mm.accessibility.uitl.IdUtil;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x3;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.tinker.loader.hotplug.EnvConsts;
import di5.a;
import di5.l;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import kotlin.jvm.internal.q;
import oh5.f0;
import org.chromium.base.BaseSwitches;
import ph5.z;
import wt4.e;
import wt4.i;

@Metadata(d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0005\b\u00c7\u0002\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b/\u00100J\u000e\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0002J\u0010\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0005H\u0002J\u0010\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\u0005H\u0002J\u001e\u0010\u000e\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u00052\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00070\fH\u0002J\u000e\u0010\u000f\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0005J\u000e\u0010\u0010\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0005J\u0016\u0010\u0015\u001a\u00020\u00072\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u0013J\u000e\u0010\u0016\u001a\u00020\u00072\u0006\u0010\u0012\u001a\u00020\u0011J\u0016\u0010\u0019\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u00052\u0006\u0010\u0018\u001a\u00020\u0017J\u000e\u0010\u001a\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0005J \u0010\u001f\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u00052\u0006\u0010\u001c\u001a\u00020\u001b2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001dJ\u0016\u0010\"\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u00052\u0006\u0010!\u001a\u00020 J\u0016\u0010$\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u00052\u0006\u0010!\u001a\u00020#J\u001a\u0010'\u001a\u00020\n2\b\u0010%\u001a\u0004\u0018\u00010\u00052\b\u0010&\u001a\u0004\u0018\u00010#R\u0014\u0010)\u001a\u00020(8\u0002X\u0082T\u00a2\u0006\u0006\n\u0004\b)\u0010*R\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\b\u0004\u0010+R\u0014\u0010-\u001a\u00020,8\u0002X\u0082T\u00a2\u0006\u0006\n\u0004\b-\u0010.\u00a8\u00061"}, d2 = {"Lcom/tencent/mm/accessibility/core/provider/AccProviderFactory;", "", "", "Lcom/tencent/mm/accessibility/core/provider/Provider;", "providers", "Landroid/view/View;", "root", "Loh5/f0;", "dealTagSync", "view", "", "needDelegateTouch", "Lkotlin/Function0;", "runnable", "runInProtect", "onInflateRootAsync", "onMockInflate", "Landroidx/appcompat/app/AppCompatActivity;", EnvConsts.ACTIVITY_MANAGER_SRVNAME, "Lcom/tencent/mm/accessibility/base/MMBaseAccessibilityConfig;", "config", "bindConfig", "unbindConfig", "Landroid/view/accessibility/AccessibilityNodeInfo;", "nodeInfo", "dispatchNodeInfo", "dispatchViewInflate", "", "action", "Landroid/os/Bundle;", "args", "dispatchOnAction", "Landroid/view/accessibility/AccessibilityEvent;", "event", "dispatchAccEvent", "Landroid/view/MotionEvent;", "dispatchOnTouchEvent", BaseSwitches.V, "motionEvent", "onInterceptTouchEvent", "", "TAG", "Ljava/lang/String;", "Ljava/util/List;", "", "MOCK_INFLATE_DELAY", "J", "<init>", "()V", "plugin-autoaccessibility_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes6.dex */
public final class AccProviderFactory {
    public static final int $stable;
    public static final AccProviderFactory INSTANCE = new AccProviderFactory();
    private static final long MOCK_INFLATE_DELAY = 200;
    private static final String TAG = "MicroMsg.Acc.AccProviderFactory";
    private static final List<Provider> providers;

    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n\u00a2\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroid/view/View;", "it", "Loh5/f0;", "invoke", "(Landroid/view/View;)V", "<anonymous>"}, k = 3, mv = {1, 9, 0})
    /* renamed from: com.tencent.mm.accessibility.core.provider.AccProviderFactory$dealTagSync$1, reason: invalid class name */
    public static final class AnonymousClass1 extends q implements l {
        public static final AnonymousClass1 INSTANCE = new AnonymousClass1();

        public AnonymousClass1() {
            super(1);
        }

        @Override // di5.l
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((View) obj);
            return f0.f319900a;
        }

        public final void invoke(View it) {
            o.g(it, "it");
            it.setTag(R.id.nwb, new ViewTag());
        }
    }

    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n\u00a2\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Loh5/f0;", "invoke", "()V", "<anonymous>"}, k = 3, mv = {1, 9, 0})
    /* renamed from: com.tencent.mm.accessibility.core.provider.AccProviderFactory$dispatchAccEvent$1, reason: invalid class name and case insensitive filesystem */
    public static final class C01141 extends q implements a {
        final /* synthetic */ AccessibilityEvent $event;
        final /* synthetic */ View $view;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C01141(View view, AccessibilityEvent accessibilityEvent) {
            super(0);
            this.$view = view;
            this.$event = accessibilityEvent;
        }

        @Override // di5.a
        public /* bridge */ /* synthetic */ Object invoke() {
            m52invoke();
            return f0.f319900a;
        }

        /* renamed from: invoke, reason: collision with other method in class */
        public final void m52invoke() {
            List<Provider> list = AccProviderFactory.providers;
            View view = this.$view;
            AccessibilityEvent accessibilityEvent = this.$event;
            for (Provider provider : list) {
                if ((provider.getAuthority() & 4) == 4) {
                    provider.dealAccEvent(view, accessibilityEvent);
                }
            }
        }
    }

    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n\u00a2\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Loh5/f0;", "invoke", "()V", "<anonymous>"}, k = 3, mv = {1, 9, 0})
    /* renamed from: com.tencent.mm.accessibility.core.provider.AccProviderFactory$dispatchNodeInfo$1, reason: invalid class name and case insensitive filesystem */
    public static final class C01151 extends q implements a {
        final /* synthetic */ AccessibilityNodeInfo $nodeInfo;
        final /* synthetic */ View $view;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C01151(View view, AccessibilityNodeInfo accessibilityNodeInfo) {
            super(0);
            this.$view = view;
            this.$nodeInfo = accessibilityNodeInfo;
        }

        @Override // di5.a
        public /* bridge */ /* synthetic */ Object invoke() {
            m53invoke();
            return f0.f319900a;
        }

        /* renamed from: invoke, reason: collision with other method in class */
        public final void m53invoke() {
            List<Provider> list = AccProviderFactory.providers;
            View view = this.$view;
            AccessibilityNodeInfo accessibilityNodeInfo = this.$nodeInfo;
            for (Provider provider : list) {
                if ((provider.getAuthority() & 1) == 1) {
                    provider.dealNodeInfo(view, accessibilityNodeInfo);
                }
            }
        }
    }

    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n\u00a2\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Loh5/f0;", "invoke", "()V", "<anonymous>"}, k = 3, mv = {1, 9, 0})
    /* renamed from: com.tencent.mm.accessibility.core.provider.AccProviderFactory$dispatchOnAction$1, reason: invalid class name and case insensitive filesystem */
    public static final class C01161 extends q implements a {
        final /* synthetic */ int $action;
        final /* synthetic */ Bundle $args;
        final /* synthetic */ View $view;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C01161(View view, int i16, Bundle bundle) {
            super(0);
            this.$view = view;
            this.$action = i16;
            this.$args = bundle;
        }

        @Override // di5.a
        public /* bridge */ /* synthetic */ Object invoke() {
            m54invoke();
            return f0.f319900a;
        }

        /* renamed from: invoke, reason: collision with other method in class */
        public final void m54invoke() {
            List<Provider> list = AccProviderFactory.providers;
            View view = this.$view;
            int i16 = this.$action;
            Bundle bundle = this.$args;
            for (Provider provider : list) {
                if ((provider.getAuthority() & 8) == 8) {
                    provider.dealOnAction(view, i16, bundle);
                }
            }
        }
    }

    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n\u00a2\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Loh5/f0;", "invoke", "()V", "<anonymous>"}, k = 3, mv = {1, 9, 0})
    /* renamed from: com.tencent.mm.accessibility.core.provider.AccProviderFactory$dispatchOnTouchEvent$1, reason: invalid class name and case insensitive filesystem */
    public static final class C01171 extends q implements a {
        final /* synthetic */ MotionEvent $event;
        final /* synthetic */ View $view;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C01171(View view, MotionEvent motionEvent) {
            super(0);
            this.$view = view;
            this.$event = motionEvent;
        }

        @Override // di5.a
        public /* bridge */ /* synthetic */ Object invoke() {
            m55invoke();
            return f0.f319900a;
        }

        /* renamed from: invoke, reason: collision with other method in class */
        public final void m55invoke() {
            List<Provider> list = AccProviderFactory.providers;
            View view = this.$view;
            MotionEvent motionEvent = this.$event;
            for (Provider provider : list) {
                if ((provider.getAuthority() & 16) == 16) {
                    provider.dealOnTouchEvent(view, motionEvent);
                }
            }
        }
    }

    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n\u00a2\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Loh5/f0;", "invoke", "()V", "<anonymous>"}, k = 3, mv = {1, 9, 0})
    /* renamed from: com.tencent.mm.accessibility.core.provider.AccProviderFactory$dispatchViewInflate$1, reason: invalid class name and case insensitive filesystem */
    public static final class C01181 extends q implements a {
        final /* synthetic */ View $view;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C01181(View view) {
            super(0);
            this.$view = view;
        }

        @Override // di5.a
        public /* bridge */ /* synthetic */ Object invoke() {
            m56invoke();
            return f0.f319900a;
        }

        /* renamed from: invoke, reason: collision with other method in class */
        public final void m56invoke() {
            List<Provider> list = AccProviderFactory.providers;
            View view = this.$view;
            for (Provider provider : list) {
                if ((provider.getAuthority() & 2) == 2) {
                    provider.dealOnViewInflateAsync(view);
                }
                provider.preFindRoot$plugin_autoaccessibility_release(view);
            }
        }
    }

    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n\u00a2\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Loh5/f0;", "invoke", "()V", "<anonymous>"}, k = 3, mv = {1, 9, 0})
    /* renamed from: com.tencent.mm.accessibility.core.provider.AccProviderFactory$onInflateRootAsync$1, reason: invalid class name and case insensitive filesystem */
    public static final class C01191 extends q implements a {
        final /* synthetic */ WeakReference<View> $rootWrapper;

        @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n\u00a2\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Loh5/f0;", "invoke", "()V", "<anonymous>"}, k = 3, mv = {1, 9, 0})
        /* renamed from: com.tencent.mm.accessibility.core.provider.AccProviderFactory$onInflateRootAsync$1$1, reason: invalid class name and collision with other inner class name */
        public static final class C00481 extends q implements a {
            final /* synthetic */ WeakReference<View> $rootWrapper;

            @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n\u00a2\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroid/view/View;", "it", "Loh5/f0;", "invoke", "(Landroid/view/View;)V", "<anonymous>"}, k = 3, mv = {1, 9, 0})
            /* renamed from: com.tencent.mm.accessibility.core.provider.AccProviderFactory$onInflateRootAsync$1$1$1, reason: invalid class name and collision with other inner class name */
            public static final class C00491 extends q implements l {
                public static final C00491 INSTANCE = new C00491();

                public C00491() {
                    super(1);
                }

                @Override // di5.l
                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    invoke((View) obj);
                    return f0.f319900a;
                }

                public final void invoke(View it) {
                    o.g(it, "it");
                    if (MapExpandKt.canDelegateOnInflate(it)) {
                        AccNodeUtil.INSTANCE.checkDelegate(it);
                    }
                    AccProviderFactory accProviderFactory = AccProviderFactory.INSTANCE;
                    if (accProviderFactory.needDelegateTouch(it)) {
                        AccNodeUtil.INSTANCE.doDelegateTouch(it);
                    }
                    accProviderFactory.onMockInflate(it);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C00481(WeakReference<View> weakReference) {
                super(0);
                this.$rootWrapper = weakReference;
            }

            @Override // di5.a
            public /* bridge */ /* synthetic */ Object invoke() {
                m58invoke();
                return f0.f319900a;
            }

            /* renamed from: invoke, reason: collision with other method in class */
            public final void m58invoke() {
                View view = this.$rootWrapper.get();
                if (view != null) {
                    MapExpandKt.visitChild(view, C00491.INSTANCE);
                }
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C01191(WeakReference<View> weakReference) {
            super(0);
            this.$rootWrapper = weakReference;
        }

        @Override // di5.a
        public /* bridge */ /* synthetic */ Object invoke() {
            m57invoke();
            return f0.f319900a;
        }

        /* renamed from: invoke, reason: collision with other method in class */
        public final void m57invoke() {
            v.O(ConstantsAccessibility.THREAD_TAG, false, new C00481(this.$rootWrapper), 200L);
        }
    }

    static {
        ArrayList arrayList = new ArrayList();
        providers = arrayList;
        arrayList.add(EventRecorder.INSTANCE);
        arrayList.add(PreFocusModifier.INSTANCE);
        arrayList.add(ContentDescProvider.INSTANCE);
        arrayList.add(CallbackCaller.INSTANCE);
        arrayList.add(DisableFocusModifier.INSTANCE);
        arrayList.add(OrderProvider.INSTANCE);
        arrayList.add(TypeModifier.INSTANCE);
        arrayList.add(TalkController.INSTANCE);
        arrayList.add(DisableChildModifier.INSTANCE);
        arrayList.add(ClickConductionProvider.INSTANCE);
        arrayList.add(TextViewSpannedModifier.INSTANCE);
        arrayList.add(CheckableModifier.INSTANCE);
        arrayList.add(SeekbarCaller.INSTANCE);
        arrayList.add(i.f417241a);
        $stable = 8;
    }

    private AccProviderFactory() {
    }

    private final void dealTagSync(View view) {
        MapExpandKt.visitChild(view, AnonymousClass1.INSTANCE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean needDelegateTouch(View view) {
        try {
            Iterator<T> it = providers.iterator();
            while (it.hasNext()) {
                if (((Provider) it.next()).needDelegateTouch(view)) {
                    return true;
                }
            }
            return false;
        } catch (Throwable th6) {
            m2.n(TAG, th6, "throw in view(%s)", IdUtil.INSTANCE.getName(view.getId()));
            return false;
        }
    }

    private final List<Provider> providers() {
        return providers;
    }

    private final void runInProtect(View view, a aVar) {
        try {
            aVar.invoke();
        } catch (Throwable th6) {
            m2.n(TAG, th6, "throw in view(%s)", IdUtil.INSTANCE.getName(view.getId()));
        }
    }

    public final void bindConfig(AppCompatActivity activity, MMBaseAccessibilityConfig config) {
        o.g(activity, "activity");
        o.g(config, "config");
        Iterator<T> it = providers.iterator();
        while (it.hasNext()) {
            ((Provider) it.next()).bindConfig(activity, config);
        }
        AreaProvider.INSTANCE.bindConfig(activity, config);
    }

    public final void dispatchAccEvent(View view, AccessibilityEvent event) {
        o.g(view, "view");
        o.g(event, "event");
        runInProtect(view, new C01141(view, event));
    }

    public final void dispatchNodeInfo(View view, AccessibilityNodeInfo nodeInfo) {
        o.g(view, "view");
        o.g(nodeInfo, "nodeInfo");
        runInProtect(view, new C01151(view, nodeInfo));
    }

    public final void dispatchOnAction(View view, int i16, Bundle bundle) {
        o.g(view, "view");
        runInProtect(view, new C01161(view, i16, bundle));
    }

    public final void dispatchOnTouchEvent(View view, MotionEvent event) {
        o.g(view, "view");
        o.g(event, "event");
        runInProtect(view, new C01171(view, event));
    }

    public final void dispatchViewInflate(View view) {
        o.g(view, "view");
        runInProtect(view, new C01181(view));
    }

    public final void onInflateRootAsync(View root) {
        o.g(root, "root");
        dealTagSync(root);
        if (AccUtil.INSTANCE.canPreDeal()) {
            ViewTag tagData = ViewTagManager.INSTANCE.getTagData(root);
            if (tagData != null ? o.b(tagData.getHavenInflate(), Boolean.TRUE) : false) {
                return;
            }
            MapExpandKt.postIfNeed(root, new C01191(new WeakReference(root)));
        }
    }

    public final boolean onInterceptTouchEvent(View v16, MotionEvent motionEvent) {
        if (v16 == null || motionEvent == null || !z.D(new int[]{0, 1, 5, 6}, motionEvent.getAction())) {
            return false;
        }
        int i16 = e.f417236h1;
        e eVar = (e) n0.c(e.class);
        if (!(eVar != null && eVar.hasEvilConfig())) {
            return false;
        }
        boolean z16 = x8.f182599a;
        StackTraceElement[] stackTrace = new Throwable().getStackTrace();
        for (Provider provider : providers) {
            if ((provider.getAuthority() & 16) == 16) {
                o.d(stackTrace);
                if (provider.onInterceptTouchEvent(v16, motionEvent, stackTrace)) {
                    return true;
                }
            }
        }
        return false;
    }

    public final void onMockInflate(View view) {
        ViewTag tagData;
        o.g(view, "view");
        AccUtil accUtil = AccUtil.INSTANCE;
        if (accUtil.isAccessibilityEnabled() || accUtil.isEnableAccEnableForced()) {
            dispatchViewInflate(view);
        }
        if (accUtil.canExpand() && x3.e() && (tagData = ViewTagManager.INSTANCE.getTagData(view)) != null) {
            Boolean havenExpand = tagData.getHavenExpand();
            Boolean bool = Boolean.TRUE;
            if (o.b(havenExpand, bool)) {
                return;
            }
            tagData.setHavenExpand(bool);
            AreaProvider.INSTANCE.dealOnViewInflateAsync(view);
        }
    }

    public final void unbindConfig(AppCompatActivity activity) {
        o.g(activity, "activity");
        Iterator<T> it = providers.iterator();
        while (it.hasNext()) {
            ((Provider) it.next()).unbindConfig(activity);
        }
        AreaProvider.INSTANCE.unbindConfig(activity);
    }
}
