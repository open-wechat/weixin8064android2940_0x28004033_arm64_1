package s72;

import android.content.Context;
import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.live.widget.manager.FinderLiveMsgLinearLayoutManager;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.plugin.finder.storage.FinderItem;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import com.tencent.mm.protocal.protobuf.FinderObject;
import com.tencent.mm.view.recyclerview.MaxHeightWxRecyclerView;
import dz0.pa;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.concurrent.ConcurrentLinkedQueue;
import pp2.k9;
import wq4.al2;
import wq4.an0;
import wq4.jp1;
import wq4.jp3;
import wq4.py3;
import wq4.v36;
import x52.nl;

/* loaded from: classes3.dex */
public final class d0 extends u42.c implements u42.h, v42.a {

    /* renamed from: e, reason: collision with root package name */
    public final String f352870e;

    /* renamed from: f, reason: collision with root package name */
    public r62.i f352871f;

    /* renamed from: g, reason: collision with root package name */
    public r72.d f352872g;

    /* renamed from: h, reason: collision with root package name */
    public volatile py3 f352873h;

    /* renamed from: i, reason: collision with root package name */
    public final ConcurrentLinkedQueue f352874i;

    /* renamed from: m, reason: collision with root package name */
    public kotlinx.coroutines.q2 f352875m;

    /* renamed from: n, reason: collision with root package name */
    public boolean f352876n;

    /* renamed from: o, reason: collision with root package name */
    public int f352877o;

    /* renamed from: p, reason: collision with root package name */
    public int f352878p;

    /* renamed from: q, reason: collision with root package name */
    public Boolean f352879q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d0(u42.g store) {
        super(store);
        kotlin.jvm.internal.o.g(store, "store");
        this.f352870e = "LiveConvertCommentListController";
        py3 py3Var = new py3();
        py3Var.set(0, 100);
        py3Var.set(10, Integer.valueOf(rg0.j1.u().d().r(com.tencent.mm.storage.y2.USERINFO_FINDER_LIVE_COMMENT_INTERVAL_INT_SYNC, 400)));
        py3Var.set(11, Integer.valueOf(rg0.j1.u().d().r(com.tencent.mm.storage.y2.USERINFO_FINDER_LIVE_COMMENT_INTERVAL_COUNT_INT_SYNC, 1)));
        py3Var.set(12, Integer.valueOf(rg0.j1.u().d().r(com.tencent.mm.storage.y2.USERINFO_FINDER_LIVE_COMMENT_INTERVAL_SPEED_INT_SYNC, 400)));
        this.f352873h = py3Var;
        this.f352874i = new ConcurrentLinkedQueue();
        this.f352879q = Boolean.FALSE;
    }

