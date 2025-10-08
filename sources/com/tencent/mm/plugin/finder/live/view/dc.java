package com.tencent.mm.plugin.finder.live.view;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.accessibility.base.MapExpandKt;
import com.tencent.mm.plugin.finder.live.widget.qy;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedList;
import wq4.j76;
import wq4.py1;
import wq4.x15;

/* loaded from: classes.dex */
public final class dc extends FrameLayout implements mc {

    /* renamed from: d, reason: collision with root package name */
    public final String f109876d;

    /* renamed from: e, reason: collision with root package name */
    public View f109877e;

    /* renamed from: f, reason: collision with root package name */
    public View f109878f;

    /* renamed from: g, reason: collision with root package name */
    public TextView f109879g;

    /* renamed from: h, reason: collision with root package name */
    public View f109880h;

    /* renamed from: i, reason: collision with root package name */
    public TextView f109881i;

    /* renamed from: m, reason: collision with root package name */
    public TextView f109882m;

    /* renamed from: n, reason: collision with root package name */
    public TextView f109883n;

    /* renamed from: o, reason: collision with root package name */
    public TextView f109884o;

    /* renamed from: p, reason: collision with root package name */
    public ProgressBar f109885p;

    /* renamed from: q, reason: collision with root package name */
    public TextView f109886q;

    /* renamed from: r, reason: collision with root package name */
    public View f109887r;

    /* renamed from: s, reason: collision with root package name */
    public final py1[] f109888s;

