package com.tencent.mm.plugin.finder.live.view;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.ui.sj;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedList;

/* loaded from: classes.dex */
public final class wb extends com.tencent.mm.plugin.finder.live.widget.d0 {
    public final String H;
    public View I;

    /* renamed from: J, reason: collision with root package name */
    public View f110367J;
    public TextView K;
    public ViewGroup L;
    public ViewGroup M;
    public ViewGroup N;
    public final LinkedList P;
    public View Q;
    public yk2.a R;
    public View.OnClickListener S;
    public di5.l T;
    public View.OnClickListener U;
    public di5.l V;
    public di5.p W;
    public final int X;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wb(Context context) {
        super(context, false, null, 0.75f, 4, null);
        kotlin.jvm.internal.o.g(context, "context");
        this.H = "FinderLivePromoteAddView";
        this.P = new LinkedList();
        this.X = 1;
    }

    public static final void Q(wb wbVar, String str) {
        com.tencent.mm.plugin.webview.ui.tools.widget.q1 q1VarSc;
        if (wbVar.f111497e.getResources().getConfiguration().orientation == 2) {
            bv4.m mVarC = bv4.n0.c(yb0.q2.class);
            kotlin.jvm.internal.o.f(mVarC, "getService(...)");
            q1VarSc = yb0.q2.Sc((yb0.q2) mVarC, wbVar.f111497e, str, null, new com.tencent.mm.plugin.webview.ui.tools.widget.n1(1.0f, 0.0f, null, false, false, 1, false, false, 0, false, false, 0, false, false, false, null, false, 0, false, 2, false, 1572558, null), 4, null);
        } else {
            bv4.m mVarC2 = bv4.n0.c(yb0.q2.class);
            kotlin.jvm.internal.o.f(mVarC2, "getService(...)");
            q1VarSc = yb0.q2.Sc((yb0.q2) mVarC2, wbVar.f111497e, str, null, new com.tencent.mm.plugin.webview.ui.tools.widget.n1(0.0f, 0.0f, null, false, false, 1, false, false, 1, false, false, 0, false, false, false, null, false, 0, false, 2, false, 1572559, null), 4, null);
        }
        ((com.tencent.mm.plugin.webview.ui.tools.widget.m1) q1VarSc).show();
    }

