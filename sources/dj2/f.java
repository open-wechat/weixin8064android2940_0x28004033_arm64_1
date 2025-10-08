package dj2;

import ah0.v;
import android.app.Activity;
import android.content.Context;
import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.c1;
import androidx.recyclerview.widget.RecyclerView;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.plugin.finder.ui.FinderHomeUI;
import com.tencent.mm.plugin.finder.ui.fragment.FinderHomeTabFragment;
import com.tencent.mm.plugin.finder.viewmodel.component.FinderHomeUIC;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.vas.VASActivity;
import d05.z;
import dz0.w6;
import fj2.g0;
import fj2.r;
import kotlin.jvm.internal.o;
import oh5.f0;
import oh5.n;
import ph5.b0;
import wq4.al2;
import y00.r0;

/* loaded from: classes2.dex */
public final class f implements r0 {

    /* renamed from: a */
    public final Context f211917a;

    /* renamed from: b */
    public final int f211918b;

    /* renamed from: c */
    public final g0 f211919c;

    /* renamed from: d */
    public final d f211920d;

    /* renamed from: e */
    public boolean f211921e;

    public f(Context context, int i16) {
        o.g(context, "context");
        this.f211917a = context;
        this.f211918b = i16;
        g0 g0Var = new g0((zi2.l) ((n) oh5.h.a(e.f211916d)).getValue(), "Grid#" + i16);
        this.f211919c = g0Var;
        d dVar = new d(this);
        this.f211920d = dVar;
        m2.j("Finder.GridFeedPreloadCore", "init " + i16, null);
        g0Var.f229742g.add(dVar);
    }

    public static final void a(f fVar, int i16, int i17) {
        f0 f0Var = null;
        if (i17 > 0) {
            fVar.getClass();
            m2.j("Finder.GridFeedPreloadCore", "onPreloadComplete return loading:" + i16 + " waiting:" + i17, null);
            return;
        }
        Context context = fVar.f211917a;
        VASActivity vASActivity = context instanceof VASActivity ? (VASActivity) context : null;
        if (vASActivity != null) {
            m2.j("Finder.GridFeedPreloadCore", "onPreloadComplete loading:" + i16 + " waiting:" + i17, null);
            Activity parentActivity = vASActivity.getParentActivity();
            AppCompatActivity appCompatActivity = parentActivity instanceof AppCompatActivity ? (AppCompatActivity) parentActivity : null;
            if (appCompatActivity != null) {
                if (appCompatActivity instanceof FinderHomeUI) {
                    z zVar = z.f207384a;
                    FinderHomeTabFragment fragment = ((FinderHomeUIC) zVar.a(appCompatActivity).a(FinderHomeUIC.class)).getActiveFragment();
                    o.g(fragment, "fragment");
                    c1 c1VarA = zVar.b(fragment).a(h.class);
                    o.f(c1VarA, "get(...)");
                    ((h) c1VarA).E3();
                } else {
                    c1 c1VarA2 = z.f207384a.a(appCompatActivity).a(h.class);
                    o.f(c1VarA2, "get(...)");
                    ((h) c1VarA2).E3();
                }
                f0Var = f0.f319900a;
            }
            if (f0Var == null) {
                c1 c1VarA3 = z.f207384a.a(vASActivity).a(h.class);
                o.f(c1VarA3, "get(...)");
                ((h) c1VarA3).E3();
            }
            fVar.f211921e = false;
        }
    }

    public final void b(RecyclerView recyclerView, al2 contextObj) {
        o.g(recyclerView, "recyclerView");
        o.g(contextObj, "contextObj");
        if (((w6) n0.c(w6.class)).Qd().N) {
            if (recyclerView.getTag(R.id.dkl) != null) {
                m2.j("Finder.GridFeedPreloadCore", "attachVideoExposeToPreload: return for commentScene=" + contextObj.getInteger(5), null);
            } else {
                c75.o.b(recyclerView, new b(contextObj, this), c.f211914d);
                m2.j("Finder.GridFeedPreloadCore", "attachVideoExposeToPreload commentScene=" + contextObj.getInteger(5), null);
            }
        }
    }

    public final void c(c75.j item, al2 contextObj) {
        o.g(item, "item");
        o.g(contextObj, "contextObj");
        if (((w6) n0.c(w6.class)).Qd().N) {
            c75.c cVar = item.f20381a;
            BaseFinderFeed baseFinderFeed = cVar instanceof BaseFinderFeed ? (BaseFinderFeed) cVar : null;
            if (baseFinderFeed != null && baseFinderFeed.h() == 4) {
                m2.j("Finder.GridFeedPreloadCore", "itemExposeEnd: commentScene=" + contextObj.getInteger(5) + " nick=" + baseFinderFeed.getFeedObject().getFeedObject().getNickname() + " id=" + v.t(baseFinderFeed.getItemId()) + ' ', null);
                long itemId = baseFinderFeed.getItemId();
                v.t(itemId);
                g0 g0Var = this.f211919c;
                g0Var.getClass();
                g0Var.j("cancel", new r(g0Var, itemId, "itemExposeEnd"));
            }
        }
    }

    public final void d(c75.j item, al2 contextObj) {
        o.g(item, "item");
        o.g(contextObj, "contextObj");
        if (((w6) n0.c(w6.class)).Qd().N) {
            c75.c cVar = item.f20381a;
            BaseFinderFeed baseFinderFeed = cVar instanceof BaseFinderFeed ? (BaseFinderFeed) cVar : null;
            if (baseFinderFeed != null && baseFinderFeed.h() == 4) {
                m2.j("Finder.GridFeedPreloadCore", "itemExposeStartToPreload: commentScene=" + contextObj.getInteger(5) + ", nick=" + baseFinderFeed.getFeedObject().getFeedObject().getNickname() + ", id=" + v.t(baseFinderFeed.getItemId()), null);
                e(baseFinderFeed);
            }
        }
    }

    public final void e(BaseFinderFeed baseFinderFeed) {
        v.t(baseFinderFeed.getItemId());
        this.f211919c.i(new s64.b(1, -1, this.f211918b, 3, 0L, null, 1, 48, null), ph5.n0.T0(b0.c(baseFinderFeed)), 0, "Finder.GridFeedPreloadCore");
    }

    public final void f() {
        g0 g0Var = this.f211919c;
        g0Var.f229738c = true;
        g0Var.f();
        g0Var.f229742g.remove(this.f211920d);
    }
}
