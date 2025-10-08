package com.tencent.magicbrush.ui;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import ng.l;
import ng.m;
import ng.n;
import ng.t;
import og.d;
import ph5.n0;

@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001:\u0001\u0006B\u0007\u00a2\u0006\u0004\b'\u0010\u0017J\u000e\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002J\u000e\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0006J\u000e\u0010\b\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0006J\u0010\u0010\f\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\n\u001a\u00020\tJ\u000e\u0010\r\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\tJ\u0017\u0010\u0011\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\u000bH\u0000\u00a2\u0006\u0004\b\u000f\u0010\u0010J\u001f\u0010\u0011\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\u000b2\u0006\u0010\u0012\u001a\u00020\tH\u0000\u00a2\u0006\u0004\b\u000f\u0010\u0013J\u0017\u0010\u0015\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\u000bH\u0000\u00a2\u0006\u0004\b\u0014\u0010\u0010J\u000f\u0010\u0018\u001a\u00020\u0004H\u0000\u00a2\u0006\u0004\b\u0016\u0010\u0017J\u001a\u0010\u001b\u001a\u00020\u00042\u0012\u0010\u001a\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u00040\u0019J\b\u0010\u001d\u001a\u00020\u001cH\u0016R\u0016\u0010\u001e\u001a\u00020\t8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\b\u001e\u0010\u001fR0\u0010\"\u001a\u001e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u000b0 j\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u000b`!8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\b\"\u0010#R\u001a\u0010%\u001a\b\u0012\u0004\u0012\u00020\u00060$8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\b%\u0010&\u00a8\u0006("}, d2 = {"Lcom/tencent/magicbrush/ui/MBViewManager;", "", "Lng/t;", "l", "Loh5/f0;", "addSurfaceListenerForAllViews", "Lng/l;", "addListener", "removeListener", "", "virtualElementId", "Lcom/tencent/magicbrush/ui/MagicBrushView;", "findOrNull", "find", "view", "add$lib_magicbrush_nano_release", "(Lcom/tencent/magicbrush/ui/MagicBrushView;)V", "add", "fromId", "(Lcom/tencent/magicbrush/ui/MagicBrushView;I)V", "remove$lib_magicbrush_nano_release", "remove", "clear$lib_magicbrush_nano_release", "()V", "clear", "Lkotlin/Function1;", "fn", "forEach", "", "toString", "idGenerator", "I", "Ljava/util/HashMap;", "Lkotlin/collections/HashMap;", "viewContainer", "Ljava/util/HashMap;", "Log/d;", "listeners", "Log/d;", "<init>", "lib-magicbrush-nano_release"}, k = 1, mv = {1, 8, 0})
/* loaded from: classes8.dex */
public final class MBViewManager {
    private int idGenerator;
    private final HashMap<Integer, MagicBrushView> viewContainer = new HashMap<>();
    private final d listeners = new d();

    public final void add$lib_magicbrush_nano_release(MagicBrushView view) {
        o.g(view, "view");
        add$lib_magicbrush_nano_release(view, -1);
    }

    public final void addListener(l l16) {
        o.g(l16, "l");
        this.listeners.a(l16);
    }

    public final void addSurfaceListenerForAllViews(t l16) {
        o.g(l16, "l");
        this.listeners.a(new n(l16));
    }

    public final synchronized void clear$lib_magicbrush_nano_release() {
        this.viewContainer.clear();
        this.listeners.b();
    }

    public final synchronized MagicBrushView find(int virtualElementId) {
        MagicBrushView magicBrushView;
        magicBrushView = this.viewContainer.get(Integer.valueOf(virtualElementId));
        o.d(magicBrushView);
        return magicBrushView;
    }

    public final synchronized MagicBrushView findOrNull(int virtualElementId) {
        return this.viewContainer.get(Integer.valueOf(virtualElementId));
    }

    public final void forEach(di5.l fn6) {
        o.g(fn6, "fn");
        ArrayList arrayList = new ArrayList();
        synchronized (this) {
            for (MagicBrushView v16 : this.viewContainer.values()) {
                o.f(v16, "v");
                arrayList.add(v16);
            }
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            fn6.invoke(it.next());
        }
    }

    public final void remove$lib_magicbrush_nano_release(MagicBrushView view) {
        o.g(view, "view");
        synchronized (this) {
            int virtualElementId = view.getVirtualElementId();
            if (!this.viewContainer.containsKey(Integer.valueOf(virtualElementId))) {
                String str = String.format("VirtualElementId error. current [%s] request [%d]", Arrays.copyOf(new Object[]{toString(), Integer.valueOf(virtualElementId)}, 2));
                o.f(str, "format(...)");
                throw new IllegalStateException(str.toString());
            }
            this.viewContainer.remove(Integer.valueOf(virtualElementId));
        }
        this.listeners.c(new ng.o(view));
    }

    public final void removeListener(l l16) {
        o.g(l16, "l");
        d dVar = this.listeners;
        synchronized (dVar.f319435a) {
            ((ArrayList) dVar.f319435a).remove(l16);
        }
    }

    public String toString() {
        StringBuilder sb6 = new StringBuilder("ViewManager(");
        sb6.append(hashCode());
        sb6.append(")");
        synchronized (this) {
            Set<Integer> setKeySet = this.viewContainer.keySet();
            o.f(setKeySet, "viewContainer.keys");
            sb6.append(n0.P0(setKeySet));
        }
        String string = sb6.toString();
        o.f(string, "result.toString()");
        return string;
    }

    public final void add$lib_magicbrush_nano_release(MagicBrushView view, int fromId) {
        o.g(view, "view");
        synchronized (this) {
            if (fromId < 0) {
                try {
                    fromId = this.idGenerator;
                    this.idGenerator = fromId + 1;
                } catch (Throwable th6) {
                    throw th6;
                }
            }
            this.viewContainer.put(Integer.valueOf(fromId), view);
        }
        view.setVirtualElementId$lib_magicbrush_nano_release(fromId);
        this.listeners.c(new m(view));
    }
}
