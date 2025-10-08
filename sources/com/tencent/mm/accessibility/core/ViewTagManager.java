package com.tencent.mm.accessibility.core;

import android.view.View;
import androidx.lifecycle.l0;
import androidx.lifecycle.m;
import androidx.lifecycle.n;
import androidx.lifecycle.o;
import androidx.lifecycle.x;
import androidx.lifecycle.y;
import com.tencent.mm.R;
import com.tencent.mm.accessibility.base.ViewTag;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Metadata;
import rd5.t0;

@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0010%\n\u0002\b\u0005\b\u00c7\u0002\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0002J\u0010\u0010\t\u001a\u0004\u0018\u00010\b2\u0006\u0010\u0007\u001a\u00020\u0006R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082T\u00a2\u0006\u0006\n\u0004\b\u000b\u0010\fR,\u0010\u0010\u001a\u001a\u0012\u0004\u0012\u00020\u000e\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\b0\u000f0\r8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\b\u0010\u0010\u0011\u00a8\u0006\u0014"}, d2 = {"Lcom/tencent/mm/accessibility/core/ViewTagManager;", "", "Landroidx/lifecycle/y;", "owner", "Loh5/f0;", "addObserver", "Landroid/view/View;", "view", "Lcom/tencent/mm/accessibility/base/ViewTag;", "getTagData", "", "TAG", "Ljava/lang/String;", "Ljava/util/concurrent/ConcurrentHashMap;", "", "", "tagMap", "Ljava/util/concurrent/ConcurrentHashMap;", "<init>", "()V", "plugin-autoaccessibility_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes6.dex */
public final class ViewTagManager {
    private static final String TAG = "MicroMsg.Acc.ViewTagManager";
    public static final ViewTagManager INSTANCE = new ViewTagManager();
    private static final ConcurrentHashMap<Integer, Map<Integer, ViewTag>> tagMap = new ConcurrentHashMap<>();
    public static final int $stable = 8;

    private ViewTagManager() {
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [com.tencent.mm.accessibility.core.ViewTagManager$addObserver$1$observer$1] */
    private final void addObserver(final y yVar) {
        m2.j(TAG, "wait synchronized " + yVar, null);
        synchronized (this) {
            ConcurrentHashMap<Integer, Map<Integer, ViewTag>> concurrentHashMap = tagMap;
            if (concurrentHashMap.containsKey(Integer.valueOf(yVar.hashCode()))) {
                return;
            }
            m2.j(TAG, "addObserver init " + yVar, null);
            final ?? r06 = new x() { // from class: com.tencent.mm.accessibility.core.ViewTagManager$addObserver$1$observer$1
                @l0(m.ON_DESTROY)
                public final void onDestroy() {
                    ViewTagManager.tagMap.remove(Integer.valueOf(yVar.hashCode()));
                    m2.j("MicroMsg.Acc.ViewTagManager", "removeObserver onDestroy: " + yVar, null);
                }
            };
            ((t0) t0.f344539d).D(new Runnable() { // from class: com.tencent.mm.accessibility.core.ViewTagManager$addObserver$1$1
                @Override // java.lang.Runnable
                public final void run() {
                    m2.j("MicroMsg.Acc.ViewTagManager", "addObserver in uiAtFront:" + yVar + ' ' + yVar.getLifecycle().b().name(), null);
                    o lifecycle = yVar.getLifecycle();
                    ViewTagManager$addObserver$1$observer$1 viewTagManager$addObserver$1$observer$1 = r06;
                    y yVar2 = yVar;
                    if (lifecycle.b() != n.DESTROYED) {
                        lifecycle.a(viewTagManager$addObserver$1$observer$1);
                        return;
                    }
                    m2.j("MicroMsg.Acc.ViewTagManager", "addObserver in uiAtFront but destroy " + yVar2, null);
                    ViewTagManager.tagMap.remove(Integer.valueOf(yVar2.hashCode()));
                }
            });
            concurrentHashMap.put(Integer.valueOf(yVar.hashCode()), new LinkedHashMap());
        }
    }

    public final ViewTag getTagData(View view) {
        Map<Integer, ViewTag> mapPutIfAbsent;
        kotlin.jvm.internal.o.g(view, "view");
        Object tag = view.getTag(R.id.nwb);
        ViewTag viewTag = tag instanceof ViewTag ? (ViewTag) tag : null;
        if (viewTag != null) {
            return viewTag;
        }
        Object context = view.getContext();
        y yVar = context instanceof y ? (y) context : null;
        if (yVar == null) {
            return null;
        }
        ConcurrentHashMap<Integer, Map<Integer, ViewTag>> concurrentHashMap = tagMap;
        if (!concurrentHashMap.containsKey(Integer.valueOf(yVar.hashCode()))) {
            addObserver(yVar);
        }
        Integer numValueOf = Integer.valueOf(yVar.hashCode());
        Map<Integer, ViewTag> linkedHashMap = concurrentHashMap.get(numValueOf);
        if (linkedHashMap == null && (mapPutIfAbsent = concurrentHashMap.putIfAbsent(numValueOf, (linkedHashMap = new LinkedHashMap<>()))) != null) {
            linkedHashMap = mapPutIfAbsent;
        }
        Map<Integer, ViewTag> map = linkedHashMap;
        Integer numValueOf2 = Integer.valueOf(view.hashCode());
        ViewTag viewTag2 = map.get(numValueOf2);
        if (viewTag2 == null) {
            viewTag2 = new ViewTag();
            map.put(numValueOf2, viewTag2);
        }
        return viewTag2;
    }
}
