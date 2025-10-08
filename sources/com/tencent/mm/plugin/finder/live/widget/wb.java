package com.tencent.mm.plugin.finder.live.widget;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.ui.widget.MMSwitchBtn;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes3.dex */
public final class wb extends z7 {

    /* renamed from: p, reason: collision with root package name */
    public static final kb f113515p = new kb(null);

    /* renamed from: h, reason: collision with root package name */
    public final ViewGroup f113516h;

    /* renamed from: i, reason: collision with root package name */
    public final tb2.e f113517i;

    /* renamed from: m, reason: collision with root package name */
    public final String f113518m;

    /* renamed from: n, reason: collision with root package name */
    public View f113519n;

    /* renamed from: o, reason: collision with root package name */
    public com.tencent.mm.plugin.finder.view.mi f113520o;

    /* JADX WARN: Illegal instructions before constructor call */
    public wb(ViewGroup container, tb2.e buContext) {
        kotlin.jvm.internal.o.g(container, "container");
        kotlin.jvm.internal.o.g(buContext, "buContext");
        Context context = container.getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        super(context);
        this.f113516h = container;
        this.f113517i = buContext;
        this.f113518m = "FinderLiveCommentDanmakuSettingWidget";
    }

    public static final boolean b(wb wbVar) {
        MMSwitchBtn mMSwitchBtn;
        View view = wbVar.f113519n;
        return (view == null || (mMSwitchBtn = (MMSwitchBtn) view.findViewById(R.id.cq9)) == null || !mMSwitchBtn.f197967x) ? false : true;
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x004e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void c(com.tencent.mm.plugin.finder.live.widget.wb r5, boolean r6, boolean r7, int r8, java.lang.Object r9) {
        /*
            r9 = r8 & 1
            r0 = 0
            if (r9 == 0) goto L6
            r6 = r0
        L6:
            r9 = 2
            r8 = r8 & r9
            r1 = 1
            if (r8 == 0) goto Lc
            r7 = r1
        Lc:
            android.view.View r8 = r5.f113519n
            if (r8 == 0) goto Lba
            if (r6 == 0) goto L8e
            com.tencent.mm.plugin.finder.view.mi r6 = r5.f113520o
            if (r6 == 0) goto L93
            com.tencent.mm.plugin.finder.live.widget.lb r2 = new com.tencent.mm.plugin.finder.live.widget.lb
            r2.<init>(r8)
            android.animation.ObjectAnimator r3 = r6.f124644c
            if (r3 == 0) goto L4e
            java.lang.Object r3 = r3.getTarget()
            boolean r4 = r3 instanceof android.view.View
            if (r4 == 0) goto L2a
            android.view.View r3 = (android.view.View) r3
            goto L2b
        L2a:
            r3 = 0
        L2b:
            boolean r3 = kotlin.jvm.internal.o.b(r3, r8)
            if (r3 == 0) goto L4e
            java.lang.StringBuilder r9 = new java.lang.StringBuilder
            java.lang.String r1 = "slideToRightAnim view:"
            r9.<init>(r1)
            int r1 = r8.hashCode()
            r9.append(r1)
            java.lang.String r1 = " reuseAnim"
            r9.append(r1)
            java.lang.String r9 = r9.toString()
            java.lang.String r1 = "FinderLiveSlideAnimHelper"
            r6.a(r1, r9)
            goto L7e
        L4e:
            android.content.Context r3 = com.tencent.mm.sdk.platformtools.a3.f181960a
            android.graphics.Point r3 = com.tencent.mm.ui.nk.b(r3)
            int r3 = r3.x
            float r3 = (float) r3
            float[] r9 = new float[r9]
            r4 = 0
            r9[r0] = r4
            r9[r1] = r3
            java.lang.String r1 = "translationX"
            android.animation.ObjectAnimator r9 = android.animation.ObjectAnimator.ofFloat(r8, r1, r9)
            r6.f124644c = r9
            com.tencent.mm.plugin.finder.view.li r1 = r6.f124645d
            if (r1 != 0) goto L6f
            com.tencent.mm.plugin.finder.view.li r1 = new com.tencent.mm.plugin.finder.view.li
            r1.<init>()
        L6f:
            r6.f124645d = r1
            if (r9 == 0) goto L76
            r9.addListener(r1)
        L76:
            android.animation.ObjectAnimator r9 = r6.f124644c
            if (r9 != 0) goto L7b
            goto L7e
        L7b:
            r9.setTarget(r8)
        L7e:
            com.tencent.mm.plugin.finder.view.li r9 = r6.f124645d
            if (r9 == 0) goto L86
            r9.f124580d = r8
            r9.f124581e = r2
        L86:
            android.animation.ObjectAnimator r6 = r6.f124644c
            if (r6 == 0) goto L93
            r6.start()
            goto L93
        L8e:
            md2.k4 r6 = md2.k4.f304092a
            r6.Q2(r8)
        L93:
            if (r7 == 0) goto Lba
            tb2.e r6 = r5.f113517i
            java.lang.Class<zd2.v0> r7 = zd2.v0.class
            androidx.lifecycle.c1 r6 = r6.a(r7)
            zd2.v0 r6 = (zd2.v0) r6
            r6.D1 = r0
            android.os.Bundle r6 = new android.os.Bundle
            r6.<init>()
            java.lang.String r7 = "PARAM_FINDER_LIVE_SCREEN_CLEAR"
            r6.putBoolean(r7, r0)
            com.tencent.mm.plugin.finder.live.plugin.i r5 = r5.getBasePlugin()
            if (r5 == 0) goto Lba
            com.tencent.mm.plugin.finder.live.view.k0 r5 = r5.R0()
            aj0.b r7 = aj0.b.S2
            r5.statusChange(r7, r6)
        Lba:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.live.widget.wb.c(com.tencent.mm.plugin.finder.live.widget.wb, boolean, boolean, int, java.lang.Object):void");
    }

    public final void d(boolean z16) {
        zd2.v1 v1Var;
        zd2.t1 t1Var;
        tb2.e eVar = this.f113517i;
        zd2.q1 q1VarE3 = ((zd2.b2) eVar.a(zd2.b2.class)).E3();
        if (q1VarE3 != null && (t1Var = q1VarE3.f444010c.f444047a) != null) {
            e(z16, t1Var);
        }
        zd2.q1 q1VarE32 = ((zd2.b2) eVar.a(zd2.b2.class)).E3();
        if (q1VarE32 == null || (v1Var = q1VarE32.f444010c.f444048b) == null) {
            return;
        }
        f(z16, v1Var);
    }

    public final void e(boolean z16, zd2.t1 t1Var) {
        View viewFindViewById;
        TextView textView;
        TextView textView2;
        TextView textView3;
        TextView textView4;
        TextView textView5;
        TextView textView6;
        TextView textView7;
        TextView textView8;
        TextView textView9;
        if (!z16 || zd2.b2.G.c()) {
            View view = this.f113519n;
            View viewFindViewById2 = view != null ? view.findViewById(R.id.li8) : null;
            if (viewFindViewById2 != null) {
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(8);
                Collections.reverse(arrayList);
                ie0.a.d(viewFindViewById2, arrayList.toArray(), "com/tencent/mm/plugin/finder/live/widget/FinderLiveCommentDanmakuSettingWidget", "updateDanmakuRange", "(ZLcom/tencent/mm/plugin/finder/live/viewmodel/data/business/LiveDanmakuSlice$DanmakuRange;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                viewFindViewById2.setVisibility(((Integer) arrayList.get(0)).intValue());
                ie0.a.f(viewFindViewById2, "com/tencent/mm/plugin/finder/live/widget/FinderLiveCommentDanmakuSettingWidget", "updateDanmakuRange", "(ZLcom/tencent/mm/plugin/finder/live/viewmodel/data/business/LiveDanmakuSlice$DanmakuRange;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
            View view2 = this.f113519n;
            viewFindViewById = view2 != null ? view2.findViewById(R.id.li7) : null;
            if (viewFindViewById == null) {
                return;
            }
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList2.add(8);
            Collections.reverse(arrayList2);
            ie0.a.d(viewFindViewById, arrayList2.toArray(), "com/tencent/mm/plugin/finder/live/widget/FinderLiveCommentDanmakuSettingWidget", "updateDanmakuRange", "(ZLcom/tencent/mm/plugin/finder/live/viewmodel/data/business/LiveDanmakuSlice$DanmakuRange;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/finder/live/widget/FinderLiveCommentDanmakuSettingWidget", "updateDanmakuRange", "(ZLcom/tencent/mm/plugin/finder/live/viewmodel/data/business/LiveDanmakuSlice$DanmakuRange;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            return;
        }
        View view3 = this.f113519n;
        View viewFindViewById3 = view3 != null ? view3.findViewById(R.id.li8) : null;
        if (viewFindViewById3 != null) {
            ArrayList arrayList3 = new ArrayList();
            ThreadLocal threadLocal3 = je0.c.f279565a;
            arrayList3.add(0);
            Collections.reverse(arrayList3);
            ie0.a.d(viewFindViewById3, arrayList3.toArray(), "com/tencent/mm/plugin/finder/live/widget/FinderLiveCommentDanmakuSettingWidget", "updateDanmakuRange", "(ZLcom/tencent/mm/plugin/finder/live/viewmodel/data/business/LiveDanmakuSlice$DanmakuRange;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById3.setVisibility(((Integer) arrayList3.get(0)).intValue());
            ie0.a.f(viewFindViewById3, "com/tencent/mm/plugin/finder/live/widget/FinderLiveCommentDanmakuSettingWidget", "updateDanmakuRange", "(ZLcom/tencent/mm/plugin/finder/live/viewmodel/data/business/LiveDanmakuSlice$DanmakuRange;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        View view4 = this.f113519n;
        viewFindViewById = view4 != null ? view4.findViewById(R.id.li7) : null;
        if (viewFindViewById != null) {
            ArrayList arrayList4 = new ArrayList();
            ThreadLocal threadLocal4 = je0.c.f279565a;
            arrayList4.add(0);
            Collections.reverse(arrayList4);
            ie0.a.d(viewFindViewById, arrayList4.toArray(), "com/tencent/mm/plugin/finder/live/widget/FinderLiveCommentDanmakuSettingWidget", "updateDanmakuRange", "(ZLcom/tencent/mm/plugin/finder/live/viewmodel/data/business/LiveDanmakuSlice$DanmakuRange;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById.setVisibility(((Integer) arrayList4.get(0)).intValue());
            ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/finder/live/widget/FinderLiveCommentDanmakuSettingWidget", "updateDanmakuRange", "(ZLcom/tencent/mm/plugin/finder/live/viewmodel/data/business/LiveDanmakuSlice$DanmakuRange;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        int iOrdinal = t1Var.ordinal();
        if (iOrdinal == 0) {
            View view5 = this.f113519n;
            if (view5 != null && (textView3 = (TextView) view5.findViewById(R.id.li9)) != null) {
                textView3.setTextColor(textView3.getContext().getResources().getColor(R.color.f35393an));
                textView3.setBackgroundResource(R.drawable.a0z);
            }
            View view6 = this.f113519n;
            if (view6 != null && (textView2 = (TextView) view6.findViewById(R.id.li6)) != null) {
                textView2.setTextColor(textView2.getContext().getResources().getColor(R.color.BW_100_Alpha_0_5));
                textView2.setBackgroundResource(R.drawable.a7s);
            }
            View view7 = this.f113519n;
            if (view7 == null || (textView = (TextView) view7.findViewById(R.id.f42818li4)) == null) {
                return;
            }
            textView.setTextColor(textView.getContext().getResources().getColor(R.color.BW_100_Alpha_0_5));
            textView.setBackgroundResource(R.drawable.a7s);
            return;
        }
        if (iOrdinal == 1) {
            View view8 = this.f113519n;
            if (view8 != null && (textView6 = (TextView) view8.findViewById(R.id.li9)) != null) {
                textView6.setTextColor(textView6.getContext().getResources().getColor(R.color.BW_100_Alpha_0_5));
                textView6.setBackgroundResource(R.drawable.a7s);
            }
            View view9 = this.f113519n;
            if (view9 != null && (textView5 = (TextView) view9.findViewById(R.id.li6)) != null) {
                textView5.setTextColor(textView5.getContext().getResources().getColor(R.color.f35393an));
                textView5.setBackgroundResource(R.drawable.a0z);
            }
            View view10 = this.f113519n;
            if (view10 == null || (textView4 = (TextView) view10.findViewById(R.id.f42818li4)) == null) {
                return;
            }
            textView4.setTextColor(textView4.getContext().getResources().getColor(R.color.BW_100_Alpha_0_5));
            textView4.setBackgroundResource(R.drawable.a7s);
            return;
        }
        if (iOrdinal != 2) {
            return;
        }
        View view11 = this.f113519n;
        if (view11 != null && (textView9 = (TextView) view11.findViewById(R.id.li9)) != null) {
            textView9.setTextColor(textView9.getContext().getResources().getColor(R.color.BW_100_Alpha_0_5));
            textView9.setBackgroundResource(R.drawable.a7s);
        }
        View view12 = this.f113519n;
        if (view12 != null && (textView8 = (TextView) view12.findViewById(R.id.li6)) != null) {
            textView8.setTextColor(textView8.getContext().getResources().getColor(R.color.BW_100_Alpha_0_5));
            textView8.setBackgroundResource(R.drawable.a7s);
        }
        View view13 = this.f113519n;
        if (view13 == null || (textView7 = (TextView) view13.findViewById(R.id.f42818li4)) == null) {
            return;
        }
        textView7.setTextColor(textView7.getContext().getResources().getColor(R.color.f35393an));
        textView7.setBackgroundResource(R.drawable.a0z);
    }

    public final void f(boolean z16, zd2.v1 v1Var) {
        View viewFindViewById;
        TextView textView;
        TextView textView2;
        TextView textView3;
        TextView textView4;
        TextView textView5;
        TextView textView6;
        TextView textView7;
        TextView textView8;
        TextView textView9;
        if (!z16) {
            View view = this.f113519n;
            View viewFindViewById2 = view != null ? view.findViewById(R.id.oiq) : null;
            if (viewFindViewById2 != null) {
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(8);
                Collections.reverse(arrayList);
                ie0.a.d(viewFindViewById2, arrayList.toArray(), "com/tencent/mm/plugin/finder/live/widget/FinderLiveCommentDanmakuSettingWidget", "updateDanmakuTrans", "(ZLcom/tencent/mm/plugin/finder/live/viewmodel/data/business/LiveDanmakuSlice$DanmakuTrans;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                viewFindViewById2.setVisibility(((Integer) arrayList.get(0)).intValue());
                ie0.a.f(viewFindViewById2, "com/tencent/mm/plugin/finder/live/widget/FinderLiveCommentDanmakuSettingWidget", "updateDanmakuTrans", "(ZLcom/tencent/mm/plugin/finder/live/viewmodel/data/business/LiveDanmakuSlice$DanmakuTrans;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
            View view2 = this.f113519n;
            viewFindViewById = view2 != null ? view2.findViewById(R.id.oix) : null;
            if (viewFindViewById == null) {
                return;
            }
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList2.add(8);
            Collections.reverse(arrayList2);
            ie0.a.d(viewFindViewById, arrayList2.toArray(), "com/tencent/mm/plugin/finder/live/widget/FinderLiveCommentDanmakuSettingWidget", "updateDanmakuTrans", "(ZLcom/tencent/mm/plugin/finder/live/viewmodel/data/business/LiveDanmakuSlice$DanmakuTrans;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/finder/live/widget/FinderLiveCommentDanmakuSettingWidget", "updateDanmakuTrans", "(ZLcom/tencent/mm/plugin/finder/live/viewmodel/data/business/LiveDanmakuSlice$DanmakuTrans;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            return;
        }
        View view3 = this.f113519n;
        View viewFindViewById3 = view3 != null ? view3.findViewById(R.id.oiq) : null;
        if (viewFindViewById3 != null) {
            ArrayList arrayList3 = new ArrayList();
            ThreadLocal threadLocal3 = je0.c.f279565a;
            arrayList3.add(0);
            Collections.reverse(arrayList3);
            ie0.a.d(viewFindViewById3, arrayList3.toArray(), "com/tencent/mm/plugin/finder/live/widget/FinderLiveCommentDanmakuSettingWidget", "updateDanmakuTrans", "(ZLcom/tencent/mm/plugin/finder/live/viewmodel/data/business/LiveDanmakuSlice$DanmakuTrans;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById3.setVisibility(((Integer) arrayList3.get(0)).intValue());
            ie0.a.f(viewFindViewById3, "com/tencent/mm/plugin/finder/live/widget/FinderLiveCommentDanmakuSettingWidget", "updateDanmakuTrans", "(ZLcom/tencent/mm/plugin/finder/live/viewmodel/data/business/LiveDanmakuSlice$DanmakuTrans;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        View view4 = this.f113519n;
        viewFindViewById = view4 != null ? view4.findViewById(R.id.oix) : null;
        if (viewFindViewById != null) {
            ArrayList arrayList4 = new ArrayList();
            ThreadLocal threadLocal4 = je0.c.f279565a;
            arrayList4.add(0);
            Collections.reverse(arrayList4);
            ie0.a.d(viewFindViewById, arrayList4.toArray(), "com/tencent/mm/plugin/finder/live/widget/FinderLiveCommentDanmakuSettingWidget", "updateDanmakuTrans", "(ZLcom/tencent/mm/plugin/finder/live/viewmodel/data/business/LiveDanmakuSlice$DanmakuTrans;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById.setVisibility(((Integer) arrayList4.get(0)).intValue());
            ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/finder/live/widget/FinderLiveCommentDanmakuSettingWidget", "updateDanmakuTrans", "(ZLcom/tencent/mm/plugin/finder/live/viewmodel/data/business/LiveDanmakuSlice$DanmakuTrans;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        int iOrdinal = v1Var.ordinal();
        if (iOrdinal == 0) {
            View view5 = this.f113519n;
            if (view5 != null && (textView3 = (TextView) view5.findViewById(R.id.oiy)) != null) {
                textView3.setTextColor(textView3.getContext().getResources().getColor(R.color.BW_100_Alpha_0_5));
                textView3.setBackgroundResource(R.drawable.a7s);
            }
            View view6 = this.f113519n;
            if (view6 != null && (textView2 = (TextView) view6.findViewById(R.id.oit)) != null) {
                textView2.setTextColor(textView2.getContext().getResources().getColor(R.color.BW_100_Alpha_0_5));
                textView2.setBackgroundResource(R.drawable.a7s);
            }
            View view7 = this.f113519n;
            if (view7 == null || (textView = (TextView) view7.findViewById(R.id.ois)) == null) {
                return;
            }
            textView.setTextColor(textView.getContext().getResources().getColor(R.color.f35393an));
            textView.setBackgroundResource(R.drawable.a0z);
            return;
        }
        if (iOrdinal == 1) {
            View view8 = this.f113519n;
            if (view8 != null && (textView6 = (TextView) view8.findViewById(R.id.oiy)) != null) {
                textView6.setTextColor(textView6.getContext().getResources().getColor(R.color.BW_100_Alpha_0_5));
                textView6.setBackgroundResource(R.drawable.a7s);
            }
            View view9 = this.f113519n;
            if (view9 != null && (textView5 = (TextView) view9.findViewById(R.id.oit)) != null) {
                textView5.setTextColor(textView5.getContext().getResources().getColor(R.color.f35393an));
                textView5.setBackgroundResource(R.drawable.a0z);
            }
            View view10 = this.f113519n;
            if (view10 == null || (textView4 = (TextView) view10.findViewById(R.id.ois)) == null) {
                return;
            }
            textView4.setTextColor(textView4.getContext().getResources().getColor(R.color.BW_100_Alpha_0_5));
            textView4.setBackgroundResource(R.drawable.a7s);
            return;
        }
        if (iOrdinal != 2) {
            return;
        }
        View view11 = this.f113519n;
        if (view11 != null && (textView9 = (TextView) view11.findViewById(R.id.oiy)) != null) {
            textView9.setTextColor(textView9.getContext().getResources().getColor(R.color.f35393an));
            textView9.setBackgroundResource(R.drawable.a0z);
        }
        View view12 = this.f113519n;
        if (view12 != null && (textView8 = (TextView) view12.findViewById(R.id.oit)) != null) {
            textView8.setTextColor(textView8.getContext().getResources().getColor(R.color.BW_100_Alpha_0_5));
            textView8.setBackgroundResource(R.drawable.a7s);
        }
        View view13 = this.f113519n;
        if (view13 == null || (textView7 = (TextView) view13.findViewById(R.id.ois)) == null) {
            return;
        }
        textView7.setTextColor(textView7.getContext().getResources().getColor(R.color.BW_100_Alpha_0_5));
        textView7.setBackgroundResource(R.drawable.a7s);
    }

    public final tb2.e getBuContext() {
        return this.f113517i;
    }

    public final ViewGroup getContainer() {
        return this.f113516h;
    }

    public final String getTAG() {
        return this.f113518m;
    }
}
