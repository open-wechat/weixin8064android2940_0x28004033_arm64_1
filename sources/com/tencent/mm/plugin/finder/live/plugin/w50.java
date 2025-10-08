package com.tencent.mm.plugin.finder.live.plugin;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.os.Handler;
import android.os.Looper;
import android.util.Property;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.OvershootInterpolator;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.live.view.FinderLiveFloatContainer;
import com.tencent.mm.plugin.finder.live.view.FinderLiveInterceptRelativeLayout;
import com.tencent.mm.protocal.protobuf.FinderContact;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.function.Consumer;
import wq4.th1;

/* loaded from: classes3.dex */
public final class w50 extends i {
    public static final float S = com.tencent.mm.sdk.platformtools.a3.f181964e.getDimension(R.dimen.f36535df);
    public final d50 A;
    public final LinearLayoutManager B;
    public com.tencent.mm.sdk.platformtools.e4 C;
    public final List D;
    public final List E;
    public final r50 F;
    public final AnimatorSet G;
    public final ObjectAnimator H;
    public final ObjectAnimator I;

    /* renamed from: J, reason: collision with root package name */
    public final ObjectAnimator f108802J;
    public List K;
    public final Consumer L;
    public final Consumer M;
    public int N;
    public int P;
    public final Handler Q;
    public Runnable R;

    /* renamed from: p, reason: collision with root package name */
    public final aj0.c f108803p;

    /* renamed from: q, reason: collision with root package name */
    public wl0 f108804q;

    /* renamed from: r, reason: collision with root package name */
    public final FinderLiveFloatContainer f108805r;

    /* renamed from: s, reason: collision with root package name */
    public final View f108806s;

    /* renamed from: t, reason: collision with root package name */
    public final ViewGroup f108807t;

    /* renamed from: u, reason: collision with root package name */
    public final View f108808u;

    /* renamed from: v, reason: collision with root package name */
    public final FinderLiveInterceptRelativeLayout f108809v;

    /* renamed from: w, reason: collision with root package name */
    public final RecyclerView f108810w;

    /* renamed from: x, reason: collision with root package name */
    public final TextView f108811x;

    /* renamed from: y, reason: collision with root package name */
    public final View f108812y;

