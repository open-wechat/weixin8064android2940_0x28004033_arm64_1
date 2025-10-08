package uz4;

import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.feature.finder.live.v4;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.Collections;
import s00.x0;
import v52.d5;
import wq4.jp1;
import wq4.s12;
import x52.nl;

/* loaded from: classes9.dex */
public final class i implements g0 {

    /* renamed from: a */
    public View f377223a;

    /* renamed from: b */
    public ImageView f377224b;

    /* renamed from: c */
    public TextView f377225c;

    /* renamed from: d */
    public ImageView f377226d;

    /* renamed from: e */
    public View f377227e;

    /* renamed from: f */
    public TextView f377228f;

    /* renamed from: g */
    public LinearLayout f377229g;

    /* renamed from: h */
    public View f377230h;

    /* renamed from: i */
    public TextView f377231i;

    /* renamed from: j */
    public View f377232j;

    /* renamed from: k */
    public TextView f377233k;

    /* renamed from: l */
    public TextView f377234l;

    /* renamed from: m */
    public LinearLayout f377235m;

    /* renamed from: n */
    public ImageView f377236n;

    /* renamed from: o */
    public final boolean f377237o;

    public i() {
        ((r00.i) ((ac.e) n0.c(ac.e.class))).getClass();
        this.f377237o = ((Number) ((o32.g) ((oh5.n) nl.f420486k3).getValue()).p()).intValue() == 1;
    }

