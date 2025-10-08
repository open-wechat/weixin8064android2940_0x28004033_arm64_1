package jc2;

import ah0.v;
import android.content.Context;
import android.graphics.Rect;
import android.os.Looper;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.live.multistream.panel.preview.MultiStreamPreviewView;
import com.tencent.mm.plugin.finder.live.plugin.fy;
import com.tencent.mm.plugin.finder.view.manager.FinderStaggeredGridLayoutManager;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.q3;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import kotlin.jvm.internal.o;
import oh5.f0;
import ph5.h0;
import xh0.t;
import xh0.w;
import zd2.v0;

/* loaded from: classes3.dex */
public final class j {

    /* renamed from: a */
    public final Context f279106a;

    /* renamed from: b */
    public final int f279107b;

    /* renamed from: c */
    public final RecyclerView f279108c;

    /* renamed from: d */
    public final ArrayList f279109d;

    /* renamed from: e */
    public final gc2.a f279110e;

    /* renamed from: f */
    public final HashSet f279111f;

    /* renamed from: g */
    public final FinderStaggeredGridLayoutManager f279112g;

    /* renamed from: h */
    public final c f279113h;

    /* renamed from: i */
    public final q3 f279114i;

    /* renamed from: j */
    public final Runnable f279115j;

    public j(Context context, int i16, RecyclerView recyclerView, ArrayList dataList, gc2.a service) {
        o.g(context, "context");
        o.g(recyclerView, "recyclerView");
        o.g(dataList, "dataList");
        o.g(service, "service");
        this.f279106a = context;
        this.f279107b = i16;
        this.f279108c = recyclerView;
        this.f279109d = dataList;
        this.f279110e = service;
        this.f279111f = new HashSet();
        RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
        o.e(layoutManager, "null cannot be cast to non-null type com.tencent.mm.plugin.finder.view.manager.FinderStaggeredGridLayoutManager");
        this.f279112g = (FinderStaggeredGridLayoutManager) layoutManager;
        this.f279113h = new c();
        this.f279114i = new q3(Looper.getMainLooper());
        recyclerView.f(new h(this));
        this.f279115j = new e(this);
    }

    public final void a(int i16) {
        f0 f0Var;
        View viewFindViewByPosition = this.f279112g.findViewByPosition(i16);
        if (viewFindViewByPosition != null) {
            if (!((v0) ((fy) this.f279110e).P0(v0.class)).d5()) {
                hc2.a aVarC = c(i16);
                if (aVarC == null) {
                    m2.s("MultiStreamAutoPlay", "checkAutoPlay pos:" + i16 + "  return for data = null", null);
                } else {
                    FrameLayout frameLayout = (FrameLayout) viewFindViewByPosition.findViewById(R.id.icp);
                    if (frameLayout == null) {
                        m2.s("MultiStreamAutoPlay", "checkAutoPlay pos:" + i16 + " return for view:" + viewFindViewByPosition, null);
                    } else {
                        MultiStreamPreviewView multiStreamPreviewView = (MultiStreamPreviewView) frameLayout.findViewWithTag("nearby-live-preview-view-tag");
                        if (multiStreamPreviewView != null) {
                            m2.j("MultiStreamAutoPlay", "getOrCreateLiveView get view:" + multiStreamPreviewView, null);
                        } else {
                            c cVar = this.f279113h;
                            cVar.getClass();
                            Context context = this.f279106a;
                            o.g(context, "context");
                            HashSet hashSet = cVar.f279096a;
                            MultiStreamPreviewView multiStreamPreviewView2 = (MultiStreamPreviewView) v.Z(hashSet, a.f279094d);
                            if (multiStreamPreviewView2 != null) {
                                m2.j("FinderLivePlayerViewRecycler", "getOrCreate: get view success, view.hashcode = " + multiStreamPreviewView2.hashCode() + " recycledViews.size = " + hashSet.size(), null);
                                multiStreamPreviewView = multiStreamPreviewView2;
                            } else {
                                MultiStreamPreviewView multiStreamPreviewView3 = new MultiStreamPreviewView(context);
                                cVar.f279097b.add(new WeakReference(multiStreamPreviewView3));
                                m2.j("FinderLivePlayerViewRecycler", "createView view:" + multiStreamPreviewView3, null);
                                multiStreamPreviewView = multiStreamPreviewView3;
                            }
                            multiStreamPreviewView.setTag("nearby-live-preview-view-tag");
                            frameLayout.addView(multiStreamPreviewView);
                            m2.j("MultiStreamAutoPlay", "getOrCreateLiveView create view:" + multiStreamPreviewView, null);
                        }
                        boolean zD = d(multiStreamPreviewView);
                        HashSet hashSet2 = this.f279111f;
                        if (zD) {
                            m2.e("MultiStreamAutoPlay", "checkAutoPlay pos:" + i16 + " isCurPlayerView true , data: " + aVarC + " set:" + hashSet2.size(), null);
                        } else {
                            hashSet2.add(new d(i16, multiStreamPreviewView, aVarC));
                            multiStreamPreviewView.c(aVarC);
                        }
                    }
                }
            }
            f0Var = f0.f319900a;
        } else {
            f0Var = null;
        }
        if (f0Var == null) {
            m2.s("MultiStreamAutoPlay", "checkAutoPlayInternal invalid pos:" + i16 + " view:" + viewFindViewByPosition, null);
        }
    }