    /* renamed from: t, reason: collision with root package name */
    public lc f109889t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dc(yb style, Context context) {
        View viewInflate;
        super(context);
        kotlin.jvm.internal.o.g(style, "style");
        kotlin.jvm.internal.o.g(context, "context");
        this.f109876d = "FinderLiveTaskItemView";
        this.f109888s = new py1[]{py1.FINDER_LIVE_QUEST_COMM_TARGET_TYPE_SET_LIVE_COVER, py1.FINDER_LIVE_QUEST_COMM_TARGET_TYPE_SET_MUSIC_COUNT, py1.FINDER_LIVE_QUEST_COMM_TARGET_TYPE_ANCHOR_SHARE_LIVEROOM, py1.FINDER_LIVE_QUEST_COMM_TARGET_TYPE_OPEN_FANS_CLUB, py1.FINDER_LIVE_QUEST_COMM_TARGET_TYPE_SET_LOTTERY_COUNT, py1.FINDER_LIVE_QUEST_COMM_TARGET_TYPE_SET_LIVE_WISH_LIST, py1.FINDER_LIVE_QUEST_COMM_TARGET_TYPE_SET_LIVE_EXPLAIN_PRODUCT, py1.FINDER_LIVE_QUEST_COMM_TARGET_TYPE_MIC_COUNT, py1.FINDER_LIVE_QUEST_COMM_TARGET_TYPE_CREATE_NOTICE_COUNT};
        this.f109889t = lc.f110105e;
        int iOrdinal = style.ordinal();
        if (iOrdinal == 0) {
            viewInflate = com.tencent.mm.ui.ad.b(context).inflate(R.layout.dt_, this);
            kotlin.jvm.internal.o.f(viewInflate, "inflate(...)");
        } else if (iOrdinal == 1) {
            viewInflate = com.tencent.mm.ui.ad.b(context).inflate(R.layout.dtc, this);
            kotlin.jvm.internal.o.f(viewInflate, "inflate(...)");
        } else {
            if (iOrdinal != 2) {
                throw new oh5.j();
            }
            viewInflate = com.tencent.mm.ui.ad.b(context).inflate(R.layout.dtd, this);
            kotlin.jvm.internal.o.f(viewInflate, "inflate(...)");
        }
        this.f109877e = viewInflate;
        View viewFindViewById = viewInflate.findViewById(R.id.rv5);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        this.f109878f = viewFindViewById;
        View view = this.f109877e;
        if (view == null) {
            kotlin.jvm.internal.o.o("root");
            throw null;
        }
        View viewFindViewById2 = view.findViewById(R.id.rvh);
        kotlin.jvm.internal.o.f(viewFindViewById2, "findViewById(...)");
        this.f109880h = viewFindViewById2;
        View view2 = this.f109877e;
        if (view2 == null) {
            kotlin.jvm.internal.o.o("root");
            throw null;
        }
        View viewFindViewById3 = view2.findViewById(R.id.rvg);
        kotlin.jvm.internal.o.f(viewFindViewById3, "findViewById(...)");
        this.f109882m = (TextView) viewFindViewById3;
        View view3 = this.f109877e;
        if (view3 == null) {
            kotlin.jvm.internal.o.o("root");
            throw null;
        }
        View viewFindViewById4 = view3.findViewById(R.id.rvi);
        kotlin.jvm.internal.o.f(viewFindViewById4, "findViewById(...)");
        this.f109883n = (TextView) viewFindViewById4;
        View view4 = this.f109877e;
        if (view4 == null) {
            kotlin.jvm.internal.o.o("root");
            throw null;
        }
        View viewFindViewById5 = view4.findViewById(R.id.rvl);
        kotlin.jvm.internal.o.f(viewFindViewById5, "findViewById(...)");
        this.f109884o = (TextView) viewFindViewById5;
        View view5 = this.f109877e;
        if (view5 == null) {
            kotlin.jvm.internal.o.o("root");
            throw null;
        }
        View viewFindViewById6 = view5.findViewById(R.id.rvf);
        kotlin.jvm.internal.o.f(viewFindViewById6, "findViewById(...)");
        this.f109885p = (ProgressBar) viewFindViewById6;
        View view6 = this.f109877e;
        if (view6 == null) {
            kotlin.jvm.internal.o.o("root");
            throw null;
        }
        View viewFindViewById7 = view6.findViewById(R.id.f42048rv4);
        kotlin.jvm.internal.o.f(viewFindViewById7, "findViewById(...)");
        this.f109886q = (TextView) viewFindViewById7;
        View view7 = this.f109877e;
        if (view7 == null) {
            kotlin.jvm.internal.o.o("root");
            throw null;
        }
        this.f109887r = view7.findViewById(R.id.rve);
        View view8 = this.f109877e;
        if (view8 == null) {
            kotlin.jvm.internal.o.o("root");
            throw null;
        }
        View viewFindViewById8 = view8.findViewById(R.id.rv6);
        kotlin.jvm.internal.o.f(viewFindViewById8, "findViewById(...)");
        this.f109879g = (TextView) viewFindViewById8;
        View view9 = this.f109877e;
        if (view9 == null) {
            kotlin.jvm.internal.o.o("root");
            throw null;
        }
        View viewFindViewById9 = view9.findViewById(R.id.rvj);
        kotlin.jvm.internal.o.f(viewFindViewById9, "findViewById(...)");
        this.f109881i = (TextView) viewFindViewById9;
    }