    public void a(boolean z16) {
        View view = this.f377223a;
        if (view == null) {
            return;
        }
        int i16 = z16 ? 0 : 8;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Integer.valueOf(i16));
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/ui/chatting/viewitems/fnderlivenotifytmpl/FinderLiveNotifyTmplV1$TmplHolderV1", "hideOrShow", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/ui/chatting/viewitems/fnderlivenotifytmpl/FinderLiveNotifyTmplV1$TmplHolderV1", "hideOrShow", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }

    public final void b(int i16, long j16, String tipsId, String url, int i17) {
        kotlin.jvm.internal.o.g(tipsId, "tipsId");
        kotlin.jvm.internal.o.g(url, "url");
        if (i17 == 1) {
            c(i16, j16, tipsId, url, xb5.n.f422291g, null);
        } else {
            c(i16, j16, tipsId, url, xb5.n.f422292h, null);
        }
    }

    public final void c(int i16, long j16, String tipsId, String url, xb5.n state, jp1 jp1Var) {
        Integer num;
        s12 s12Var;
        kotlin.jvm.internal.o.g(tipsId, "tipsId");
        kotlin.jvm.internal.o.g(url, "url");
        kotlin.jvm.internal.o.g(state, "state");
        View view = this.f377230h;
        if (view == null) {
            num = 0;
        } else {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(0);
            Collections.reverse(arrayList);
            num = 0;
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/ui/chatting/viewitems/fnderlivenotifytmpl/FinderLiveNotifyTmplV1$TmplHolderV1", "refreshLiveWidget", "(IJLjava/lang/String;Ljava/lang/String;Lcom/tencent/plugin/finder/live/api/constants/ConstantsFinderLive$LiveCardState;Lcom/tencent/mm/protocal/protobuf/FinderLiveInfo;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/ui/chatting/viewitems/fnderlivenotifytmpl/FinderLiveNotifyTmplV1$TmplHolderV1", "refreshLiveWidget", "(IJLjava/lang/String;Ljava/lang/String;Lcom/tencent/plugin/finder/live/api/constants/ConstantsFinderLive$LiveCardState;Lcom/tencent/mm/protocal/protobuf/FinderLiveInfo;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        View view2 = this.f377230h;
        ImageView imageView = view2 != null ? (ImageView) view2.findViewById(R.id.fs7) : null;
        View view3 = this.f377230h;
        View viewFindViewById = view3 != null ? view3.findViewById(R.id.f4x) : null;
        View view4 = this.f377230h;
        View viewFindViewById2 = view4 != null ? view4.findViewById(R.id.f7y) : null;
        StringBuilder sb6 = new StringBuilder("refreshLiveWidget source:");
        sb6.append(i16);
        sb6.append(", liveId:");
        sb6.append(j16);
        sb6.append(", tipsId:");
        sb6.append(tipsId);
        sb6.append(" state:");
        sb6.append(state);
        sb6.append(",url empty:");
        sb6.append(url.length() == 0);
        sb6.append('!');
        m2.j("FinderLiveNotifyTmplV1", sb6.toString(), null);
        if (!(url.length() > 0)) {
            View view5 = this.f377230h;
            if (view5 == null) {
                return;
            }
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList2.add(8);
            Collections.reverse(arrayList2);
            ie0.a.d(view5, arrayList2.toArray(), "com/tencent/mm/ui/chatting/viewitems/fnderlivenotifytmpl/FinderLiveNotifyTmplV1$TmplHolderV1", "refreshLiveWidget", "(IJLjava/lang/String;Ljava/lang/String;Lcom/tencent/plugin/finder/live/api/constants/ConstantsFinderLive$LiveCardState;Lcom/tencent/mm/protocal/protobuf/FinderLiveInfo;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view5.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(view5, "com/tencent/mm/ui/chatting/viewitems/fnderlivenotifytmpl/FinderLiveNotifyTmplV1$TmplHolderV1", "refreshLiveWidget", "(IJLjava/lang/String;Ljava/lang/String;Lcom/tencent/plugin/finder/live/api/constants/ConstantsFinderLive$LiveCardState;Lcom/tencent/mm/protocal/protobuf/FinderLiveInfo;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            return;
        }
        int iOrdinal = state.ordinal();
        if (iOrdinal != 0) {
            if (iOrdinal == 1) {
                Integer num2 = num;
                if (!((v4) ((x0) n0.c(x0.class))).Je(jp1Var, "tmp")) {
                    bv4.m mVarC = n0.c(d5.class);
                    kotlin.jvm.internal.o.f(mVarC, "getService(...)");
                    d5.M8((d5) mVarC, url, imageView, null, 4, null);
                    if (viewFindViewById != null) {
                        ArrayList arrayList3 = new ArrayList();
                        ThreadLocal threadLocal3 = je0.c.f279565a;
                        arrayList3.add(num2);
                        Collections.reverse(arrayList3);
                        ie0.a.d(viewFindViewById, arrayList3.toArray(), "com/tencent/mm/ui/chatting/viewitems/fnderlivenotifytmpl/FinderLiveNotifyTmplV1$TmplHolderV1", "refreshLiveWidget", "(IJLjava/lang/String;Ljava/lang/String;Lcom/tencent/plugin/finder/live/api/constants/ConstantsFinderLive$LiveCardState;Lcom/tencent/mm/protocal/protobuf/FinderLiveInfo;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                        viewFindViewById.setVisibility(((Integer) arrayList3.get(0)).intValue());
                        ie0.a.f(viewFindViewById, "com/tencent/mm/ui/chatting/viewitems/fnderlivenotifytmpl/FinderLiveNotifyTmplV1$TmplHolderV1", "refreshLiveWidget", "(IJLjava/lang/String;Ljava/lang/String;Lcom/tencent/plugin/finder/live/api/constants/ConstantsFinderLive$LiveCardState;Lcom/tencent/mm/protocal/protobuf/FinderLiveInfo;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    }
                    if (viewFindViewById2 != null) {
                        ArrayList arrayList4 = new ArrayList();
                        ThreadLocal threadLocal4 = je0.c.f279565a;
                        arrayList4.add(8);
                        Collections.reverse(arrayList4);
                        ie0.a.d(viewFindViewById2, arrayList4.toArray(), "com/tencent/mm/ui/chatting/viewitems/fnderlivenotifytmpl/FinderLiveNotifyTmplV1$TmplHolderV1", "refreshLiveWidget", "(IJLjava/lang/String;Ljava/lang/String;Lcom/tencent/plugin/finder/live/api/constants/ConstantsFinderLive$LiveCardState;Lcom/tencent/mm/protocal/protobuf/FinderLiveInfo;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                        viewFindViewById2.setVisibility(((Integer) arrayList4.get(0)).intValue());
                        ie0.a.f(viewFindViewById2, "com/tencent/mm/ui/chatting/viewitems/fnderlivenotifytmpl/FinderLiveNotifyTmplV1$TmplHolderV1", "refreshLiveWidget", "(IJLjava/lang/String;Ljava/lang/String;Lcom/tencent/plugin/finder/live/api/constants/ConstantsFinderLive$LiveCardState;Lcom/tencent/mm/protocal/protobuf/FinderLiveInfo;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    }
                    s12 s12Var2 = new s12();
                    s12Var2.set(38, Integer.valueOf(jp1Var != null ? jp1Var.getInteger(37) : 0));
                    bv4.m mVarC2 = n0.c(x0.class);
                    kotlin.jvm.internal.o.f(mVarC2, "getService(...)");
                    x0.od((x0) mVarC2, viewFindViewById, xb5.n.f422289e, false, s12Var2, 4, null);
                    ((v4) ((x0) n0.c(x0.class))).ef(viewFindViewById2, xb5.n.f422292h, true, s12Var2);
                    return;
                }
                bv4.m mVarC3 = n0.c(d5.class);
                kotlin.jvm.internal.o.f(mVarC3, "getService(...)");
                d5.M8((d5) mVarC3, url, imageView, null, 4, null);
                if (viewFindViewById != null) {
                    ArrayList arrayList5 = new ArrayList();
                    ThreadLocal threadLocal5 = je0.c.f279565a;
                    arrayList5.add(8);
                    Collections.reverse(arrayList5);
                    ie0.a.d(viewFindViewById, arrayList5.toArray(), "com/tencent/mm/ui/chatting/viewitems/fnderlivenotifytmpl/FinderLiveNotifyTmplV1$TmplHolderV1", "refreshLiveWidget", "(IJLjava/lang/String;Ljava/lang/String;Lcom/tencent/plugin/finder/live/api/constants/ConstantsFinderLive$LiveCardState;Lcom/tencent/mm/protocal/protobuf/FinderLiveInfo;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    viewFindViewById.setVisibility(((Integer) arrayList5.get(0)).intValue());
                    ie0.a.f(viewFindViewById, "com/tencent/mm/ui/chatting/viewitems/fnderlivenotifytmpl/FinderLiveNotifyTmplV1$TmplHolderV1", "refreshLiveWidget", "(IJLjava/lang/String;Ljava/lang/String;Lcom/tencent/plugin/finder/live/api/constants/ConstantsFinderLive$LiveCardState;Lcom/tencent/mm/protocal/protobuf/FinderLiveInfo;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                }
                if (viewFindViewById2 != null) {
                    ArrayList arrayList6 = new ArrayList();
                    ThreadLocal threadLocal6 = je0.c.f279565a;
                    arrayList6.add(num2);
                    Collections.reverse(arrayList6);
                    ie0.a.d(viewFindViewById2, arrayList6.toArray(), "com/tencent/mm/ui/chatting/viewitems/fnderlivenotifytmpl/FinderLiveNotifyTmplV1$TmplHolderV1", "refreshLiveWidget", "(IJLjava/lang/String;Ljava/lang/String;Lcom/tencent/plugin/finder/live/api/constants/ConstantsFinderLive$LiveCardState;Lcom/tencent/mm/protocal/protobuf/FinderLiveInfo;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    viewFindViewById2.setVisibility(((Integer) arrayList6.get(0)).intValue());
                    ie0.a.f(viewFindViewById2, "com/tencent/mm/ui/chatting/viewitems/fnderlivenotifytmpl/FinderLiveNotifyTmplV1$TmplHolderV1", "refreshLiveWidget", "(IJLjava/lang/String;Ljava/lang/String;Lcom/tencent/plugin/finder/live/api/constants/ConstantsFinderLive$LiveCardState;Lcom/tencent/mm/protocal/protobuf/FinderLiveInfo;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                }
                bv4.m mVarC4 = n0.c(x0.class);
                kotlin.jvm.internal.o.f(mVarC4, "getService(...)");
                xb5.n nVar = xb5.n.f422289e;
                x0.k5((x0) mVarC4, viewFindViewById2, nVar, false, null, 12, null);
                bv4.m mVarC5 = n0.c(x0.class);
                kotlin.jvm.internal.o.f(mVarC5, "getService(...)");
                x0.od((x0) mVarC5, viewFindViewById, nVar, false, null, 4, null);
                return;
            }
            if (iOrdinal != 3) {
                bv4.m mVarC6 = n0.c(d5.class);
                kotlin.jvm.internal.o.f(mVarC6, "getService(...)");
                Integer num3 = num;
                d5.M8((d5) mVarC6, url, imageView, null, 4, null);
                if (viewFindViewById != null) {
                    ArrayList arrayList7 = new ArrayList();
                    ThreadLocal threadLocal7 = je0.c.f279565a;
                    arrayList7.add(8);
                    Collections.reverse(arrayList7);
                    ie0.a.d(viewFindViewById, arrayList7.toArray(), "com/tencent/mm/ui/chatting/viewitems/fnderlivenotifytmpl/FinderLiveNotifyTmplV1$TmplHolderV1", "refreshLiveWidget", "(IJLjava/lang/String;Ljava/lang/String;Lcom/tencent/plugin/finder/live/api/constants/ConstantsFinderLive$LiveCardState;Lcom/tencent/mm/protocal/protobuf/FinderLiveInfo;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    viewFindViewById.setVisibility(((Integer) arrayList7.get(0)).intValue());
                    ie0.a.f(viewFindViewById, "com/tencent/mm/ui/chatting/viewitems/fnderlivenotifytmpl/FinderLiveNotifyTmplV1$TmplHolderV1", "refreshLiveWidget", "(IJLjava/lang/String;Ljava/lang/String;Lcom/tencent/plugin/finder/live/api/constants/ConstantsFinderLive$LiveCardState;Lcom/tencent/mm/protocal/protobuf/FinderLiveInfo;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                }
                if (viewFindViewById2 != null) {
                    ArrayList arrayList8 = new ArrayList();
                    ThreadLocal threadLocal8 = je0.c.f279565a;
                    arrayList8.add(num3);
                    Collections.reverse(arrayList8);
                    ie0.a.d(viewFindViewById2, arrayList8.toArray(), "com/tencent/mm/ui/chatting/viewitems/fnderlivenotifytmpl/FinderLiveNotifyTmplV1$TmplHolderV1", "refreshLiveWidget", "(IJLjava/lang/String;Ljava/lang/String;Lcom/tencent/plugin/finder/live/api/constants/ConstantsFinderLive$LiveCardState;Lcom/tencent/mm/protocal/protobuf/FinderLiveInfo;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    viewFindViewById2.setVisibility(((Integer) arrayList8.get(0)).intValue());
                    ie0.a.f(viewFindViewById2, "com/tencent/mm/ui/chatting/viewitems/fnderlivenotifytmpl/FinderLiveNotifyTmplV1$TmplHolderV1", "refreshLiveWidget", "(IJLjava/lang/String;Ljava/lang/String;Lcom/tencent/plugin/finder/live/api/constants/ConstantsFinderLive$LiveCardState;Lcom/tencent/mm/protocal/protobuf/FinderLiveInfo;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                }
                bv4.m mVarC7 = n0.c(x0.class);
                kotlin.jvm.internal.o.f(mVarC7, "getService(...)");
                x0.k5((x0) mVarC7, viewFindViewById2, xb5.n.f422292h, false, null, 12, null);
                bv4.m mVarC8 = n0.c(x0.class);
                kotlin.jvm.internal.o.f(mVarC8, "getService(...)");
                x0.od((x0) mVarC8, viewFindViewById, xb5.n.f422291g, false, null, 4, null);
                return;
            }
        }
        Integer num4 = num;
        bv4.m mVarC9 = n0.c(d5.class);
        kotlin.jvm.internal.o.f(mVarC9, "getService(...)");
        d5.M8((d5) mVarC9, url, imageView, null, 4, null);
        if (viewFindViewById != null) {
            ArrayList arrayList9 = new ArrayList();
            ThreadLocal threadLocal9 = je0.c.f279565a;
            arrayList9.add(num4);
            Collections.reverse(arrayList9);
            ie0.a.d(viewFindViewById, arrayList9.toArray(), "com/tencent/mm/ui/chatting/viewitems/fnderlivenotifytmpl/FinderLiveNotifyTmplV1$TmplHolderV1", "refreshLiveWidget", "(IJLjava/lang/String;Ljava/lang/String;Lcom/tencent/plugin/finder/live/api/constants/ConstantsFinderLive$LiveCardState;Lcom/tencent/mm/protocal/protobuf/FinderLiveInfo;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById.setVisibility(((Integer) arrayList9.get(0)).intValue());
            ie0.a.f(viewFindViewById, "com/tencent/mm/ui/chatting/viewitems/fnderlivenotifytmpl/FinderLiveNotifyTmplV1$TmplHolderV1", "refreshLiveWidget", "(IJLjava/lang/String;Ljava/lang/String;Lcom/tencent/plugin/finder/live/api/constants/ConstantsFinderLive$LiveCardState;Lcom/tencent/mm/protocal/protobuf/FinderLiveInfo;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        if (viewFindViewById2 != null) {
            ArrayList arrayList10 = new ArrayList();
            ThreadLocal threadLocal10 = je0.c.f279565a;
            arrayList10.add(8);
            Collections.reverse(arrayList10);
            ie0.a.d(viewFindViewById2, arrayList10.toArray(), "com/tencent/mm/ui/chatting/viewitems/fnderlivenotifytmpl/FinderLiveNotifyTmplV1$TmplHolderV1", "refreshLiveWidget", "(IJLjava/lang/String;Ljava/lang/String;Lcom/tencent/plugin/finder/live/api/constants/ConstantsFinderLive$LiveCardState;Lcom/tencent/mm/protocal/protobuf/FinderLiveInfo;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById2.setVisibility(((Integer) arrayList10.get(0)).intValue());
            ie0.a.f(viewFindViewById2, "com/tencent/mm/ui/chatting/viewitems/fnderlivenotifytmpl/FinderLiveNotifyTmplV1$TmplHolderV1", "refreshLiveWidget", "(IJLjava/lang/String;Ljava/lang/String;Lcom/tencent/plugin/finder/live/api/constants/ConstantsFinderLive$LiveCardState;Lcom/tencent/mm/protocal/protobuf/FinderLiveInfo;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        if (jp1Var != null) {
            s12Var = new s12();
            s12Var.set(38, Integer.valueOf(jp1Var.getInteger(37)));
        } else {
            s12Var = null;
        }
        bv4.m mVarC10 = n0.c(x0.class);
        kotlin.jvm.internal.o.f(mVarC10, "getService(...)");
        x0.od((x0) mVarC10, viewFindViewById, state, false, s12Var, 4, null);
        ((v4) ((x0) n0.c(x0.class))).ef(viewFindViewById2, xb5.n.f422292h, true, s12Var);
    }
}
