package pl2;

import android.view.ViewParent;
import com.tencent.mm.plugin.finder.viewmodel.component.FinderVideoRecycler;
import com.tencent.mm.plugin.finder.viewmodel.component.ia0;
import com.tencent.mm.sdk.platformtools.m2;
import d05.u;
import java.lang.ref.WeakReference;
import java.util.HashSet;
import java.util.Iterator;
import java.util.concurrent.ConcurrentLinkedQueue;
import kotlin.jvm.internal.o;
import pp2.f5;
import xm2.h9;
import xm2.m7;
import xm2.o9;

/* loaded from: classes2.dex */
public final class d implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public static final d f328140d = new d();

    @Override // java.lang.Runnable
    public final void run() {
        FinderVideoRecycler finderVideoRecycler = (FinderVideoRecycler) ((ia0) u.f207372a.e(f5.class).c(ia0.class));
        StringBuilder sb6 = new StringBuilder("releaseAllView before createdVideoViews:");
        ConcurrentLinkedQueue concurrentLinkedQueue = finderVideoRecycler.f125668m;
        sb6.append(concurrentLinkedQueue.size());
        sb6.append(" recycledVideoViews:");
        HashSet hashSet = finderVideoRecycler.f125667i;
        sb6.append(hashSet.size());
        m2.j("Finder.VideoRecycler", sb6.toString(), null);
        Iterator it = concurrentLinkedQueue.iterator();
        while (it.hasNext()) {
            o9 o9Var = (o9) ((WeakReference) it.next()).get();
            if (o9Var != null) {
                m2.j("Finder.VideoRecycler", "releaseAllView view:" + o9Var + " mediaid:" + o9Var.getVideoMediaId(), null);
                o9Var.c();
                o9Var.b();
                if (o.b(o9Var, finderVideoRecycler.f125676u)) {
                    ViewParent parent = o9Var.getVideoView().getParent();
                    h9 h9Var = parent instanceof h9 ? (h9) parent : null;
                    m7 playInfo = h9Var != null ? h9Var.getPlayInfo() : null;
                    if (playInfo != null) {
                        playInfo.f425069i = false;
                    }
                }
                finderVideoRecycler.R3(o9Var.getVideoView());
                it.remove();
            }
        }
        m2.j("Finder.VideoRecycler", "releaseAllView after createdVideoViews:" + concurrentLinkedQueue.size() + " recycledVideoViews:" + hashSet.size(), null);
        j.f328149h = null;
    }
}
