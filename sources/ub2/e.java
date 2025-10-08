package ub2;

import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.view.DanmakuStrokeTextView;
import com.tencent.mm.sdk.platformtools.a3;
import java.util.ArrayList;
import java.util.Collections;
import o62.u;
import qb2.fd;
import qb2.id;
import ud2.c1;
import wq4.tf1;

/* loaded from: classes3.dex */
public final class e {

    /* renamed from: a */
    public static final e f371822a = new e();

    /* renamed from: b */
    public static final String f371823b;

    /* renamed from: c */
    public static final int f371824c;

    static {
        oh5.h.a(d.f371821d);
        oh5.h.a(a.f371818d);
        f371823b = "\u2005";
        f371824c = 17;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:370:0x0238  */
    /* JADX WARN: Removed duplicated region for block: B:373:0x0240  */
    /* JADX WARN: Removed duplicated region for block: B:375:0x0243  */
    /* JADX WARN: Removed duplicated region for block: B:382:0x0258  */
    /* JADX WARN: Removed duplicated region for block: B:401:0x02f8  */
    /* JADX WARN: Removed duplicated region for block: B:404:0x0304  */
    /* JADX WARN: Removed duplicated region for block: B:405:0x030e  */
    /* JADX WARN: Removed duplicated region for block: B:408:0x0312  */
    /* JADX WARN: Removed duplicated region for block: B:411:0x0321  */
    /* JADX WARN: Removed duplicated region for block: B:441:0x0422  */
    /* JADX WARN: Removed duplicated region for block: B:466:0x0505  */
    /* JADX WARN: Removed duplicated region for block: B:508:0x0682  */
    /* JADX WARN: Removed duplicated region for block: B:542:0x07b3  */
    /* JADX WARN: Removed duplicated region for block: B:553:0x080a  */
    /* JADX WARN: Type inference failed for: r12v17, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r16v17 */
    /* JADX WARN: Type inference failed for: r16v18 */
    /* JADX WARN: Type inference failed for: r16v19, types: [java.lang.Object] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean a(tb2.e r41, android.view.View r42, qb2.fd r43, java.lang.String r44) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 2071
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: ub2.e.a(tb2.e, android.view.View, qb2.fd, java.lang.String):boolean");
    }

    public final Drawable b(int i16) throws Resources.NotFoundException {
        int i17;
        if (40 <= i16 && i16 < 50) {
            i17 = R.drawable.a20;
        } else {
            if (50 <= i16 && i16 < 60) {
                i17 = R.drawable.a22;
            } else {
                if (60 <= i16 && i16 < 70) {
                    i17 = R.drawable.a24;
                } else {
                    if (70 <= i16 && i16 < 80) {
                        i17 = R.drawable.a26;
                    } else {
                        if (80 <= i16 && i16 < 90) {
                            i17 = R.drawable.a28;
                        } else {
                            i17 = 90 <= i16 && i16 < 100 ? R.drawable.a2_ : R.drawable.a1y;
                        }
                    }
                }
            }
        }
        Drawable drawable = a3.f181960a.getResources().getDrawable(i17, null);
        kotlin.jvm.internal.o.f(drawable, "getDrawable(...)");
        return drawable;
    }

    /* JADX WARN: Removed duplicated region for block: B:121:0x00a7  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x0121  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final android.text.style.ImageSpan c(wq4.tf1 r13) throws android.content.res.Resources.NotFoundException, java.io.IOException {
        /*
            Method dump skipped, instructions count: 350
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: ub2.e.c(wq4.tf1):android.text.style.ImageSpan");
    }

    public final void d(fd finderLiveMsg, View likeRoot) {
        kotlin.jvm.internal.o.g(finderLiveMsg, "finderLiveMsg");
        kotlin.jvm.internal.o.g(likeRoot, "likeRoot");
        if (finderLiveMsg instanceof id) {
            id idVar = (id) finderLiveMsg;
            u.f316865a.m(likeRoot, idVar.n(), idVar.q(), null);
            return;
        }
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(4);
        Collections.reverse(arrayList);
        ie0.a.d(likeRoot, arrayList.toArray(), "com/tencent/mm/plugin/finder/live/model/danmakuitem/DanmakuItemBase", "processLike", "(Lcom/tencent/mm/plugin/finder/live/model/IFinderLiveMsg;Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        likeRoot.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(likeRoot, "com/tencent/mm/plugin/finder/live/model/danmakuitem/DanmakuItemBase", "processLike", "(Lcom/tencent/mm/plugin/finder/live/model/IFinderLiveMsg;Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }

    public final void e(View itemView) throws Resources.NotFoundException {
        kotlin.jvm.internal.o.g(itemView, "itemView");
        View viewFindViewById = itemView.findViewById(R.id.qcw);
        itemView.findViewById(R.id.lti).setPadding(0, 0, 0, 0);
        DanmakuStrokeTextView danmakuStrokeTextView = (DanmakuStrokeTextView) itemView.findViewById(R.id.i8m);
        if (danmakuStrokeTextView != null) {
            danmakuStrokeTextView.setTextColor(danmakuStrokeTextView.getContext().getResources().getColor(R.color.BW_100_Alpha_0_8));
            danmakuStrokeTextView.setGradientTextColor(null);
        }
        int dimensionPixelOffset = viewFindViewById.getResources().getDimensionPixelOffset(R.dimen.c9);
        int dimensionPixelOffset2 = viewFindViewById.getResources().getDimensionPixelOffset(R.dimen.bk);
        viewFindViewById.setPadding(dimensionPixelOffset, dimensionPixelOffset2, dimensionPixelOffset, dimensionPixelOffset2);
        viewFindViewById.setBackground(null);
        View viewFindViewById2 = itemView.findViewById(R.id.mlw);
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(8);
        Collections.reverse(arrayList);
        ie0.a.d(viewFindViewById2, arrayList.toArray(), "com/tencent/mm/plugin/finder/live/model/danmakuitem/DanmakuItemBase", "resetDnamakuBgView", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewFindViewById2.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(viewFindViewById2, "com/tencent/mm/plugin/finder/live/model/danmakuitem/DanmakuItemBase", "resetDnamakuBgView", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        View viewFindViewById3 = itemView.findViewById(R.id.pu2);
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(8);
        Collections.reverse(arrayList2);
        ie0.a.d(viewFindViewById3, arrayList2.toArray(), "com/tencent/mm/plugin/finder/live/model/danmakuitem/DanmakuItemBase", "resetDnamakuBgView", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewFindViewById3.setVisibility(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(viewFindViewById3, "com/tencent/mm/plugin/finder/live/model/danmakuitem/DanmakuItemBase", "resetDnamakuBgView", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }

    public final void f(tf1 tf1Var, View bgView, View likeRoot) {
        kotlin.jvm.internal.o.g(bgView, "bgView");
        kotlin.jvm.internal.o.g(likeRoot, "likeRoot");
        Integer numValueOf = tf1Var != null ? Integer.valueOf(tf1Var.getInteger(0)) : null;
        if (numValueOf != null && numValueOf.intValue() == 2) {
            bgView.setBackground(b(tf1Var.getInteger(2)));
            ViewGroup.LayoutParams layoutParams = likeRoot.getLayoutParams();
            kotlin.jvm.internal.o.e(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
            c1 c1Var = c1.f372194a;
            ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin = ((Number) ((oh5.n) c1.f372206m).getValue()).intValue();
            return;
        }
        if (numValueOf != null && numValueOf.intValue() == 4) {
            bgView.setBackground(null);
            ViewGroup.LayoutParams layoutParams2 = likeRoot.getLayoutParams();
            kotlin.jvm.internal.o.e(layoutParams2, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
            ((ViewGroup.MarginLayoutParams) layoutParams2).leftMargin = c1.f372194a.i() * (-1);
            return;
        }
        ViewGroup.LayoutParams layoutParams3 = likeRoot.getLayoutParams();
        kotlin.jvm.internal.o.e(layoutParams3, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        ((ViewGroup.MarginLayoutParams) layoutParams3).leftMargin = c1.f372194a.i() * (-1);
        bgView.setBackground(null);
    }

    public final void g(View bgView, View likeRoot) {
        kotlin.jvm.internal.o.g(bgView, "bgView");
        kotlin.jvm.internal.o.g(likeRoot, "likeRoot");
        ViewGroup.LayoutParams layoutParams = likeRoot.getLayoutParams();
        kotlin.jvm.internal.o.e(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin = c1.f372194a.i() * (-1);
        bgView.setBackground(null);
    }
}
