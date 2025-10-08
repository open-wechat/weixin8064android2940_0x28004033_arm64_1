package com.tencent.mm.plugin.finder.live.plugin;

import android.content.res.Resources;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.live.view.FinderMaxSizeLayout;
import com.tencent.mm.view.recyclerview.WxRecyclerView;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import wq4.wu3;

/* loaded from: classes3.dex */
public final class gi0 extends i implements f62.b {

    /* renamed from: p */
    public final oh5.g f106754p;

    /* renamed from: q */
    public long f106755q;

    /* renamed from: r */
    public boolean f106756r;

    /* renamed from: s */
    public final oh5.g f106757s;

    /* renamed from: t */
    public final oh5.g f106758t;

    /* renamed from: u */
    public final oh5.g f106759u;

    /* renamed from: v */
    public final oh5.g f106760v;

    /* renamed from: w */
    public int f106761w;

    /* renamed from: x */
    public boolean f106762x;

    static {
        oh5.h.a(wh0.f108873d);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gi0(ViewGroup root, aj0.c statusMonitor) {
        int i16;
        super(root, statusMonitor, null);
        kotlin.jvm.internal.o.g(root, "root");
        kotlin.jvm.internal.o.g(statusMonitor, "statusMonitor");
        this.f106754p = oh5.h.a(new fi0(root, this));
        this.f106756r = true;
        this.f106757s = oh5.h.a(new ei0(this));
        this.f106758t = oh5.h.a(new ai0(root, this));
        this.f106759u = oh5.h.a(new bi0(root));
        this.f106760v = oh5.h.a(new yh0(this));
        if (v0()) {
            i16 = (int) (com.tencent.mm.ui.nk.b(com.tencent.mm.sdk.platformtools.a3.f181960a).y * 0.22d);
            com.tencent.mm.ui.nk.b(com.tencent.mm.sdk.platformtools.a3.f181960a);
        } else {
            i16 = (int) (com.tencent.mm.ui.nk.b(com.tencent.mm.sdk.platformtools.a3.f181960a).y * 0.25d);
            com.tencent.mm.ui.nk.b(com.tencent.mm.sdk.platformtools.a3.f181960a);
        }
        FinderMaxSizeLayout finderMaxSizeLayout = (FinderMaxSizeLayout) root.findViewById(R.id.s5t);
        finderMaxSizeLayout.b(i16, false);
        finderMaxSizeLayout.setForbidHorizontalScroll(true);
        WxRecyclerView wxRecyclerViewT1 = t1();
        wxRecyclerViewT1.setLayoutManager(new FinderLiveVisitorShopMsgPlugin$2$1(wxRecyclerViewT1.getRootView().getContext()));
        wxRecyclerViewT1.N(new vh0(root));
        this.f106762x = true;
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.fl0
    public boolean G() {
        return true;
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.i, aj0.a
    public void M0(aj0.b status, Bundle bundle) {
        kotlin.jvm.internal.o.g(status, "status");
        if (xh0.f109011a[status.ordinal()] == 1) {
            this.f106762x = !(bundle != null ? bundle.getBoolean("PARAM_IS_ENTERING_COMMENT") : false);
        }
    }

    @Override // f62.b
    public View W() {
        return this.f3734d;
    }

    @Override // f62.b
    public void i(boolean z16) {
        y62.ju juVar = (y62.ju) T0(y62.ju.class);
        if (juVar == null) {
            return;
        }
        juVar.f431044s = z16;
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.fl0
    public boolean k() {
        return true;
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.fl0
    public boolean o() {
        return v0() || this.f106762x;
    }

    public final od2.o8 s1() {
        return (od2.o8) ((oh5.n) this.f106760v).getValue();
    }

    public final WxRecyclerView t1() {
        Object value = this.f106754p.getValue();
        kotlin.jvm.internal.o.f(value, "getValue(...)");
        return (WxRecyclerView) value;
    }

    public final void u1(List liveAppMsgList) throws Resources.NotFoundException {
        String string;
        kotlin.jvm.internal.o.g(liveAppMsgList, "liveAppMsgList");
        od2.o8 o8VarS1 = s1();
        o8VarS1.getClass();
        ArrayList arrayList = o8VarS1.f318449m;
        int size = arrayList.size();
        arrayList.addAll(liveAppMsgList);
        o8VarS1.notifyItemInserted(size);
        if (this.f106756r) {
            WxRecyclerView wxRecyclerViewT1 = t1();
            int itemCount = s1().getItemCount() - 1;
            if (itemCount < 0) {
                itemCount = 0;
            }
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList2.add(Integer.valueOf(itemCount));
            Collections.reverse(arrayList2);
            ie0.a.d(wxRecyclerViewT1, arrayList2.toArray(), "com/tencent/mm/plugin/finder/live/plugin/FinderLiveVisitorShopMsgPlugin", "onReceiveNewMsg", "(Ljava/util/List;)V", "Undefined", "smoothScrollToPosition", "(I)V");
            wxRecyclerViewT1.b1(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(wxRecyclerViewT1, "com/tencent/mm/plugin/finder/live/plugin/FinderLiveVisitorShopMsgPlugin", "onReceiveNewMsg", "(Ljava/util/List;)V", "Undefined", "smoothScrollToPosition", "(I)V");
            this.f106761w = 0;
            return;
        }
        View view = (View) ((oh5.n) this.f106758t).getValue();
        ArrayList arrayList3 = new ArrayList();
        ThreadLocal threadLocal2 = je0.c.f279565a;
        arrayList3.add(0);
        Collections.reverse(arrayList3);
        ie0.a.d(view, arrayList3.toArray(), "com/tencent/mm/plugin/finder/live/plugin/FinderLiveVisitorShopMsgPlugin", "onReceiveNewMsg", "(Ljava/util/List;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList3.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/finder/live/plugin/FinderLiveVisitorShopMsgPlugin", "onReceiveNewMsg", "(Ljava/util/List;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        int size2 = this.f106761w + liveAppMsgList.size();
        this.f106761w = size2;
        ViewGroup viewGroup = this.f3734d;
        if (size2 <= 99) {
            string = String.valueOf(size2);
        } else {
            string = viewGroup.getContext().getResources().getString(R.string.dyj);
            kotlin.jvm.internal.o.d(string);
        }
        TextView textView = (TextView) ((oh5.n) this.f106759u).getValue();
        String string2 = viewGroup.getContext().getResources().getString(R.string.dzs);
        kotlin.jvm.internal.o.f(string2, "getString(...)");
        String str = String.format(string2, Arrays.copyOf(new Object[]{string}, 1));
        kotlin.jvm.internal.o.f(str, "format(...)");
        textView.setText(str);
    }

    @Override // f62.b
    public void v(int i16) {
        FinderMaxSizeLayout finderMaxSizeLayout = (FinderMaxSizeLayout) this.f3734d.findViewById(R.id.s5t);
        finderMaxSizeLayout.b(finderMaxSizeLayout.getHeight(), false);
    }

    public final void v1(wu3 status, String clientMsgId) {
        kotlin.jvm.internal.o.g(status, "status");
        kotlin.jvm.internal.o.g(clientMsgId, "clientMsgId");
        od2.o8 o8VarS1 = s1();
        o8VarS1.getClass();
        ArrayList arrayList = o8VarS1.f318449m;
        Iterator it = arrayList.iterator();
        boolean z16 = false;
        int i16 = 0;
        while (true) {
            if (!it.hasNext()) {
                i16 = -1;
                break;
            } else if (kotlin.jvm.internal.o.b(((qb2.fd) it.next()).t(), clientMsgId)) {
                break;
            } else {
                i16++;
            }
        }
        if (i16 >= 0 && i16 < arrayList.size()) {
            z16 = true;
        }
        if (z16) {
            Object obj = arrayList.get(i16);
            qb2.jd jdVar = obj instanceof qb2.jd ? (qb2.jd) obj : null;
            if (jdVar != null) {
                jdVar.s(status);
            }
            o8VarS1.notifyItemChanged(i16);
        }
    }
}