    public void a(x15 progressItem, j76 targetItem, boolean z16, boolean z17) {
        oh5.l lVar;
        Context context;
        Context context2;
        Context context3;
        kotlin.jvm.internal.o.g(progressItem, "progressItem");
        kotlin.jvm.internal.o.g(targetItem, "targetItem");
        py1 py1VarA = py1.a(targetItem.getInteger(1));
        boolean zE = ph5.z.E(this.f109888s, py1VarA);
        LinkedList linkedList = qy.Z;
        boolean zContains = linkedList != null ? linkedList.contains(Integer.valueOf(targetItem.getInteger(1))) : false;
        com.tencent.mm.sdk.platformtools.m2.j(this.f109876d, "[setTask] type:" + targetItem.getInteger(1) + ", isSupportActionType:" + zE + ", isActionType:" + zContains, null);
        if (!zContains) {
            View view = this.f109878f;
            if (view == null) {
                kotlin.jvm.internal.o.o("actionGroup");
                throw null;
            }
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/live/view/FinderLiveTaskItemView", "setTask", "(Lcom/tencent/mm/protocal/protobuf/ProgressItem;Lcom/tencent/mm/protocal/protobuf/TargetItem;ZZ)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/finder/live/view/FinderLiveTaskItemView", "setTask", "(Lcom/tencent/mm/protocal/protobuf/ProgressItem;Lcom/tencent/mm/protocal/protobuf/TargetItem;ZZ)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            View view2 = this.f109880h;
            if (view2 == null) {
                kotlin.jvm.internal.o.o("progressGroup");
                throw null;
            }
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(0);
            Collections.reverse(arrayList2);
            ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/finder/live/view/FinderLiveTaskItemView", "setTask", "(Lcom/tencent/mm/protocal/protobuf/ProgressItem;Lcom/tencent/mm/protocal/protobuf/TargetItem;ZZ)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(view2, "com/tencent/mm/plugin/finder/live/view/FinderLiveTaskItemView", "setTask", "(Lcom/tencent/mm/protocal/protobuf/ProgressItem;Lcom/tencent/mm/protocal/protobuf/TargetItem;ZZ)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            setStatus(lc.f110105e);
            TextView textView = this.f109881i;
            if (textView == null) {
                kotlin.jvm.internal.o.o("progressTitle");
                throw null;
            }
            textView.setText(targetItem.getString(3));
            TextView textView2 = this.f109882m;
            if (textView2 == null) {
                kotlin.jvm.internal.o.o("progressCurrentTxt");
                throw null;
            }
            textView2.setText(String.valueOf(progressItem.getLong(0)));
            TextView textView3 = this.f109883n;
            if (textView3 == null) {
                kotlin.jvm.internal.o.o("progressTarget");
                throw null;
            }
            textView3.setText("/" + targetItem.getLong(0));
            TextView textView4 = this.f109884o;
            if (textView4 == null) {
                kotlin.jvm.internal.o.o("progressUnit");
                throw null;
            }
            textView4.setText(String.valueOf(targetItem.getString(4)));
            ProgressBar progressBar = this.f109885p;
            if (progressBar == null) {
                kotlin.jvm.internal.o.o("progressBar");
                throw null;
            }
            progressBar.setProgress((int) progressItem.getLong(0));
            ProgressBar progressBar2 = this.f109885p;
            if (progressBar2 != null) {
                progressBar2.setMax((int) targetItem.getLong(0));
                return;
            } else {
                kotlin.jvm.internal.o.o("progressBar");
                throw null;
            }
        }
        View view3 = this.f109878f;
        if (view3 == null) {
            kotlin.jvm.internal.o.o("actionGroup");
            throw null;
        }
        ArrayList arrayList3 = new ArrayList();
        ThreadLocal threadLocal2 = je0.c.f279565a;
        arrayList3.add(0);
        Collections.reverse(arrayList3);
        ie0.a.d(view3, arrayList3.toArray(), "com/tencent/mm/plugin/finder/live/view/FinderLiveTaskItemView", "setTask", "(Lcom/tencent/mm/protocal/protobuf/ProgressItem;Lcom/tencent/mm/protocal/protobuf/TargetItem;ZZ)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view3.setVisibility(((Integer) arrayList3.get(0)).intValue());
        ie0.a.f(view3, "com/tencent/mm/plugin/finder/live/view/FinderLiveTaskItemView", "setTask", "(Lcom/tencent/mm/protocal/protobuf/ProgressItem;Lcom/tencent/mm/protocal/protobuf/TargetItem;ZZ)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        TextView textView5 = this.f109879g;
        if (textView5 == null) {
            kotlin.jvm.internal.o.o("actionTitle");
            throw null;
        }
        textView5.setText(targetItem.getString(3));
        kotlin.jvm.internal.o.d(py1VarA);
        int iOrdinal = py1VarA.ordinal();
        if (iOrdinal != 4) {
            int i16 = R.string.mq6;
            if (iOrdinal == 15) {
                lVar = new oh5.l(Boolean.valueOf(!z17), !z17 ? getContext().getString(R.string.mpl) : getContext().getString(R.string.mq6));
            } else if (iOrdinal == 22) {
                Boolean boolValueOf = Boolean.valueOf(!z17);
                Context context4 = getContext();
                if (!z17) {
                    i16 = R.string.mpk;
                }
                lVar = new oh5.l(boolValueOf, context4.getString(i16));
            } else if (iOrdinal == 26) {
                Boolean boolValueOf2 = Boolean.valueOf(z16 && !z17);
                if (!z16 || z17) {
                    context = getContext();
                } else {
                    context = getContext();
                    i16 = R.string.mpm;
                }
                lVar = new oh5.l(boolValueOf2, context.getString(i16));
            } else if (iOrdinal == 40) {
                lVar = new oh5.l(Boolean.valueOf(!z17), !z17 ? getContext().getString(R.string.mpl) : getContext().getString(R.string.mq6));
            } else if (iOrdinal == 43) {
                Boolean boolValueOf3 = Boolean.valueOf(z16 && !z17);
                if (!z16 || z17) {
                    context2 = getContext();
                } else {
                    context2 = getContext();
                    i16 = R.string.mpn;
                }
                lVar = new oh5.l(boolValueOf3, context2.getString(i16));
            } else if (iOrdinal == 44) {
                Boolean boolValueOf4 = Boolean.valueOf(z16 && !z17);
                if (!z16 || z17) {
                    context3 = getContext();
                } else {
                    context3 = getContext();
                    i16 = R.string.mpu;
                }
                lVar = new oh5.l(boolValueOf4, context3.getString(i16));
            } else if (iOrdinal == 59) {
                lVar = new oh5.l(Boolean.valueOf(!z17), !z17 ? getContext().getString(R.string.mpl) : getContext().getString(R.string.mq6));
            } else if (iOrdinal != 60) {
                lVar = new oh5.l(Boolean.valueOf(z16), "");
            } else {
                lVar = new oh5.l(Boolean.valueOf(!z17), !z17 ? getContext().getString(R.string.mpl) : getContext().getString(R.string.mq6));
            }
        } else {
            lVar = new oh5.l(Boolean.TRUE, getContext().getString(R.string.mpj));
        }
        boolean zBooleanValue = ((Boolean) lVar.f319907d).booleanValue();
        String str = (String) lVar.f319908e;
        if (zE) {
            TextView textView6 = this.f109886q;
            if (textView6 == null) {
                kotlin.jvm.internal.o.o("actionBtn");
                throw null;
            }
            textView6.setText(str);
            setStatus(progressItem.getLong(0) >= targetItem.getLong(0) ? lc.f110107g : zBooleanValue ? lc.f110105e : lc.f110106f);
        } else {
            TextView textView7 = this.f109886q;
            if (textView7 == null) {
                kotlin.jvm.internal.o.o("actionBtn");
                throw null;
            }
            textView7.setText(getContext().getString(R.string.mpr));
            setStatus(lc.f110106f);
        }
        View view4 = this.f109880h;
        if (view4 == null) {
            kotlin.jvm.internal.o.o("progressGroup");
            throw null;
        }
        ArrayList arrayList4 = new ArrayList();
        arrayList4.add(8);
        Collections.reverse(arrayList4);
        ie0.a.d(view4, arrayList4.toArray(), "com/tencent/mm/plugin/finder/live/view/FinderLiveTaskItemView", "setTask", "(Lcom/tencent/mm/protocal/protobuf/ProgressItem;Lcom/tencent/mm/protocal/protobuf/TargetItem;ZZ)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view4.setVisibility(((Integer) arrayList4.get(0)).intValue());
        ie0.a.f(view4, "com/tencent/mm/plugin/finder/live/view/FinderLiveTaskItemView", "setTask", "(Lcom/tencent/mm/protocal/protobuf/ProgressItem;Lcom/tencent/mm/protocal/protobuf/TargetItem;ZZ)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }

    public lc getStatus() {
        return this.f109889t;
    }

    public final void setActionListener(View.OnClickListener listener) {
        kotlin.jvm.internal.o.g(listener, "listener");
        if (getStatus() == lc.f110105e) {
            TextView textView = this.f109886q;
            if (textView != null) {
                textView.setOnClickListener(listener);
                return;
            } else {
                kotlin.jvm.internal.o.o("actionBtn");
                throw null;
            }
        }
        TextView textView2 = this.f109886q;
        if (textView2 != null) {
            textView2.setOnClickListener(null);
        } else {
            kotlin.jvm.internal.o.o("actionBtn");
            throw null;
        }
    }

    public final void setDotViewVisible(boolean z16) {
        View view = this.f109887r;
        if (view == null) {
            return;
        }
        int i16 = z16 ? 0 : 8;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Integer.valueOf(i16));
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/live/view/FinderLiveTaskItemView", "setDotViewVisible", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/finder/live/view/FinderLiveTaskItemView", "setDotViewVisible", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }

    @Override // com.tencent.mm.plugin.finder.live.view.mc
    public void setStatus(lc value) {
        kotlin.jvm.internal.o.g(value, "value");
        this.f109889t = value;
        TextView textView = this.f109886q;
        if (textView == null) {
            kotlin.jvm.internal.o.o("actionBtn");
            throw null;
        }
        textView.setBackground(getContext().getResources().getDrawable(R.drawable.f38574cv2));
        View view = this.f109887r;
        if (view != null) {
            view.setBackgroundColor(getContext().getResources().getColor(R.color.UN_BW_0_Alpha_0_9));
        }
        int iOrdinal = getStatus().ordinal();
        if (iOrdinal == 0) {
            MapExpandKt.visitChild(this, new zb(this));
            View view2 = this.f109887r;
            if (view2 != null) {
                view2.setBackgroundColor(getContext().getResources().getColor(R.color.UN_BW_0_Alpha_0_3));
                return;
            }
            return;
        }
        if (iOrdinal == 1) {
            MapExpandKt.visitChild(this, new ac(this));
            TextView textView2 = this.f109882m;
            if (textView2 != null) {
                textView2.setTextColor(getContext().getResources().getColor(R.color.f35394ao));
                return;
            } else {
                kotlin.jvm.internal.o.o("progressCurrentTxt");
                throw null;
            }
        }
        if (iOrdinal == 2) {
            MapExpandKt.visitChild(this, new bc(this));
            TextView textView3 = this.f109882m;
            if (textView3 == null) {
                kotlin.jvm.internal.o.o("progressCurrentTxt");
                throw null;
            }
            textView3.setTextColor(getContext().getResources().getColor(R.color.f35394ao));
            TextView textView4 = this.f109886q;
            if (textView4 == null) {
                kotlin.jvm.internal.o.o("actionBtn");
                throw null;
            }
            textView4.setTextColor(getContext().getResources().getColor(R.color.UN_BW_0_Alpha_0_1));
            TextView textView5 = this.f109886q;
            if (textView5 != null) {
                textView5.setBackground(null);
                return;
            } else {
                kotlin.jvm.internal.o.o("actionBtn");
                throw null;
            }
        }
        if (iOrdinal != 3) {
            return;
        }
        MapExpandKt.visitChild(this, new cc(this));
        TextView textView6 = this.f109882m;
        if (textView6 == null) {
            kotlin.jvm.internal.o.o("progressCurrentTxt");
            throw null;
        }
        textView6.setTextColor(getContext().getResources().getColor(R.color.f35394ao));
        TextView textView7 = this.f109886q;
        if (textView7 == null) {
            kotlin.jvm.internal.o.o("actionBtn");
            throw null;
        }
        textView7.setTextColor(getContext().getResources().getColor(R.color.UN_BW_0_Alpha_0_1));
        TextView textView8 = this.f109886q;
        if (textView8 == null) {
            kotlin.jvm.internal.o.o("actionBtn");
            throw null;
        }
        textView8.setText(getContext().getString(R.string.mpf));
        TextView textView9 = this.f109886q;
        if (textView9 != null) {
            textView9.setBackground(null);
        } else {
            kotlin.jvm.internal.o.o("actionBtn");
            throw null;
        }
    }
}