    public final void b(int i16) {
        FinderStaggeredGridLayoutManager finderStaggeredGridLayoutManager = this.f279112g;
        View viewFindViewByPosition = finderStaggeredGridLayoutManager.findViewByPosition(i16);
        if (viewFindViewByPosition != null) {
            int i17 = finderStaggeredGridLayoutManager.f7606h;
            Rect rect = new Rect();
            viewFindViewByPosition.getGlobalVisibleRect(rect);
            if ((((float) (i17 == 0 ? rect.width() : rect.height())) * 1.0f) / ((float) (i17 == 0 ? viewFindViewByPosition.getWidth() : viewFindViewByPosition.getHeight())) < 0.5f) {
                MultiStreamPreviewView multiStreamPreviewView = (MultiStreamPreviewView) viewFindViewByPosition.findViewWithTag("nearby-live-preview-view-tag");
                if (multiStreamPreviewView != null ? d(multiStreamPreviewView) : false) {
                    m2.j("MultiStreamAutoPlay", "stopCurrentView: pos", null);
                    this.f279114i.removeCallbacks(this.f279115j);
                    HashSet hashSet = this.f279111f;
                    ArrayList arrayList = new ArrayList();
                    Iterator it = hashSet.iterator();
                    while (it.hasNext()) {
                        Object next = it.next();
                        if (((d) next).f279099a == i16) {
                            arrayList.add(next);
                        }
                    }
                    Iterator it5 = arrayList.iterator();
                    while (it5.hasNext()) {
                        e((d) it5.next());
                    }
                    h0.z(hashSet, new i(i16));
                }
            }
        }
    }

    public final hc2.a c(int i16) {
        if (i16 >= 0) {
            ArrayList arrayList = this.f279109d;
            if (i16 < arrayList.size()) {
                return (hc2.a) arrayList.get(i16);
            }
        }
        m2.s("MultiStreamAutoPlay", "getFeedByPos return for invalid pos:" + i16, null);
        return null;
    }

    public final boolean d(MultiStreamPreviewView multiStreamPreviewView) {
        Object next;
        Iterator it = this.f279111f.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (o.b(((d) next).f279100b, multiStreamPreviewView)) {
                break;
            }
        }
        return next != null;
    }

    public final void e(d dVar) {
        dVar.f279100b.d();
        MultiStreamPreviewView multiStreamPreviewView = dVar.f279100b;
        ViewParent parent = multiStreamPreviewView.getParent();
        ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
        if (viewGroup != null) {
            viewGroup.removeView(multiStreamPreviewView);
        }
        c cVar = this.f279113h;
        cVar.getClass();
        if (multiStreamPreviewView.getParent() != null) {
            ViewParent parent2 = multiStreamPreviewView.getParent();
            o.e(parent2, "null cannot be cast to non-null type android.view.ViewGroup");
            ((ViewGroup) parent2).removeView(multiStreamPreviewView);
        }
        w wVar = multiStreamPreviewView.f105878d;
        if (wVar != null && ((t) wVar).u()) {
            multiStreamPreviewView.d();
        }
        HashSet hashSet = cVar.f279096a;
        hashSet.add(multiStreamPreviewView);
        StringBuilder sb6 = new StringBuilder("recycleView view:");
        sb6.append(multiStreamPreviewView);
        sb6.append(" isPlaying:");
        w wVar2 = multiStreamPreviewView.f105878d;
        sb6.append(wVar2 != null && ((t) wVar2).u());
        sb6.append(" size:");
        sb6.append(hashSet.size());
        m2.j("FinderLivePlayerViewRecycler", sb6.toString(), null);
    }
}
