package com.tencent.mm.plugin.finder.convert;

import android.content.Context;
import android.graphics.Point;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.tencent.mm.R;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedList;
import wq4.nn2;
import wq4.t92;
import wq4.tm0;

/* loaded from: classes2.dex */
public final class v5 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ w5 f99062d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ View f99063e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ t92 f99064f;

    public v5(w5 w5Var, View view, t92 t92Var) {
        this.f99062d = w5Var;
        this.f99063e = view;
        this.f99064f = t92Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i16;
        View decorView;
        String string;
        int i17;
        ImageView imageView;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/convert/FinderFeedCommentHeaderConvert$showFeedRecordTips$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        Context context = this.f99063e.getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        this.f99062d.getClass();
        View viewInflate = LayoutInflater.from(context).inflate(R.layout.e3c, (ViewGroup) null, false);
        o9.i iVar = new o9.i(context, R.style.do_res_0x7f1100fe);
        iVar.setContentView(viewInflate);
        ViewGroup.LayoutParams layoutParams = viewInflate.getLayoutParams();
        int iC = com.tencent.mm.ui.nk.c(context);
        Point pointB = com.tencent.mm.ui.nk.b(com.tencent.mm.sdk.platformtools.a3.f181960a);
        int i18 = pointB.x;
        int i19 = pointB.y;
        System.nanoTime();
        boolean z16 = com.tencent.mm.ui.oj.y() || com.tencent.mm.ui.oj.Q() || com.tencent.mm.ui.oj.A();
        String str = com.tencent.mm.sdk.platformtools.z.f182616a;
        if (z16) {
            i16 = i19 - iC;
        } else {
            if (i19 >= i18) {
                i18 = i19;
            }
            i16 = i18 - iC;
        }
        layoutParams.height = (int) (i16 * eo2.a.f222480a.a(context));
        viewInflate.setLayoutParams(layoutParams);
        TextView textView = (TextView) viewInflate.findViewById(R.id.sy7);
        if (textView != null) {
            com.tencent.mm.ui.sj.a(textView);
        }
        View viewFindViewById = viewInflate.findViewById(R.id.sy5);
        if (viewFindViewById != null) {
            viewFindViewById.setOnClickListener(new t5(iVar));
        }
        LinearLayout linearLayout = (LinearLayout) viewInflate.findViewById(R.id.sy6);
        if (linearLayout != null) {
            linearLayout.addView(new View(linearLayout.getContext()), new LinearLayout.LayoutParams(-1, linearLayout.getContext().getResources().getDimensionPixelSize(R.dimen.f36526d7)));
            tm0 tm0Var = (tm0) this.f99064f.getCustom(0);
            if (tm0Var != null) {
                LinkedList list = tm0Var.getList(6);
                kotlin.jvm.internal.o.f(list, "getShort_title(...)");
                nn2 nn2Var = (nn2) ph5.n0.X(list);
                String string2 = nn2Var != null ? nn2Var.getString(0) : null;
                String str2 = "";
                if (string2 == null) {
                    string2 = "";
                }
                boolean z17 = string2.length() > 0;
                Context context2 = linearLayout.getContext();
                kotlin.jvm.internal.o.f(context2, "getContext(...)");
                View viewInflate2 = LayoutInflater.from(context2).inflate(R.layout.e3b, (ViewGroup) null, false);
                String string3 = tm0Var.getString(1);
                boolean z18 = string3 == null || string3.length() == 0;
                b32.l lVar = b32.l.f11570a;
                if (!z18 && (imageView = (ImageView) viewInflate2.findViewById(R.id.sxu)) != null) {
                    ((pp2.f5) bv4.n0.c(pp2.f5.class)).getClass();
                    pp2.w7.c(lVar, tm0Var.getString(1) + tm0Var.getString(2), imageView, null, 4, null);
                }
                String string4 = tm0Var.getString(9);
                if (!(string4 == null || string4.length() == 0)) {
                    ImageView imageView2 = (ImageView) viewInflate2.findViewById(R.id.sxy);
                    if (imageView2 != null) {
                        ((pp2.f5) bv4.n0.c(pp2.f5.class)).getClass();
                        String str3 = tm0Var.getString(9) + tm0Var.getString(10);
                        i17 = R.id.sxy;
                        pp2.w7.c(lVar, str3, imageView2, null, 4, null);
                    } else {
                        i17 = R.id.sxy;
                    }
                    View viewFindViewById2 = viewInflate2.findViewById(i17);
                    if (viewFindViewById2 != null) {
                        ArrayList arrayList2 = new ArrayList();
                        ThreadLocal threadLocal = je0.c.f279565a;
                        arrayList2.add(0);
                        Collections.reverse(arrayList2);
                        ie0.a.d(viewFindViewById2, arrayList2.toArray(), "com/tencent/mm/plugin/finder/convert/FinderFeedCommentHeaderConvert", "getFeedRecordContentView", "(Landroid/content/Context;Lcom/tencent/mm/protocal/protobuf/FeedRecord;Z)Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
                        viewFindViewById2.setVisibility(((Integer) arrayList2.get(0)).intValue());
                        ie0.a.f(viewFindViewById2, "com/tencent/mm/plugin/finder/convert/FinderFeedCommentHeaderConvert", "getFeedRecordContentView", "(Landroid/content/Context;Lcom/tencent/mm/protocal/protobuf/FeedRecord;Z)Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    }
                    View viewFindViewById3 = viewInflate2.findViewById(R.id.sxz);
                    if (viewFindViewById3 != null) {
                        ArrayList arrayList3 = new ArrayList();
                        ThreadLocal threadLocal2 = je0.c.f279565a;
                        arrayList3.add(0);
                        Collections.reverse(arrayList3);
                        ie0.a.d(viewFindViewById3, arrayList3.toArray(), "com/tencent/mm/plugin/finder/convert/FinderFeedCommentHeaderConvert", "getFeedRecordContentView", "(Landroid/content/Context;Lcom/tencent/mm/protocal/protobuf/FeedRecord;Z)Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
                        viewFindViewById3.setVisibility(((Integer) arrayList3.get(0)).intValue());
                        ie0.a.f(viewFindViewById3, "com/tencent/mm/plugin/finder/convert/FinderFeedCommentHeaderConvert", "getFeedRecordContentView", "(Landroid/content/Context;Lcom/tencent/mm/protocal/protobuf/FeedRecord;Z)Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    }
                    View viewFindViewById4 = viewInflate2.findViewById(R.id.sxt);
                    if (viewFindViewById4 != null) {
                        ArrayList arrayList4 = new ArrayList();
                        ThreadLocal threadLocal3 = je0.c.f279565a;
                        arrayList4.add(0);
                        Collections.reverse(arrayList4);
                        ie0.a.d(viewFindViewById4, arrayList4.toArray(), "com/tencent/mm/plugin/finder/convert/FinderFeedCommentHeaderConvert", "getFeedRecordContentView", "(Landroid/content/Context;Lcom/tencent/mm/protocal/protobuf/FeedRecord;Z)Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
                        viewFindViewById4.setVisibility(((Integer) arrayList4.get(0)).intValue());
                        ie0.a.f(viewFindViewById4, "com/tencent/mm/plugin/finder/convert/FinderFeedCommentHeaderConvert", "getFeedRecordContentView", "(Landroid/content/Context;Lcom/tencent/mm/protocal/protobuf/FeedRecord;Z)Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    }
                    View viewFindViewById5 = viewInflate2.findViewById(R.id.sxw);
                    if (viewFindViewById5 != null) {
                        ArrayList arrayList5 = new ArrayList();
                        ThreadLocal threadLocal4 = je0.c.f279565a;
                        arrayList5.add(0);
                        Collections.reverse(arrayList5);
                        ie0.a.d(viewFindViewById5, arrayList5.toArray(), "com/tencent/mm/plugin/finder/convert/FinderFeedCommentHeaderConvert", "getFeedRecordContentView", "(Landroid/content/Context;Lcom/tencent/mm/protocal/protobuf/FeedRecord;Z)Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
                        viewFindViewById5.setVisibility(((Integer) arrayList5.get(0)).intValue());
                        ie0.a.f(viewFindViewById5, "com/tencent/mm/plugin/finder/convert/FinderFeedCommentHeaderConvert", "getFeedRecordContentView", "(Landroid/content/Context;Lcom/tencent/mm/protocal/protobuf/FeedRecord;Z)Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    }
                }
                TextView textView2 = (TextView) viewInflate2.findViewById(R.id.sxx);
                if (textView2 != null) {
                    String string5 = tm0Var.getString(0);
                    if (string5 == null) {
                        string5 = "";
                    }
                    textView2.setText(string5);
                }
                LinkedList list2 = tm0Var.getList(6);
                kotlin.jvm.internal.o.f(list2, "getShort_title(...)");
                nn2 nn2Var2 = (nn2) ph5.n0.X(list2);
                if (nn2Var2 != null && (string = nn2Var2.getString(0)) != null) {
                    str2 = string;
                }
                if (z17) {
                    if (str2.length() > 0) {
                        TextView textView3 = (TextView) viewInflate2.findViewById(R.id.f41070sy0);
                        if (textView3 != null) {
                            textView3.setVisibility(0);
                            textView3.setText(str2);
                        }
                        View viewFindViewById6 = viewInflate2.findViewById(R.id.sy8);
                        if (viewFindViewById6 != null) {
                            ArrayList arrayList6 = new ArrayList();
                            ThreadLocal threadLocal5 = je0.c.f279565a;
                            arrayList6.add(0);
                            Collections.reverse(arrayList6);
                            ie0.a.d(viewFindViewById6, arrayList6.toArray(), "com/tencent/mm/plugin/finder/convert/FinderFeedCommentHeaderConvert", "getFeedRecordContentView", "(Landroid/content/Context;Lcom/tencent/mm/protocal/protobuf/FeedRecord;Z)Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
                            viewFindViewById6.setVisibility(((Integer) arrayList6.get(0)).intValue());
                            ie0.a.f(viewFindViewById6, "com/tencent/mm/plugin/finder/convert/FinderFeedCommentHeaderConvert", "getFeedRecordContentView", "(Landroid/content/Context;Lcom/tencent/mm/protocal/protobuf/FeedRecord;Z)Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
                        }
                    }
                }
                TextView textView4 = (TextView) viewInflate2.findViewById(R.id.f41071sy1);
                if (textView4 != null) {
                    textView4.setText(com.tencent.mm.plugin.finder.assist.w2.k(context2, tm0Var.getInteger(7) * 1000));
                }
                linearLayout.addView(viewInflate2, 0);
            }
        }
        Object parent = viewInflate.getParent();
        kotlin.jvm.internal.o.e(parent, "null cannot be cast to non-null type android.view.View");
        BottomSheetBehavior bottomSheetBehaviorY = BottomSheetBehavior.y((View) parent);
        Window window = iVar.getWindow();
        if (window != null) {
            window.setDimAmount(0.5f);
        }
        Window window2 = iVar.getWindow();
        if (window2 != null && (decorView = window2.getDecorView()) != null) {
            decorView.setBackgroundResource(R.drawable.ayr);
        }
        iVar.setOnShowListener(new u5(bottomSheetBehaviorY));
        iVar.show();
        ie0.a.h(this, "com/tencent/mm/plugin/finder/convert/FinderFeedCommentHeaderConvert$showFeedRecordTips$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
