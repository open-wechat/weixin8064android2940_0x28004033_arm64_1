package com.tencent.mm.plugin.finder.viewmodel.component;

import android.content.Context;
import android.content.res.Resources;
import android.util.DisplayMetrics;
import android.view.Display;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.view.FinderEdgeTransparentView;
import com.tencent.mm.plugin.finder.viewmodel.teenmode.FinderTeenModeLimitVM;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import java.util.ArrayList;
import java.util.Collections;
import java.util.WeakHashMap;

/* loaded from: classes2.dex */
public final class yi extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ fl f128397d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yi(fl flVar) {
        super(0);
        this.f128397d = flVar;
    }

    @Override // di5.a
    public Object invoke() throws Resources.NotFoundException {
        ViewGroup.LayoutParams layoutParams;
        fl flVar = this.f128397d;
        View viewInflate = com.tencent.mm.ui.ad.b(flVar.getActivity()).inflate(R.layout.ak9, (ViewGroup) null);
        TextView textView = (TextView) viewInflate.findViewById(R.id.eh9);
        if (textView != null) {
            int iC3 = ((FinderTeenModeLimitVM) d05.u.f207372a.e(pp2.f5.class).a(FinderTeenModeLimitVM.class)).C3();
            String string = flVar.getActivity().getString(R.string.d0q);
            kotlin.jvm.internal.o.f(string, "getString(...)");
            if (iC3 > 0) {
                StringBuilder sb6 = new StringBuilder();
                sb6.append(string);
                sb6.append(" \u00b7 ");
                sb6.append(iC3 >= 18 ? flVar.getActivity().getString(R.string.js9) : flVar.getActivity().getString(R.string.js8, Integer.valueOf(iC3)));
                textView.setText(sb6.toString());
            } else if (iC3 == 0) {
                textView.setText(string + " \u00b7 " + flVar.getActivity().getString(R.string.js_));
            } else {
                textView.setText(string);
            }
            h12.f fVar = h12.f.f257991a;
            Context context = com.tencent.mm.sdk.platformtools.a3.f181960a;
            kotlin.jvm.internal.o.f(context, "getContext(...)");
            textView.setTextSize(1, fVar.c(context, 14.0f, false));
            Context context2 = com.tencent.mm.sdk.platformtools.a3.f181960a;
            kotlin.jvm.internal.o.f(context2, "getContext(...)");
            textView.setMaxWidth((int) fVar.c(context2, flVar.getActivity().getResources().getDimension(R.dimen.f36504cl), false));
        }
        FrameLayout frameLayout = (FrameLayout) flVar.findViewById(R.id.e5c);
        if (frameLayout != null) {
            View viewFindViewById = flVar.findViewById(R.id.e5b);
            FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-2, (viewFindViewById == null || (layoutParams = viewFindViewById.getLayoutParams()) == null) ? -1 : layoutParams.height - com.tencent.mm.ui.nk.h(flVar.getActivity()));
            layoutParams2.gravity = 8388693;
            Context context3 = com.tencent.mm.sdk.platformtools.a3.f181960a;
            kotlin.jvm.internal.o.f(context3, "getContext(...)");
            float dimension = flVar.getActivity().getResources().getDimension(R.dimen.f36539dj);
            Object systemService = context3.getSystemService("window");
            kotlin.jvm.internal.o.e(systemService, "null cannot be cast to non-null type android.view.WindowManager");
            DisplayMetrics displayMetrics = new DisplayMetrics();
            Display defaultDisplay = ((WindowManager) systemService).getDefaultDisplay();
            if (defaultDisplay != null) {
                defaultDisplay.getMetrics(displayMetrics);
            }
            layoutParams2.setMarginEnd((int) ((dimension * displayMetrics.density) / context3.getResources().getDisplayMetrics().density));
            frameLayout.addView(viewInflate, layoutParams2);
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            float width = 0.0f;
            arrayList.add(Float.valueOf(0.0f));
            Collections.reverse(arrayList);
            ie0.a.d(viewInflate, arrayList.toArray(), "com/tencent/mm/plugin/finder/viewmodel/component/FinderHomeActionBarUIC", "showTeenModeAnimLayout", "()V", "android/view/View_EXEC_", "setAlpha", "(F)V");
            viewInflate.setAlpha(((Float) arrayList.get(0)).floatValue());
            ie0.a.f(viewInflate, "com/tencent/mm/plugin/finder/viewmodel/component/FinderHomeActionBarUIC", "showTeenModeAnimLayout", "()V", "android/view/View_EXEC_", "setAlpha", "(F)V");
            WeakHashMap weakHashMap = g4.o1.f235921a;
            if (!g4.a1.c(viewInflate) || viewInflate.isLayoutRequested()) {
                viewInflate.addOnLayoutChangeListener(new cl(flVar, viewInflate, frameLayout));
            } else {
                WeImageView weImageView = (WeImageView) flVar.findViewById(R.id.nzl);
                if (weImageView != null) {
                    weImageView.setIconColor(-1);
                }
                View viewFindViewById2 = flVar.findViewById(R.id.nzm);
                if (viewFindViewById2 != null) {
                    ArrayList arrayList2 = new ArrayList();
                    arrayList2.add(Float.valueOf(0.5f));
                    Collections.reverse(arrayList2);
                    ie0.a.d(viewFindViewById2, arrayList2.toArray(), "com/tencent/mm/plugin/finder/viewmodel/component/FinderHomeActionBarUIC", "showTeenModeAnimLayout", "()V", "android/view/View_EXEC_", "setAlpha", "(F)V");
                    viewFindViewById2.setAlpha(((Float) arrayList2.get(0)).floatValue());
                    ie0.a.f(viewFindViewById2, "com/tencent/mm/plugin/finder/viewmodel/component/FinderHomeActionBarUIC", "showTeenModeAnimLayout", "()V", "android/view/View_EXEC_", "setAlpha", "(F)V");
                    viewFindViewById2.animate().translationX(-(viewInflate.getWidth() + flVar.getActivity().getResources().getDimensionPixelOffset(R.dimen.f36462bl))).alpha(0.8f).setDuration(250L).start();
                }
                View viewFindViewById3 = flVar.findViewById(R.id.nfb);
                if (viewFindViewById3 != null) {
                    ArrayList arrayList3 = new ArrayList();
                    arrayList3.add(Float.valueOf(0.0f));
                    Collections.reverse(arrayList3);
                    ie0.a.d(viewFindViewById3, arrayList3.toArray(), "com/tencent/mm/plugin/finder/viewmodel/component/FinderHomeActionBarUIC", "showTeenModeAnimLayout", "()V", "android/view/View_EXEC_", "setAlpha", "(F)V");
                    viewFindViewById3.setAlpha(((Float) arrayList3.get(0)).floatValue());
                    ie0.a.f(viewFindViewById3, "com/tencent/mm/plugin/finder/viewmodel/component/FinderHomeActionBarUIC", "showTeenModeAnimLayout", "()V", "android/view/View_EXEC_", "setAlpha", "(F)V");
                }
                FinderEdgeTransparentView finderEdgeTransparentView = (FinderEdgeTransparentView) flVar.findViewById(R.id.nuq);
                if (finderEdgeTransparentView != null) {
                    finderEdgeTransparentView.setEnable(true);
                    width = finderEdgeTransparentView.getWidth() - ((finderEdgeTransparentView.getX() - viewInflate.getX()) - flVar.getActivity().getResources().getDimensionPixelOffset(R.dimen.f36535df));
                }
                viewInflate.animate().alpha(1.0f).setDuration(250L).setUpdateListener(new zk(flVar, width)).setListener(new bl(viewInflate, flVar, frameLayout)).start();
            }
        }
        return oh5.f0.f319900a;
    }
}
