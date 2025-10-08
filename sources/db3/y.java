package db3;

import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewTreeObserver;
import android.view.Window;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.c1;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.tencent.mm.R;
import com.tencent.mm.plugin.mv.ui.uic.MusicMvMainUIC;
import com.tencent.mm.plugin.mv.ui.uic.e1;
import com.tencent.mm.plugin.mv.ui.uic.n0;
import com.tencent.mm.plugin.mv.ui.view.d2;
import com.tencent.mm.plugin.mv.ui.view.h2;
import com.tencent.mm.view.recyclerview.WxRecyclerAdapter;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes9.dex */
public final class y implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ e1 f209821d;

    /* renamed from: e */
    public final /* synthetic */ e f209822e;

    public y(e1 e1Var, e eVar) {
        this.f209821d = e1Var;
        this.f209822e = eVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/mv/ui/convert/MvItemConvert$initMvInfo$8", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        xa3.u musicMv = this.f209822e.f209781d;
        e1 e1Var = this.f209821d;
        e1Var.getClass();
        kotlin.jvm.internal.o.g(musicMv, "musicMv");
        AppCompatActivity activity = e1Var.getActivity();
        kotlin.jvm.internal.o.g(activity, "activity");
        d05.z zVar = d05.z.f207384a;
        ((MusicMvMainUIC) zVar.a(activity).a(MusicMvMainUIC.class)).f142171s.f200258w = true;
        AppCompatActivity activity2 = e1Var.getActivity();
        kotlin.jvm.internal.o.g(activity2, "activity");
        c1 c1VarA = zVar.a(activity2).a(MusicMvMainUIC.class);
        kotlin.jvm.internal.o.f(c1VarA, "get(...)");
        AppCompatActivity activity3 = e1Var.getActivity();
        kotlin.jvm.internal.o.g(activity3, "activity");
        c1 c1VarA2 = zVar.a(activity3).a(n0.class);
        kotlin.jvm.internal.o.f(c1VarA2, "get(...)");
        n0 n0Var = (n0) c1VarA2;
        ArrayList arrayList2 = ((MusicMvMainUIC) c1VarA).f142162g;
        ArrayList arrayList3 = new ArrayList(ph5.d0.q(arrayList2, 10));
        Iterator it = arrayList2.iterator();
        while (it.hasNext()) {
            arrayList3.add(((e) it.next()).f209781d);
        }
        int i16 = n0Var.C;
        h2 h2Var = e1Var.f142293f;
        h2Var.getClass();
        ArrayList arrayList4 = h2Var.f143036e;
        arrayList4.clear();
        h2Var.f143040i = musicMv;
        Iterator it5 = arrayList3.iterator();
        int i17 = 0;
        while (it5.hasNext()) {
            Object next = it5.next();
            int i18 = i17 + 1;
            if (i17 < 0) {
                ph5.c0.p();
                throw null;
            }
            xa3.u uVar = (xa3.u) next;
            if (xa3.u.A.e(uVar)) {
                arrayList4.add(new d2(i17, uVar, i16));
            }
            i17 = i18;
        }
        boolean zIsEmpty = arrayList4.isEmpty();
        oh5.g gVar = h2Var.f143039h;
        if (zIsEmpty) {
            h2Var.f143042n = c75.n0.L((WxRecyclerAdapter) ((oh5.n) gVar).getValue(), h2Var.f143041m, -2, false, 4, null);
        } else {
            c75.w wVar = h2Var.f143042n;
            if (wVar != null) {
                ((WxRecyclerAdapter) ((oh5.n) gVar).getValue()).c0(((c75.a0) wVar).getItemId(), false);
            }
        }
        TextView textView = h2Var.f143038g;
        if (textView != null) {
            textView.setText(h2Var.f143035d.getString(R.string.h5g, Integer.valueOf(arrayList4.size())));
        }
        ((WxRecyclerAdapter) ((oh5.n) gVar).getValue()).notifyDataSetChanged();
        oa3.e eVar = h2Var.f143037f;
        if (!eVar.b()) {
            eVar.f317519g = eVar.a();
            Context context = eVar.f317516d;
            eVar.f317520h = context instanceof Activity ? ((Activity) context).getWindow().getWindowManager().getDefaultDisplay().getRotation() : 0;
            if (eVar.f317517e != null) {
                View view2 = eVar.f317518f;
                kotlin.jvm.internal.o.d(view2);
                ViewParent parent = view2.getParent();
                kotlin.jvm.internal.o.e(parent, "null cannot be cast to non-null type android.view.ViewGroup");
                ((ViewGroup) parent).setVisibility(0);
                View view3 = eVar.f317518f;
                kotlin.jvm.internal.o.d(view3);
                ViewGroup.LayoutParams layoutParams = view3.getLayoutParams();
                kotlin.jvm.internal.o.e(layoutParams, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
                FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) layoutParams;
                boolean z16 = eVar.f317519g;
                View view4 = eVar.f317521i;
                if (z16 && view4 != null) {
                    Rect rect = new Rect();
                    view4.getWindowVisibleDisplayFrame(rect);
                    layoutParams2.width = rect.right;
                }
                View view5 = eVar.f317518f;
                kotlin.jvm.internal.o.d(view5);
                view5.setLayoutParams(layoutParams2);
                Dialog dialog = eVar.f317517e;
                kotlin.jvm.internal.o.d(dialog);
                Window window = dialog.getWindow();
                kotlin.jvm.internal.o.d(window);
                window.addFlags(Integer.MIN_VALUE);
                Dialog dialog2 = eVar.f317517e;
                kotlin.jvm.internal.o.d(dialog2);
                Window window2 = dialog2.getWindow();
                kotlin.jvm.internal.o.d(window2);
                window2.clearFlags(8);
                Dialog dialog3 = eVar.f317517e;
                kotlin.jvm.internal.o.d(dialog3);
                Window window3 = dialog3.getWindow();
                kotlin.jvm.internal.o.d(window3);
                window3.clearFlags(131072);
                Dialog dialog4 = eVar.f317517e;
                kotlin.jvm.internal.o.d(dialog4);
                Window window4 = dialog4.getWindow();
                kotlin.jvm.internal.o.d(window4);
                window4.clearFlags(128);
                Dialog dialog5 = eVar.f317517e;
                kotlin.jvm.internal.o.d(dialog5);
                Window window5 = dialog5.getWindow();
                kotlin.jvm.internal.o.d(window5);
                window5.getDecorView().setSystemUiVisibility(0);
                if (view4 != null) {
                    boolean z17 = eVar.f317522m == null;
                    ViewTreeObserver viewTreeObserver = view4.getViewTreeObserver();
                    eVar.f317522m = viewTreeObserver;
                    if (z17) {
                        kotlin.jvm.internal.o.d(viewTreeObserver);
                        viewTreeObserver.addOnGlobalLayoutListener(eVar);
                    }
                }
                if ((context instanceof Activity) && !((Activity) context).isFinishing()) {
                    Dialog dialog6 = eVar.f317517e;
                    kotlin.jvm.internal.o.d(dialog6);
                    dialog6.show();
                }
                BottomSheetBehavior bottomSheetBehavior = eVar.f317523n;
                if (bottomSheetBehavior != null) {
                    bottomSheetBehavior.f26074p = false;
                }
            }
        }
        ie0.a.h(this, "com/tencent/mm/plugin/mv/ui/convert/MvItemConvert$initMvInfo$8", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
