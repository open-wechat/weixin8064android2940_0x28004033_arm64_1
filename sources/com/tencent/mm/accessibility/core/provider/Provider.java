package com.tencent.mm.accessibility.core.provider;

import android.content.Context;
import android.os.Bundle;
import android.view.MotionEvent;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.accessibility.base.MMBaseAccessibilityConfig;
import com.tencent.mm.accessibility.uitl.IdUtil;
import com.tencent.tinker.loader.hotplug.EnvConsts;
import di5.l;
import di5.p;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import org.chromium.base.BaseSwitches;

@Metadata(d1 = {"\u0000\u0084\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\b\u0006\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010#\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\b\u0006\b'\u0018\u0000 ?2\u00020\u0001:\u0001?B\u0007\u00a2\u0006\u0004\b=\u0010>J\"\u0010\b\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004J\u0018\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\tH\u0016J\u0010\u0010\r\u001a\u00020\u000b2\u0006\u0010\u0003\u001a\u00020\u0002H\u0016J\u0018\u0010\u0010\u001a\u00020\u000b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u000f\u001a\u00020\u000eH\u0016J\"\u0010\u0016\u001a\u00020\u000b2\u0006\u0010\u0011\u001a\u00020\u00022\u0006\u0010\u0013\u001a\u00020\u00122\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014H\u0016J\u0018\u0010\u0018\u001a\u00020\u000b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u000f\u001a\u00020\u0017H\u0016J\u0010\u0010\u001b\u001a\u00020\u000b2\u0006\u0010\u001a\u001a\u00020\u0019H\u0017J\u0018\u0010\u001d\u001a\u00020\u000b2\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u001c\u001a\u00020\u0005H\u0017J\u0019\u0010\u001e\u001a\u0004\u0018\u00010\u00122\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u00a2\u0006\u0004\b\u001e\u0010\u001fJ\u0010\u0010 \u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u0002H\u0016J\u001e\u0010$\u001a\u00020\u000b2\u0006\u0010\"\u001a\u00020!2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010#\u001a\u00020!J\b\u0010%\u001a\u00020\u0012H&J\u0017\u0010(\u001a\u00020\u000b2\u0006\u0010\u0003\u001a\u00020\u0002H\u0000\u00a2\u0006\u0004\b&\u0010'J1\u0010.\u001a\u00020\u000b2 \u0010+\u001a\u001c\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0005\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0012\u0018\u00010*0)H\u0000\u00a2\u0006\u0004\b,\u0010-J/\u00104\u001a\u00020\u00062\u0006\u0010/\u001a\u00020\u00022\u0006\u00100\u001a\u00020\u00172\u000e\u00103\u001a\n\u0012\u0006\b\u0001\u0012\u00020201H\u0016\u00a2\u0006\u0004\b4\u00105R&\u00108\u001a\u0014\u0012\u0004\u0012\u00020\u0019\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000507068\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\b8\u00109R4\u0010;\u001a\"\u0012\u001e\u0012\u001c\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0005\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0012\u0018\u00010*0)0:8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\b;\u0010<\u00a8\u0006@"}, d2 = {"Lcom/tencent/mm/accessibility/core/provider/Provider;", "", "Landroid/view/View;", "view", "Lkotlin/Function1;", "Lcom/tencent/mm/accessibility/base/MMBaseAccessibilityConfig;", "", "configCallback", "getConfig", "Landroid/view/accessibility/AccessibilityNodeInfo;", "nodeInfo", "Loh5/f0;", "dealNodeInfo", "dealOnViewInflateAsync", "Landroid/view/accessibility/AccessibilityEvent;", "event", "dealAccEvent", "host", "", "action", "Landroid/os/Bundle;", "args", "dealOnAction", "Landroid/view/MotionEvent;", "dealOnTouchEvent", "Landroidx/appcompat/app/AppCompatActivity;", EnvConsts.ACTIVITY_MANAGER_SRVNAME, "unbindConfig", "config", "bindConfig", "getLayoutId", "(Landroid/view/View;)Ljava/lang/Integer;", "needDelegateTouch", "", "tag", "msg", "logMsg", "getAuthority", "preFindRoot$plugin_autoaccessibility_release", "(Landroid/view/View;)V", "preFindRoot", "Lkotlin/Function2;", "", "f", "addRootIdMapper$plugin_autoaccessibility_release", "(Ldi5/p;)V", "addRootIdMapper", BaseSwitches.V, "motionEvent", "", "Ljava/lang/StackTraceElement;", "stacks", "onInterceptTouchEvent", "(Landroid/view/View;Landroid/view/MotionEvent;[Ljava/lang/StackTraceElement;)Z", "Ljava/util/concurrent/ConcurrentHashMap;", "", "activityViewRootDescMap", "Ljava/util/concurrent/ConcurrentHashMap;", "", "mappers", "Ljava/util/List;", "<init>", "()V", "Companion", "plugin-autoaccessibility_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes6.dex */
public abstract class Provider {
    public static final String TAG = "MicroMsg.Acc.Provider";
    private final ConcurrentHashMap<AppCompatActivity, Set<MMBaseAccessibilityConfig>> activityViewRootDescMap = new ConcurrentHashMap<>();
    private final List<p> mappers = new ArrayList();
    public static final int $stable = 8;

    public final void addRootIdMapper$plugin_autoaccessibility_release(p f16) {
        o.g(f16, "f");
        this.mappers.add(f16);
    }

    public void bindConfig(AppCompatActivity activity, MMBaseAccessibilityConfig config) {
        Set<MMBaseAccessibilityConfig> setPutIfAbsent;
        o.g(activity, "activity");
        o.g(config, "config");
        ConcurrentHashMap<AppCompatActivity, Set<MMBaseAccessibilityConfig>> concurrentHashMap = this.activityViewRootDescMap;
        Set<MMBaseAccessibilityConfig> setSynchronizedSet = concurrentHashMap.get(activity);
        if (setSynchronizedSet == null && (setPutIfAbsent = concurrentHashMap.putIfAbsent(activity, (setSynchronizedSet = Collections.synchronizedSet(new LinkedHashSet())))) != null) {
            setSynchronizedSet = setPutIfAbsent;
        }
        setSynchronizedSet.add(config);
    }

    public void dealAccEvent(View view, AccessibilityEvent event) {
        o.g(view, "view");
        o.g(event, "event");
    }

    public void dealNodeInfo(View view, AccessibilityNodeInfo nodeInfo) {
        o.g(view, "view");
        o.g(nodeInfo, "nodeInfo");
    }

    public void dealOnAction(View host, int i16, Bundle bundle) {
        o.g(host, "host");
    }

    public void dealOnTouchEvent(View view, MotionEvent event) {
        o.g(view, "view");
        o.g(event, "event");
    }

    public void dealOnViewInflateAsync(View view) {
        o.g(view, "view");
    }

    public abstract int getAuthority();

    public final boolean getConfig(View view, l configCallback) {
        o.g(view, "view");
        o.g(configCallback, "configCallback");
        Context context = view.getContext();
        LinkedHashSet linkedHashSet = null;
        AppCompatActivity appCompatActivity = context instanceof AppCompatActivity ? (AppCompatActivity) context : null;
        if (appCompatActivity == null) {
            return false;
        }
        Set<MMBaseAccessibilityConfig> set = this.activityViewRootDescMap.get(appCompatActivity);
        if (set != null) {
            linkedHashSet = new LinkedHashSet();
            linkedHashSet.addAll(set);
        }
        if (linkedHashSet == null) {
            return false;
        }
        Iterator it = linkedHashSet.iterator();
        while (it.hasNext()) {
            if (((Boolean) configCallback.invoke((MMBaseAccessibilityConfig) it.next())).booleanValue()) {
                return true;
            }
        }
        return false;
    }

    public final Integer getLayoutId(View view) {
        Object tag = view != null ? view.getTag(R.id.tz3) : null;
        if (tag instanceof Integer) {
            return (Integer) tag;
        }
        return null;
    }

    public final void logMsg(String tag, View view, String msg) {
        o.g(tag, "tag");
        o.g(view, "view");
        o.g(msg, "msg");
        IdUtil idUtil = IdUtil.INSTANCE;
        idUtil.getName(view.getId());
        view.hashCode();
        Integer layoutId = getLayoutId(view);
        idUtil.getName(layoutId != null ? layoutId.intValue() : 0);
    }

    public boolean needDelegateTouch(View view) {
        o.g(view, "view");
        return false;
    }

    public boolean onInterceptTouchEvent(View view, MotionEvent motionEvent, StackTraceElement[] stacks) {
        o.g(view, "v");
        o.g(motionEvent, "motionEvent");
        o.g(stacks, "stacks");
        return false;
    }

    public final void preFindRoot$plugin_autoaccessibility_release(View view) {
        o.g(view, "view");
        getConfig(view, new Provider$preFindRoot$1(this, view));
    }

    public void unbindConfig(AppCompatActivity activity) {
        o.g(activity, "activity");
        this.activityViewRootDescMap.remove(activity);
    }
}