    @Override // u42.c
    public void D3() {
        jp3 jp3Var;
        c75.s0 s0Var;
        v36 v36Var;
        FinderItem feedObject;
        FinderObject finderObject;
        an0 an0VarD;
        LinkedList list;
        Object next;
        u42.g gVar = this.f369882d;
        BaseFinderFeed baseFinderFeed = gVar.f369889h;
        if (baseFinderFeed == null || (feedObject = baseFinderFeed.getFeedObject()) == null || (finderObject = feedObject.getFinderObject()) == null || (an0VarD = FinderItem.Companion.d(finderObject)) == null || (list = an0VarD.getList(12)) == null) {
            jp3Var = null;
        } else {
            Iterator it = list.iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                jp3 jp3Var2 = (jp3) next;
                if (jp3Var2.getInteger(0) == 23 && ((v36) jp3Var2.getCustom(14)) != null) {
                    break;
                }
            }
            jp3Var = (jp3) next;
        }
        boolean zBooleanValue = ((Boolean) ((q32.a) ((oh5.n) nl.f420601y6).getValue()).p()).booleanValue();
        this.f352876n = jp3Var != null || zBooleanValue;
        this.f352877o = (jp3Var == null || (v36Var = (v36) jp3Var.getCustom(14)) == null) ? 0 : v36Var.getInteger(0);
        StringBuilder sb6 = new StringBuilder("svr = ");
        sb6.append(jp3Var != null);
        sb6.append(", local = ");
        sb6.append(zBooleanValue);
        sb6.append(", delay:");
        sb6.append(this.f352877o);
        com.tencent.mm.sdk.platformtools.m2.j(this.f352870e, sb6.toString(), null);
        if (this.f352876n && (s0Var = gVar.f369890i) != null) {
            r62.i iVar = new r62.i();
            iVar.g(new y(this));
            this.f352871f = iVar;
            this.f352872g = new r72.d(iVar, new z(this, s0Var), new a0(this));
            MaxHeightWxRecyclerView maxHeightWxRecyclerViewN3 = N3();
            if (maxHeightWxRecyclerViewN3 != null) {
                Context context = s0Var.f20431e;
                kotlin.jvm.internal.o.f(context, "getContext(...)");
                maxHeightWxRecyclerViewN3.setLayoutManager(new FinderLiveMsgLinearLayoutManager(context));
            }
            MaxHeightWxRecyclerView maxHeightWxRecyclerViewN32 = N3();
            if (maxHeightWxRecyclerViewN32 == null) {
                return;
            }
            maxHeightWxRecyclerViewN32.setAdapter(this.f352872g);
        }
    }

    @Override // u42.c
    public void I3() {
        String string;
        FinderItem feedObject;
        jp1 liveInfo;
        Context context;
        k9 k9VarWc;
        if (this.f352876n) {
            u42.g gVar = this.f369882d;
            c75.s0 s0Var = gVar.f369890i;
            al2 al2VarJ3 = (s0Var == null || (context = s0Var.f20431e) == null || (k9VarWc = ((dz0.d2) ((pa) bv4.n0.c(pa.class))).Wc(context)) == null) ? null : ((jz) k9VarWc).J3();
            c75.s0 s0Var2 = gVar.f369890i;
            sf2.j5 j5Var = s0Var2 != null ? (sf2.j5) s0Var2.f20435i : null;
            BaseFinderFeed baseFinderFeed = j5Var instanceof BaseFinderFeed ? (BaseFinderFeed) j5Var : null;
            com.tencent.mm.plugin.finder.assist.u3 u3Var = com.tencent.mm.plugin.finder.assist.u3.f97096a;
            yc2.r1 r1Var = yc2.r1.X2;
            oh5.l[] lVarArr = new oh5.l[2];
            if (baseFinderFeed == null || (feedObject = baseFinderFeed.getFeedObject()) == null || (liveInfo = feedObject.getLiveInfo()) == null || (string = Long.valueOf(liveInfo.getLong(0)).toString()) == null) {
                string = "";
            }
            lVarArr[0] = new oh5.l("liveid", string);
            lVarArr[1] = new oh5.l("comment_count", String.valueOf(this.f352878p));
            u3Var.c(al2VarJ3, r1Var, ph5.c1.h(lVarArr));
        }
        this.f352876n = false;
        r72.d dVar = this.f352872g;
        if (dVar != null) {
            dVar.f342950n.clear();
            dVar.notifyDataSetChanged();
        }
        MaxHeightWxRecyclerView maxHeightWxRecyclerViewN3 = N3();
        if (maxHeightWxRecyclerViewN3 != null) {
            maxHeightWxRecyclerViewN3.setVisibility(8);
        }
        this.f352874i.clear();
        kotlinx.coroutines.q2 q2Var = this.f352875m;
        if (q2Var != null) {
            kotlinx.coroutines.o2.a(q2Var, null, 1, null);
        }
        this.f352875m = null;
        this.f352878p = 0;
    }

    public final void M3(List list) {
        if (!list.isEmpty()) {
            com.tencent.mm.sdk.platformtools.m2.j(this.f352870e, "dealWithMsgList  msgList size:" + list.size(), null);
            ah0.v.V(new x(this, list));
        }
    }

    public final MaxHeightWxRecyclerView N3() {
        c75.s0 s0Var = this.f369882d.f369890i;
        if (s0Var != null) {
            return (MaxHeightWxRecyclerView) s0Var.n(R.id.szi);
        }
        return null;
    }

    public final void O3() {
        View viewN;
        View viewN2;
        View viewN3;
        u42.g gVar = this.f369882d;
        c75.s0 s0Var = gVar.f369890i;
        if (s0Var != null && (viewN3 = s0Var.n(R.id.hyr)) != null) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(viewN3, arrayList.toArray(), "com/tencent/mm/kt/CommonKt", "gone", "(Landroid/view/View;)Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
            int iIntValue = ((Integer) arrayList.get(0)).intValue();
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(Integer.valueOf(iIntValue));
            Collections.reverse(arrayList2);
            ie0.a.d(viewN3, arrayList2.toArray(), "com/tencent/mm/plugin/finder/live/convert/convertcontroller/LiveConvertCommentListController", "hideExpView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewN3.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(viewN3, "com/tencent/mm/plugin/finder/live/convert/convertcontroller/LiveConvertCommentListController", "hideExpView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            ie0.a.f(viewN3, "com/tencent/mm/kt/CommonKt", "gone", "(Landroid/view/View;)Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        c5 c5Var = (c5) A3(c5.class);
        if (c5Var != null) {
            c5Var.f352859o = 8;
        }
        c75.s0 s0Var2 = gVar.f369890i;
        if (s0Var2 != null && (viewN2 = s0Var2.n(R.id.iho)) != null) {
            ArrayList arrayList3 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList3.add(8);
            Collections.reverse(arrayList3);
            ie0.a.d(viewN2, arrayList3.toArray(), "com/tencent/mm/kt/CommonKt", "gone", "(Landroid/view/View;)Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
            int iIntValue2 = ((Integer) arrayList3.get(0)).intValue();
            ArrayList arrayList4 = new ArrayList();
            arrayList4.add(Integer.valueOf(iIntValue2));
            Collections.reverse(arrayList4);
            ie0.a.d(viewN2, arrayList4.toArray(), "com/tencent/mm/plugin/finder/live/convert/convertcontroller/LiveConvertCommentListController", "hideExpView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewN2.setVisibility(((Integer) arrayList4.get(0)).intValue());
            ie0.a.f(viewN2, "com/tencent/mm/plugin/finder/live/convert/convertcontroller/LiveConvertCommentListController", "hideExpView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            ie0.a.f(viewN2, "com/tencent/mm/kt/CommonKt", "gone", "(Landroid/view/View;)Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        c75.s0 s0Var3 = gVar.f369890i;
        if (s0Var3 == null || (viewN = s0Var3.n(R.id.su6)) == null) {
            return;
        }
        ArrayList arrayList5 = new ArrayList();
        ThreadLocal threadLocal3 = je0.c.f279565a;
        arrayList5.add(8);
        Collections.reverse(arrayList5);
        ie0.a.d(viewN, arrayList5.toArray(), "com/tencent/mm/kt/CommonKt", "gone", "(Landroid/view/View;)Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
        int iIntValue3 = ((Integer) arrayList5.get(0)).intValue();
        ArrayList arrayList6 = new ArrayList();
        arrayList6.add(Integer.valueOf(iIntValue3));
        Collections.reverse(arrayList6);
        ie0.a.d(viewN, arrayList6.toArray(), "com/tencent/mm/plugin/finder/live/convert/convertcontroller/LiveConvertCommentListController", "hideExpView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewN.setVisibility(((Integer) arrayList6.get(0)).intValue());
        ie0.a.f(viewN, "com/tencent/mm/plugin/finder/live/convert/convertcontroller/LiveConvertCommentListController", "hideExpView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        ie0.a.f(viewN, "com/tencent/mm/kt/CommonKt", "gone", "(Landroid/view/View;)Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }

    /* JADX WARN: Removed duplicated region for block: B:125:0x020f  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x0213  */
    /* JADX WARN: Removed duplicated region for block: B:164:0x015f A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:168:0x00f0 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:178:0x0216 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:182:0x01dc A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0158  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x015c  */
    @Override // u42.h
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void c2(wq4.g21 r14) {
        /*
            Method dump skipped, instructions count: 649
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: s72.d0.c2(wq4.g21):void");
    }
}