    @Override // com.tencent.mm.plugin.finder.live.widget.d0
    public void A(View rootView) {
        kotlin.jvm.internal.o.g(rootView, "rootView");
        this.I = rootView.findViewById(R.id.fhp);
        this.f110367J = rootView.findViewById(R.id.fhy);
        this.K = (TextView) rootView.findViewById(R.id.fhz);
        this.L = (ViewGroup) rootView.findViewById(R.id.fji);
        this.M = (ViewGroup) rootView.findViewById(R.id.fiw);
        this.N = (ViewGroup) rootView.findViewById(R.id.fix);
        this.Q = rootView.findViewById(R.id.fhs);
        View view = this.I;
        if (view != null) {
            view.setOnClickListener(new rb(this));
        }
        View view2 = this.f110367J;
        if (view2 != null) {
            view2.setOnClickListener(sb.f110279d);
        }
        TextView textView = this.K;
        if (textView != null) {
            sj.a(textView);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x0275  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x02c7  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x02cd  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x02d3  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x02f2  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x031b  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x0329  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x0368  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x036e  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x0374  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x0393  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x03a1  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x03af  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x03ec  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x03f2  */
    /* JADX WARN: Removed duplicated region for block: B:161:0x03f8  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x0417  */
    /* JADX WARN: Removed duplicated region for block: B:165:0x0425  */
    /* JADX WARN: Removed duplicated region for block: B:166:0x0433  */
    /* JADX WARN: Removed duplicated region for block: B:179:0x046a  */
    /* JADX WARN: Removed duplicated region for block: B:184:0x0480  */
    /* JADX WARN: Removed duplicated region for block: B:187:0x04a7  */
    /* JADX WARN: Removed duplicated region for block: B:205:0x04fe  */
    /* JADX WARN: Removed duplicated region for block: B:217:0x054f  */
    /* JADX WARN: Removed duplicated region for block: B:218:0x0555  */
    /* JADX WARN: Removed duplicated region for block: B:221:0x0560  */
    /* JADX WARN: Removed duplicated region for block: B:222:0x057f  */
    /* JADX WARN: Removed duplicated region for block: B:234:0x05c7  */
    /* JADX WARN: Removed duplicated region for block: B:235:0x05cd  */
    /* JADX WARN: Removed duplicated region for block: B:238:0x05d3  */
    /* JADX WARN: Removed duplicated region for block: B:239:0x05f2  */
    /* JADX WARN: Removed duplicated region for block: B:242:0x0600  */
    /* JADX WARN: Removed duplicated region for block: B:243:0x060e  */
    /* JADX WARN: Removed duplicated region for block: B:254:0x0642  */
    /* JADX WARN: Removed duplicated region for block: B:255:0x0647  */
    /* JADX WARN: Removed duplicated region for block: B:258:0x066a  */
    /* JADX WARN: Removed duplicated region for block: B:272:0x06ae  */
    /* JADX WARN: Removed duplicated region for block: B:284:0x0702  */
    /* JADX WARN: Removed duplicated region for block: B:285:0x0708  */
    /* JADX WARN: Removed duplicated region for block: B:288:0x070e  */
    /* JADX WARN: Removed duplicated region for block: B:289:0x072d  */
    /* JADX WARN: Removed duplicated region for block: B:292:0x073b  */
    /* JADX WARN: Removed duplicated region for block: B:293:0x0748  */
    /* JADX WARN: Removed duplicated region for block: B:329:0x0810  */
    /* JADX WARN: Removed duplicated region for block: B:330:0x082a  */
    /* JADX WARN: Removed duplicated region for block: B:367:0x0a1b  */
    /* JADX WARN: Removed duplicated region for block: B:372:0x0a66  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0102  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0108  */
    /* JADX WARN: Removed duplicated region for block: B:419:0x0a77 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:43:0x010e  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x012d  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x013b  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0149  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0197  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x01d1  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0229  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void R(yk2.a r26, wq4.ea1 r27, java.util.LinkedList r28) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 2730
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.live.view.wb.R(yk2.a, wq4.ea1, java.util.LinkedList):void");
    }

    public final void S(View view) {
        View viewFindViewById = view.findViewById(R.id.hix);
        View viewFindViewById2 = view.findViewById(R.id.hiy);
        View viewFindViewById3 = view.findViewById(R.id.hh7);
        if (viewFindViewById2 != null) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(viewFindViewById2, arrayList.toArray(), "com/tencent/mm/plugin/finder/live/view/FinderLivePromoteAddWidget", "setAddStatus", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById2.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(viewFindViewById2, "com/tencent/mm/plugin/finder/live/view/FinderLivePromoteAddWidget", "setAddStatus", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        if (viewFindViewById != null) {
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList2.add(0);
            Collections.reverse(arrayList2);
            ie0.a.d(viewFindViewById, arrayList2.toArray(), "com/tencent/mm/plugin/finder/live/view/FinderLivePromoteAddWidget", "setAddStatus", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/finder/live/view/FinderLivePromoteAddWidget", "setAddStatus", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        if (viewFindViewById3 == null) {
            return;
        }
        ArrayList arrayList3 = new ArrayList();
        ThreadLocal threadLocal3 = je0.c.f279565a;
        arrayList3.add(8);
        Collections.reverse(arrayList3);
        ie0.a.d(viewFindViewById3, arrayList3.toArray(), "com/tencent/mm/plugin/finder/live/view/FinderLivePromoteAddWidget", "setAddStatus", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewFindViewById3.setVisibility(((Integer) arrayList3.get(0)).intValue());
        ie0.a.f(viewFindViewById3, "com/tencent/mm/plugin/finder/live/view/FinderLivePromoteAddWidget", "setAddStatus", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }

    public final void T(View view, long j16) {
        View viewFindViewById = view.findViewById(R.id.hix);
        View viewFindViewById2 = view.findViewById(R.id.hiy);
        View viewFindViewById3 = view.findViewById(R.id.hh7);
        if (viewFindViewById2 != null) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(0);
            Collections.reverse(arrayList);
            ie0.a.d(viewFindViewById2, arrayList.toArray(), "com/tencent/mm/plugin/finder/live/view/FinderLivePromoteAddWidget", "setAddedStatus", "(Landroid/view/View;J)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById2.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(viewFindViewById2, "com/tencent/mm/plugin/finder/live/view/FinderLivePromoteAddWidget", "setAddedStatus", "(Landroid/view/View;J)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        if (viewFindViewById2 != null) {
            viewFindViewById2.setOnClickListener(new vb(view, this, j16));
        }
        if (viewFindViewById != null) {
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList2.add(8);
            Collections.reverse(arrayList2);
            ie0.a.d(viewFindViewById, arrayList2.toArray(), "com/tencent/mm/plugin/finder/live/view/FinderLivePromoteAddWidget", "setAddedStatus", "(Landroid/view/View;J)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/finder/live/view/FinderLivePromoteAddWidget", "setAddedStatus", "(Landroid/view/View;J)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        if (viewFindViewById3 == null) {
            return;
        }
        ArrayList arrayList3 = new ArrayList();
        ThreadLocal threadLocal3 = je0.c.f279565a;
        arrayList3.add(8);
        Collections.reverse(arrayList3);
        ie0.a.d(viewFindViewById3, arrayList3.toArray(), "com/tencent/mm/plugin/finder/live/view/FinderLivePromoteAddWidget", "setAddedStatus", "(Landroid/view/View;J)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewFindViewById3.setVisibility(((Integer) arrayList3.get(0)).intValue());
        ie0.a.f(viewFindViewById3, "com/tencent/mm/plugin/finder/live/view/FinderLivePromoteAddWidget", "setAddedStatus", "(Landroid/view/View;J)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }

    public final void U(View view) {
        View viewFindViewById = view.findViewById(R.id.hix);
        View viewFindViewById2 = view.findViewById(R.id.hiy);
        View viewFindViewById3 = view.findViewById(R.id.hh7);
        if (viewFindViewById2 != null) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(viewFindViewById2, arrayList.toArray(), "com/tencent/mm/plugin/finder/live/view/FinderLivePromoteAddWidget", "setInvalidStatus", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById2.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(viewFindViewById2, "com/tencent/mm/plugin/finder/live/view/FinderLivePromoteAddWidget", "setInvalidStatus", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        if (viewFindViewById != null) {
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList2.add(8);
            Collections.reverse(arrayList2);
            ie0.a.d(viewFindViewById, arrayList2.toArray(), "com/tencent/mm/plugin/finder/live/view/FinderLivePromoteAddWidget", "setInvalidStatus", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/finder/live/view/FinderLivePromoteAddWidget", "setInvalidStatus", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        if (viewFindViewById3 == null) {
            return;
        }
        ArrayList arrayList3 = new ArrayList();
        ThreadLocal threadLocal3 = je0.c.f279565a;
        arrayList3.add(0);
        Collections.reverse(arrayList3);
        ie0.a.d(viewFindViewById3, arrayList3.toArray(), "com/tencent/mm/plugin/finder/live/view/FinderLivePromoteAddWidget", "setInvalidStatus", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewFindViewById3.setVisibility(((Integer) arrayList3.get(0)).intValue());
        ie0.a.f(viewFindViewById3, "com/tencent/mm/plugin/finder/live/view/FinderLivePromoteAddWidget", "setInvalidStatus", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }

    @Override // com.tencent.mm.plugin.finder.live.widget.d0
    public boolean k() {
        return true;
    }

    @Override // com.tencent.mm.plugin.finder.live.widget.d0
    public int n() {
        return R.layout.axk;
    }

    @Override // com.tencent.mm.plugin.finder.live.widget.d0
    public int q() {
        return 8;
    }
}
