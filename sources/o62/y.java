package o62;

import android.content.Context;
import android.content.res.Resources;
import androidx.lifecycle.c1;
import com.tencent.mm.plugin.finder.live.plugin.xb;
import com.tencent.mm.plugin.finder.view.nb;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.view.recyclerview.WxRecyclerAdapter;
import com.tencent.mm.view.recyclerview.WxRecyclerView;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import md2.k4;

/* loaded from: classes3.dex */
public final class y implements yd2.o {

    /* renamed from: a, reason: collision with root package name */
    public final Context f316878a;

    /* renamed from: b, reason: collision with root package name */
    public final xb f316879b;

    /* renamed from: c, reason: collision with root package name */
    public long f316880c;

    public y(Context context, int i16, xb plugin) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(plugin, "plugin");
        this.f316878a = context;
        this.f316879b = plugin;
    }

    public final void a(boolean z16, long j16) throws Resources.NotFoundException {
        xb xbVar = this.f316879b;
        if (xbVar.t1() > 0) {
            if (z16) {
                xbVar.s1().post(new v(this));
            } else if (j16 > 0) {
                ((c0) ((oh5.n) xbVar.f108980z).getValue()).b(j16);
            }
        }
    }

    public final c1 b(Class bu5) {
        kotlin.jvm.internal.o.g(bu5, "bu");
        return this.f316879b.S0().a(bu5);
    }

    public final void c(Boolean bool) {
        xb xbVar = this.f316879b;
        d(xbVar.t1() - 1, bool);
        this.f316880c = xbVar.t1();
        ((zd2.e0) b(zd2.e0.class)).K3(0);
    }

    public final void d(int i16, Boolean bool) {
        int i17 = i16;
        boolean zB = kotlin.jvm.internal.o.b(bool, Boolean.TRUE);
        xb xbVar = this.f316879b;
        if (zB) {
            WxRecyclerView wxRecyclerViewS1 = xbVar.s1();
            int iT1 = xbVar.t1() - 1;
            if (i17 > iT1) {
                i17 = iT1;
            }
            if (i17 < 0) {
                i17 = 0;
            }
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(Integer.valueOf(i17));
            Collections.reverse(arrayList);
            ie0.a.d(wxRecyclerViewS1, arrayList.toArray(), "com/tencent/mm/plugin/finder/live/comment/BoxCommentListPresenter", "commentScrollToPos", "(ILjava/lang/Boolean;)V", "Undefined", "smoothScrollToPosition", "(I)V");
            wxRecyclerViewS1.b1(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(wxRecyclerViewS1, "com/tencent/mm/plugin/finder/live/comment/BoxCommentListPresenter", "commentScrollToPos", "(ILjava/lang/Boolean;)V", "Undefined", "smoothScrollToPosition", "(I)V");
            return;
        }
        WxRecyclerView wxRecyclerViewS12 = xbVar.s1();
        int iT12 = xbVar.t1() - 1;
        if (i17 > iT12) {
            i17 = iT12;
        }
        if (i17 < 0) {
            i17 = 0;
        }
        ArrayList arrayList2 = new ArrayList();
        ThreadLocal threadLocal2 = je0.c.f279565a;
        arrayList2.add(Integer.valueOf(i17));
        Collections.reverse(arrayList2);
        ie0.a.d(wxRecyclerViewS12, arrayList2.toArray(), "com/tencent/mm/plugin/finder/live/comment/BoxCommentListPresenter", "commentScrollToPos", "(ILjava/lang/Boolean;)V", "Undefined", "scrollToPosition", "(I)V");
        wxRecyclerViewS12.Z0(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(wxRecyclerViewS12, "com/tencent/mm/plugin/finder/live/comment/BoxCommentListPresenter", "commentScrollToPos", "(ILjava/lang/Boolean;)V", "Undefined", "scrollToPosition", "(I)V");
    }

    public void e(yd2.t notifyMsg) throws Resources.NotFoundException {
        kotlin.jvm.internal.o.g(notifyMsg, "notifyMsg");
        StringBuilder sb6 = new StringBuilder("notifyRemove commentListVisible:");
        xb xbVar = this.f316879b;
        sb6.append(xbVar.f108973s);
        sb6.append(" size:");
        sb6.append(xbVar.t1());
        sb6.append(' ');
        sb6.append(notifyMsg);
        m2.j("BoxCommentListPresenter", sb6.toString(), null);
        xbVar.w1("notifyRemoveInfo", notifyMsg);
        if (xbVar.f108973s) {
            boolean zG = g();
            if (!zG) {
                h(notifyMsg, true);
            }
            long jT1 = xbVar.t1() - this.f316880c;
            WxRecyclerAdapter wxRecyclerAdapter = xbVar.f108977w;
            if (wxRecyclerAdapter != null) {
                wxRecyclerAdapter.notifyItemRangeRemoved(notifyMsg.f434961a, notifyMsg.f434962b);
            }
            a(zG, jT1);
        }
    }

    public void f(yd2.t notifyMsg) throws Resources.NotFoundException {
        kotlin.jvm.internal.o.g(notifyMsg, "notifyMsg");
        StringBuilder sb6 = new StringBuilder("boxCommentLikeTrack notifyUpdate commentListVisible:");
        xb xbVar = this.f316879b;
        sb6.append(xbVar.f108973s);
        sb6.append(" notifyUpdate size:");
        sb6.append(xbVar.t1());
        sb6.append(' ');
        sb6.append(notifyMsg);
        m2.j("BoxCommentListPresenter", sb6.toString(), null);
        xbVar.w1("notifyUpdateInfo", notifyMsg);
        if (xbVar.f108973s) {
            k4.f304092a.M2("BoxCommentListPresenter", "boxCommentLikeTrack notifyUpdate size:" + xbVar.t1() + ' ' + notifyMsg);
            boolean zG = g();
            long jT1 = ((long) xbVar.t1()) - this.f316880c;
            WxRecyclerAdapter wxRecyclerAdapter = xbVar.f108977w;
            if (wxRecyclerAdapter != null) {
                wxRecyclerAdapter.notifyItemRangeChanged(notifyMsg.f434961a, notifyMsg.f434962b, notifyMsg.f434963c);
            }
            a(zG, jT1);
        }
    }

    public final boolean g() {
        return ((zd2.e0) b(zd2.e0.class)).f443737p && !nb.f124668a.b();
    }

    public final void h(yd2.t tVar, boolean z16) {
        List data;
        xb xbVar = this.f316879b;
        WxRecyclerAdapter wxRecyclerAdapter = xbVar.f108977w;
        if (wxRecyclerAdapter == null || (data = wxRecyclerAdapter.getData()) == null) {
            return;
        }
        try {
            int i16 = tVar.f434961a;
            int i17 = tVar.f434962b + i16;
            if (z16) {
                int i18 = ((zd2.e0) b(zd2.e0.class)).f443739r;
                if (i16 <= i18 && i18 < i17) {
                    ((zd2.e0) b(zd2.e0.class)).K3(0);
                }
            } else if (((zd2.e0) b(zd2.e0.class)).f443739r <= 0) {
                int iT1 = xbVar.t1();
                if (i17 > iT1) {
                    i17 = iT1;
                }
                int i19 = tVar.f434961a;
                while (true) {
                    if (i19 < i17) {
                        if (k4.f304092a.A((yd2.c) data.get(i19))) {
                            ((zd2.e0) b(zd2.e0.class)).K3(i19);
                            break;
                        }
                        i19++;
                    }
                }
            }
        } catch (Exception e16) {
            j42.c.a(e16, "updateAtMeMsg");
        }
    }
}