    /* renamed from: z, reason: collision with root package name */
    public com.tencent.mm.ui.widget.dialog.i1 f108813z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w50(final ViewGroup root, aj0.c statusMonitor) {
        super(root, statusMonitor, null);
        kotlin.jvm.internal.o.g(root, "root");
        kotlin.jvm.internal.o.g(statusMonitor, "statusMonitor");
        this.f108803p = statusMonitor;
        this.f108804q = wl0.f108900d;
        FinderLiveFloatContainer finderLiveFloatContainer = (FinderLiveFloatContainer) root.findViewById(R.id.fjq);
        this.f108805r = finderLiveFloatContainer;
        View viewFindViewById = root.findViewById(R.id.t26);
        this.f108806s = viewFindViewById;
        this.f108807t = (ViewGroup) root.findViewById(R.id.t28);
        View viewFindViewById2 = root.findViewById(R.id.t27);
        this.f108808u = viewFindViewById2;
        FinderLiveInterceptRelativeLayout finderLiveInterceptRelativeLayout = (FinderLiveInterceptRelativeLayout) root.findViewById(R.id.t2a);
        this.f108809v = finderLiveInterceptRelativeLayout;
        RecyclerView recyclerView = (RecyclerView) root.findViewById(R.id.fjo);
        this.f108810w = recyclerView;
        TextView textView = (TextView) root.findViewById(R.id.fjp);
        this.f108811x = textView;
        View viewFindViewById3 = root.findViewById(R.id.fjr);
        this.f108812y = viewFindViewById3;
        d50 d50Var = new d50();
        this.A = d50Var;
        final Context context = root.getContext();
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(context) { // from class: com.tencent.mm.plugin.finder.live.plugin.FinderLiveRandomMatchLinkMicStatePlugin$layoutManager$1
            @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
            public void smoothScrollToPosition(RecyclerView recyclerView2, androidx.recyclerview.widget.e3 e3Var, int i16) {
                q50 q50Var = new q50(root.getContext());
                q50Var.f7684a = i16;
                startSmoothScroll(q50Var);
            }
        };
        this.B = linearLayoutManager;
        this.D = new ArrayList();
        this.E = new ArrayList();
        this.F = new r50(this);
        this.G = new AnimatorSet();
        ObjectAnimator duration = ObjectAnimator.ofFloat(textView, (Property<TextView, Float>) View.ALPHA, 1.0f, 0.0f).setDuration(300L);
        kotlin.jvm.internal.o.f(duration, "setDuration(...)");
        this.H = duration;
        ObjectAnimator duration2 = ObjectAnimator.ofFloat(viewFindViewById3, (Property<View, Float>) View.SCALE_X, 0.11f, 1.0f).setDuration(400L);
        kotlin.jvm.internal.o.f(duration2, "setDuration(...)");
        this.I = duration2;
        ObjectAnimator duration3 = ObjectAnimator.ofFloat(viewFindViewById3, (Property<View, Float>) View.SCALE_Y, 0.11f, 1.0f).setDuration(400L);
        kotlin.jvm.internal.o.f(duration3, "setDuration(...)");
        this.f108802J = duration3;
        this.L = new g50(this);
        this.M = new h50(this);
        this.Q = new Handler(Looper.getMainLooper());
        viewFindViewById.setOnClickListener(new b50(this));
        viewFindViewById2.setOnClickListener(new c50(this));
        finderLiveFloatContainer.setDefaultTranslationY(com.tencent.mm.ui.lk.a(root.getContext(), 124));
        finderLiveFloatContainer.f();
        recyclerView.setAdapter(d50Var);
        recyclerView.setLayoutManager(linearLayoutManager);
        recyclerView.requestDisallowInterceptTouchEvent(false);
        finderLiveInterceptRelativeLayout.setNeedInterceptTouchEvent(true);
        Iterator it = ph5.c0.i(Integer.valueOf(R.drawable.cim), Integer.valueOf(R.drawable.civ), Integer.valueOf(R.drawable.ciw), Integer.valueOf(R.drawable.cix), Integer.valueOf(R.drawable.ciy), Integer.valueOf(R.drawable.ciz), Integer.valueOf(R.drawable.f38558cj0), Integer.valueOf(R.drawable.f38559cj1), Integer.valueOf(R.drawable.cin), Integer.valueOf(R.drawable.cio), Integer.valueOf(R.drawable.cip), Integer.valueOf(R.drawable.ciq), Integer.valueOf(R.drawable.cir), Integer.valueOf(R.drawable.cis), Integer.valueOf(R.drawable.cit), Integer.valueOf(R.drawable.ciu)).iterator();
        while (it.hasNext()) {
            int iIntValue = ((Number) it.next()).intValue();
            e50 e50Var = new e50(null, null, 3, null);
            Resources resources = this.f3734d.getContext().getResources();
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(Integer.valueOf(iIntValue));
            arrayList.add(resources);
            Object obj = new Object();
            Collections.reverse(arrayList);
            ie0.a.d(obj, arrayList.toArray(), "com/tencent/mm/plugin/finder/live/plugin/FinderLiveRandomMatchLinkMicStatePlugin", "getDefaultAvatarBitmap", "(I)Landroid/graphics/Bitmap;", "android/graphics/BitmapFactory_EXEC_", "decodeResource", "(Landroid/content/res/Resources;I)Landroid/graphics/Bitmap;");
            Bitmap bitmapDecodeResource = BitmapFactory.decodeResource((Resources) arrayList.get(0), ((Integer) arrayList.get(1)).intValue());
            ie0.a.e(obj, bitmapDecodeResource, "com/tencent/mm/plugin/finder/live/plugin/FinderLiveRandomMatchLinkMicStatePlugin", "getDefaultAvatarBitmap", "(I)Landroid/graphics/Bitmap;", "android/graphics/BitmapFactory_EXEC_", "decodeResource", "(Landroid/content/res/Resources;I)Landroid/graphics/Bitmap;");
            float f16 = S;
            int i16 = (int) f16;
            Bitmap bitmapCreateScaledBitmap = Bitmap.createScaledBitmap(bitmapDecodeResource, i16, i16, true);
            kotlin.jvm.internal.o.f(bitmapCreateScaledBitmap, "createScaledBitmap(...)");
            Bitmap bitmapO0 = com.tencent.mm.sdk.platformtools.x.o0(bitmapCreateScaledBitmap, false, f16 * 0.5f);
            kotlin.jvm.internal.o.f(bitmapO0, "getRoundedCornerBitmap(...)");
            e50Var.f106471a = bitmapO0;
            ((ArrayList) this.D).add(e50Var);
        }
        s1();
        OvershootInterpolator overshootInterpolator = new OvershootInterpolator();
        ObjectAnimator objectAnimator = this.I;
        objectAnimator.setInterpolator(overshootInterpolator);
        OvershootInterpolator overshootInterpolator2 = new OvershootInterpolator();
        ObjectAnimator objectAnimator2 = this.f108802J;
        objectAnimator2.setInterpolator(overshootInterpolator2);
        AnimatorSet animatorSet = this.G;
        animatorSet.play(objectAnimator).with(objectAnimator2).after(this.H);
        animatorSet.addListener(new o50(this));
        objectAnimator.addListener(new p50(this));
        zd2.d4 d4Var = (zd2.d4) P0(zd2.d4.class);
        Consumer consumer = this.L;
        ld2.x xVar = d4Var.f443704r;
        if (consumer != null) {
            ((ArrayList) xVar.f297841d).add(consumer);
        } else {
            xVar.getClass();
        }
        zd2.d4 d4Var2 = (zd2.d4) P0(zd2.d4.class);
        Consumer consumer2 = this.M;
        ld2.x xVar2 = d4Var2.f443712v;
        if (consumer2 != null) {
            ((ArrayList) xVar2.f297841d).add(consumer2);
        } else {
            xVar2.getClass();
        }
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.fl0
    public boolean G() {
        return true;
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.i, aj0.a
    public void O0() {
        super.O0();
        com.tencent.mm.sdk.platformtools.e4 e4Var = this.C;
        if (e4Var != null) {
            e4Var.d();
        }
        this.C = null;
        this.f108810w.U0(this.F);
        this.G.cancel();
        Runnable runnable = this.R;
        if (runnable != null) {
            this.Q.removeCallbacks(runnable);
            this.R = null;
        }
        zd2.d4 d4Var = (zd2.d4) P0(zd2.d4.class);
        ((ArrayList) d4Var.f443704r.f297841d).remove(this.L);
        zd2.d4 d4Var2 = (zd2.d4) P0(zd2.d4.class);
        ((ArrayList) d4Var2.f443712v.f297841d).remove(this.M);
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.fl0
    public boolean k() {
        return ((zd2.v0) P0(zd2.v0.class)).V1 != 1;
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.fl0
    public boolean o() {
        return true;
    }

    public final void s1() {
        List<String> listI0;
        List list = this.E;
        list.clear();
        List list2 = this.K;
        int i16 = 0;
        if (list2 != null) {
            ArrayList arrayList = new ArrayList(ph5.d0.q(list2, 10));
            Iterator it = list2.iterator();
            while (it.hasNext()) {
                FinderContact finderContact = (FinderContact) ((th1) it.next()).getCustom(0);
                arrayList.add(finderContact != null ? finderContact.getHeadUrl() : null);
            }
            ArrayList arrayList2 = new ArrayList();
            for (Object obj : arrayList) {
                if (!com.tencent.mm.sdk.platformtools.x8.K0((String) obj)) {
                    arrayList2.add(obj);
                }
            }
            listI0 = ph5.n0.I0(arrayList2, 10);
        } else {
            listI0 = null;
        }
        if (listI0 != null) {
            for (String str : listI0) {
                e50 e50Var = new e50(null, null, 3, null);
                e50Var.f106472b = str;
                list.add(e50Var);
            }
        }
        StringBuilder sb6 = new StringBuilder("genCurrentDataList: realAvatarList size:");
        sb6.append(listI0 != null ? Integer.valueOf(listI0.size()) : null);
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLiveRandomMatchLinkMicStatePlugin", sb6.toString(), null);
        if (list.size() >= 10) {
            return;
        }
        hi5.d dVar = hi5.e.f262034d;
        List list3 = this.D;
        int iE = dVar.e(0, list3.size());
        int size = 10 - list.size();
        while (i16 < size) {
            list.add(list3.get(iE % list3.size()));
            i16++;
            iE++;
        }
        d50 d50Var = this.A;
        d50Var.getClass();
        kotlin.jvm.internal.o.g(list, "list");
        ArrayList arrayList3 = (ArrayList) d50Var.f106339d;
        arrayList3.clear();
        arrayList3.addAll(list);
    }

    public final void t1() {
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLiveRandomMatchLinkMicStatePlugin", "hideStatePanel", null);
        ah0.v.V(new n50(this));
    }

    public final void u1() {
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLiveRandomMatchLinkMicStatePlugin", "quitChatMode", null);
        ((zd2.d4) P0(zd2.d4.class)).f443700p0 = false;
        t1();
    }

    public final void v1(wl0 targetState, List list) {
        kotlin.jvm.internal.o.g(targetState, "targetState");
        ah0.v.V(new s50(this, targetState, list));
    }

    public final void w1(String str) {
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLiveRandomMatchLinkMicStatePlugin", "stopMatch: headUrl:" + str, null);
        com.tencent.mm.sdk.platformtools.e4 e4Var = this.C;
        if (e4Var != null) {
            e4Var.d();
        }
        int size = ((ArrayList) this.E).size();
        LinearLayoutManager linearLayoutManager = this.B;
        int iW = linearLayoutManager.w();
        int iW2 = linearLayoutManager.w() % size;
        int i16 = iW2 == 0 ? size - 1 : iW2 - 1;
        e50 e50Var = new e50(null, null, 3, null);
        e50Var.f106472b = str;
        d50 d50Var = this.A;
        d50Var.getClass();
        if (i16 >= 0) {
            ArrayList arrayList = (ArrayList) d50Var.f106339d;
            if (i16 < arrayList.size()) {
                arrayList.set(i16, e50Var);
            }
        }
        int i17 = (iW + size) - 1;
        RecyclerView recyclerView = this.f108810w;
        ArrayList arrayList2 = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList2.add(Integer.valueOf(i17));
        Collections.reverse(arrayList2);
        ie0.a.d(recyclerView, arrayList2.toArray(), "com/tencent/mm/plugin/finder/live/plugin/FinderLiveRandomMatchLinkMicStatePlugin", "stopMatch", "(Ljava/lang/String;)V", "Undefined", "smoothScrollToPosition", "(I)V");
        recyclerView.b1(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(recyclerView, "com/tencent/mm/plugin/finder/live/plugin/FinderLiveRandomMatchLinkMicStatePlugin", "stopMatch", "(Ljava/lang/String;)V", "Undefined", "smoothScrollToPosition", "(I)V");
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLiveRandomMatchLinkMicStatePlugin", "firstPosition:" + iW + ", targetPosition:" + i17 + " listSize:" + size, null);
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLiveRandomMatchLinkMicStatePlugin", "realFirstPosition:" + iW2 + ", realInsertPosition:" + i16 + ", realTargetPosition:" + (i17 % size), null);
        this.f108810w.f(this.F);
    }

    public final void x1(wl0 oriState) {
        kotlin.jvm.internal.o.g(oriState, "oriState");
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLiveRandomMatchLinkMicStatePlugin", "tryShowContinueStatePanel,oriState:" + oriState + ",curState:" + this.f108804q + "\uff0cisInChattingMode:" + ((zd2.d4) P0(zd2.d4.class)).f443700p0 + ",allLinkMicUserList.size:" + ((zd2.d4) P0(zd2.d4.class)).L3().size(), null);
        if (this.f108804q != oriState) {
            return;
        }
        if (((zd2.d4) P0(zd2.d4.class)).f443700p0 && ((zd2.d4) P0(zd2.d4.class)).L3().size() <= 0) {
            v1(wl0.f108902f, null);
        } else if (this.f108804q == wl0.f108901e) {
            t1();
        }
    }
}
