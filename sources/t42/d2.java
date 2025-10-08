package t42;

import android.content.Context;
import android.os.SystemClock;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.storage.f40;
import com.tencent.mm.protocal.protobuf.FinderJumpInfo;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.qg;
import com.tencent.mm.ui.widget.RoundedCornerFrameLayout;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedList;
import org.json.JSONException;
import wq4.as;
import wq4.dc0;
import wq4.ec0;
import wq4.w26;

/* loaded from: classes2.dex */
public abstract class d2 extends b52.h {

    /* renamed from: w, reason: collision with root package name */
    public static final g1 f360847w = new g1(null);

    /* renamed from: x, reason: collision with root package name */
    public static final Object f360848x = new Object();

    /* renamed from: v, reason: collision with root package name */
    public final int f360849v = 2;

    public final void F(View view, float f16, int i16, boolean z16) {
        if (f16 == 0.0f) {
            f16 = 1.0f;
        }
        int i17 = view.getLayoutParams().height;
        int i18 = view.getLayoutParams().width;
        float f17 = i17 / i18;
        Context context = com.tencent.mm.sdk.platformtools.a3.f181960a;
        int dimensionPixelSize = i16 != 1 ? i16 != 2 ? i16 != 3 ? 0 : z16 ? context.getResources().getDimensionPixelSize(R.dimen.f36474bu) : context.getResources().getDimensionPixelSize(R.dimen.f36466bo) : z16 ? context.getResources().getDimensionPixelSize(R.dimen.f36539dj) : context.getResources().getDimensionPixelSize(R.dimen.f36518cz) : z16 ? context.getResources().getDimensionPixelSize(R.dimen.f36466bo) : context.getResources().getDimensionPixelSize(R.dimen.f36526d7);
        com.tencent.mm.sdk.platformtools.m2.j(j(), "adjustIconRatio height:" + i17 + ", width:" + i18 + ", curRatio:" + f17 + ", targetRatio:" + f16 + ", imageSizeType=" + i16 + ", isBigCard=" + z16, null);
        if (dimensionPixelSize <= 0) {
            if (f17 == f16) {
                return;
            }
        }
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (dimensionPixelSize > 0) {
            i17 = dimensionPixelSize;
        }
        layoutParams.width = (int) (i17 / f16);
        layoutParams.height = i17;
        view.setLayoutParams(layoutParams);
    }

    public final void G(View jumpView, as asVar, as asVar2) {
        ViewGroup viewGroup;
        ViewGroup viewGroup2;
        kotlin.jvm.internal.o.g(jumpView, "jumpView");
        if (asVar == null || asVar2 == null || (viewGroup = (ViewGroup) jumpView.findViewById(R.id.h1u)) == null || (viewGroup2 = (ViewGroup) jumpView.findViewById(R.id.h1t)) == null) {
            return;
        }
        float f16 = 0.0f;
        if (asVar.getInteger(11) == 0 && asVar.getInteger(10) == 0 && asVar2.getInteger(11) == 0 && asVar2.getInteger(10) == 0) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(0);
            Collections.reverse(arrayList);
            ie0.a.d(viewGroup2, arrayList.toArray(), "com/tencent/mm/plugin/finder/feed/component/FeedBaseCardJumperObserver", "originalExpandAnimate", "(Landroid/view/View;Landroid/view/View;Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewGroup2.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(viewGroup2, "com/tencent/mm/plugin/finder/feed/component/FeedBaseCardJumperObserver", "originalExpandAnimate", "(Landroid/view/View;Landroid/view/View;Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(Float.valueOf(0.0f));
            Collections.reverse(arrayList2);
            ie0.a.d(viewGroup2, arrayList2.toArray(), "com/tencent/mm/plugin/finder/feed/component/FeedBaseCardJumperObserver", "originalExpandAnimate", "(Landroid/view/View;Landroid/view/View;Landroid/view/View;)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
            viewGroup2.setAlpha(((Float) arrayList2.get(0)).floatValue());
            ie0.a.f(viewGroup2, "com/tencent/mm/plugin/finder/feed/component/FeedBaseCardJumperObserver", "originalExpandAnimate", "(Landroid/view/View;Landroid/view/View;Landroid/view/View;)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
            ah0.v.b(viewGroup2, new b2(jumpView, viewGroup2, this, viewGroup));
            return;
        }
        int childCount = viewGroup2.getChildCount();
        int i16 = 0;
        while (i16 < childCount) {
            View childAt = viewGroup2.getChildAt(i16);
            kotlin.jvm.internal.o.f(childAt, "getChildAt(...)");
            ArrayList arrayList3 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList3.add(Float.valueOf(f16));
            Collections.reverse(arrayList3);
            ie0.a.d(childAt, arrayList3.toArray(), "com/tencent/mm/plugin/finder/feed/component/FeedBaseCardJumperObserver", "fadeExpandAnimate", "(Landroid/view/View;Landroid/view/ViewGroup;Landroid/view/ViewGroup;)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
            childAt.setAlpha(((Float) arrayList3.get(0)).floatValue());
            ie0.a.f(childAt, "com/tencent/mm/plugin/finder/feed/component/FeedBaseCardJumperObserver", "fadeExpandAnimate", "(Landroid/view/View;Landroid/view/ViewGroup;Landroid/view/ViewGroup;)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
            i16++;
            f16 = 0.0f;
        }
        viewGroup2.setVisibility(0);
        viewGroup2.setAlpha(0.0f);
        ah0.v.b(viewGroup2, new u1(this, viewGroup, viewGroup2));
    }

    public final void H(View jumpView, as asVar, as asVar2) {
        ViewGroup viewGroup;
        kotlin.jvm.internal.o.g(jumpView, "jumpView");
        if (asVar == null || asVar2 == null) {
            return;
        }
        int integer = asVar2.getInteger(20);
        if (integer != 1) {
            if (integer != 2) {
                return;
            }
            G(jumpView, asVar, asVar2);
            return;
        }
        ViewGroup viewGroup2 = (ViewGroup) jumpView.findViewById(R.id.h1u);
        if (viewGroup2 == null || (viewGroup = (ViewGroup) jumpView.findViewById(R.id.t9e)) == null) {
            return;
        }
        viewGroup.setVisibility(0);
        viewGroup.setAlpha(0.0f);
        ah0.v.b(viewGroup, new i1(jumpView, viewGroup, this, viewGroup2));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:125:0x0418  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x041e  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x0432  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x0437  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x0448  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x044e  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x045f  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x0465  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x0476  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x047c  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x048d  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x0493  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x04a4  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x04aa  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x04b9  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x04bf  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x04d2  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x04d8  */
    /* JADX WARN: Removed duplicated region for block: B:161:0x04eb  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x04f1  */
    /* JADX WARN: Removed duplicated region for block: B:165:0x051e  */
    /* JADX WARN: Removed duplicated region for block: B:166:0x0524  */
    /* JADX WARN: Removed duplicated region for block: B:169:0x052c  */
    /* JADX WARN: Removed duplicated region for block: B:173:0x053b  */
    /* JADX WARN: Removed duplicated region for block: B:176:0x054c  */
    /* JADX WARN: Removed duplicated region for block: B:187:0x06a2  */
    /* JADX WARN: Removed duplicated region for block: B:200:0x07ef  */
    /* JADX WARN: Removed duplicated region for block: B:201:0x07f5  */
    /* JADX WARN: Removed duplicated region for block: B:204:0x0800  */
    /* JADX WARN: Removed duplicated region for block: B:211:0x0828  */
    /* JADX WARN: Removed duplicated region for block: B:236:0x08cf  */
    /* JADX WARN: Removed duplicated region for block: B:237:0x08d7  */
    /* JADX WARN: Removed duplicated region for block: B:240:0x08e7  */
    /* JADX WARN: Removed duplicated region for block: B:241:0x08ed  */
    /* JADX WARN: Removed duplicated region for block: B:244:0x08f5  */
    /* JADX WARN: Removed duplicated region for block: B:248:0x0904  */
    /* JADX WARN: Removed duplicated region for block: B:251:0x0919  */
    /* JADX WARN: Removed duplicated region for block: B:252:0x091f  */
    /* JADX WARN: Removed duplicated region for block: B:255:0x0928  */
    /* JADX WARN: Removed duplicated region for block: B:262:0x0941  */
    /* JADX WARN: Removed duplicated region for block: B:264:0x0944  */
    /* JADX WARN: Removed duplicated region for block: B:267:0x099b  */
    /* JADX WARN: Removed duplicated region for block: B:343:0x0cdd  */
    /* JADX WARN: Removed duplicated region for block: B:344:0x0ce3  */
    /* JADX WARN: Removed duplicated region for block: B:347:0x0ceb  */
    /* JADX WARN: Removed duplicated region for block: B:351:0x0cfa  */
    /* JADX WARN: Removed duplicated region for block: B:354:0x0d05  */
    /* JADX WARN: Removed duplicated region for block: B:355:0x0d25  */
    /* JADX WARN: Removed duplicated region for block: B:358:0x0d34  */
    /* JADX WARN: Removed duplicated region for block: B:361:0x0d3d  */
    /* JADX WARN: Removed duplicated region for block: B:363:0x0d40  */
    /* JADX WARN: Removed duplicated region for block: B:364:0x0d81  */
    /* JADX WARN: Removed duplicated region for block: B:367:0x0dcb  */
    /* JADX WARN: Removed duplicated region for block: B:368:0x0dcf  */
    /* JADX WARN: Removed duplicated region for block: B:371:0x0dd6  */
    /* JADX WARN: Removed duplicated region for block: B:372:0x0dda  */
    /* JADX WARN: Removed duplicated region for block: B:374:0x0ddd  */
    /* JADX WARN: Removed duplicated region for block: B:384:0x0e73  */
    /* JADX WARN: Removed duplicated region for block: B:385:0x0e75  */
    /* JADX WARN: Removed duplicated region for block: B:388:0x0e90  */
    /* JADX WARN: Removed duplicated region for block: B:389:0x0e96  */
    /* JADX WARN: Removed duplicated region for block: B:392:0x0e9e  */
    /* JADX WARN: Removed duplicated region for block: B:396:0x0ead  */
    /* JADX WARN: Removed duplicated region for block: B:399:0x0ec8  */
    /* JADX WARN: Removed duplicated region for block: B:405:0x0ef4  */
    /* JADX WARN: Removed duplicated region for block: B:408:0x0f11  */
    /* JADX WARN: Removed duplicated region for block: B:411:0x0f19  */
    /* JADX WARN: Removed duplicated region for block: B:413:0x0f1c  */
    /* JADX WARN: Removed duplicated region for block: B:414:0x0f24  */
    /* JADX WARN: Removed duplicated region for block: B:417:0x0f29  */
    /* JADX WARN: Removed duplicated region for block: B:424:0x0f43  */
    /* JADX WARN: Removed duplicated region for block: B:429:0x0f4d  */
    /* JADX WARN: Removed duplicated region for block: B:430:0x0f94  */
    /* JADX WARN: Removed duplicated region for block: B:435:0x100c  */
    /* JADX WARN: Removed duplicated region for block: B:454:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r0v105 */
    /* JADX WARN: Type inference failed for: r0v106, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r0v110, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r0v127 */
    /* JADX WARN: Type inference failed for: r0v128, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r0v175 */
    /* JADX WARN: Type inference failed for: r0v224 */
    /* JADX WARN: Type inference failed for: r0v225 */
    /* JADX WARN: Type inference failed for: r0v226 */
    /* JADX WARN: Type inference failed for: r0v227 */
    /* JADX WARN: Type inference failed for: r3v28 */
    /* JADX WARN: Type inference failed for: r3v29, types: [android.widget.LinearLayout$LayoutParams] */
    /* JADX WARN: Type inference failed for: r3v59 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void I(com.tencent.mm.plugin.finder.model.BaseFinderFeed r55, c75.s0 r56, android.view.View r57, y42.l0 r58, java.lang.String r59, wq4.as r60, boolean r61) throws org.json.JSONException, android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 4258
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: t42.d2.I(com.tencent.mm.plugin.finder.model.BaseFinderFeed, c75.s0, android.view.View, y42.l0, java.lang.String, wq4.as, boolean):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:55:0x01d2  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void J(com.tencent.mm.plugin.finder.model.BaseFinderFeed r38, c75.s0 r39, android.view.View r40, y42.l0 r41, java.lang.String r42, wq4.as r43, boolean r44) throws org.json.JSONException, android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 2149
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: t42.d2.J(com.tencent.mm.plugin.finder.model.BaseFinderFeed, c75.s0, android.view.View, y42.l0, java.lang.String, wq4.as, boolean):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x01e3 A[PHI: r0 r21
  0x01e3: PHI (r0v37 java.lang.String) = (r0v36 java.lang.String), (r0v36 java.lang.String), (r0v166 java.lang.String), (r0v166 java.lang.String) binds: [B:43:0x0221, B:39:0x020d, B:25:0x01da, B:27:0x01e1] A[DONT_GENERATE, DONT_INLINE]
  0x01e3: PHI (r21v5 com.tencent.mm.ui.widget.imageview.WeImageView) = 
  (r21v4 com.tencent.mm.ui.widget.imageview.WeImageView)
  (r21v4 com.tencent.mm.ui.widget.imageview.WeImageView)
  (r21v12 com.tencent.mm.ui.widget.imageview.WeImageView)
  (r21v12 com.tencent.mm.ui.widget.imageview.WeImageView)
 binds: [B:43:0x0221, B:39:0x020d, B:25:0x01da, B:27:0x01e1] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void K(com.tencent.mm.plugin.finder.model.BaseFinderFeed r35, c75.s0 r36, android.view.View r37, y42.l0 r38, wq4.as r39, java.lang.String r40) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 2068
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: t42.d2.K(com.tencent.mm.plugin.finder.model.BaseFinderFeed, c75.s0, android.view.View, y42.l0, wq4.as, java.lang.String):void");
    }

    public final as L(y42.l0 infoEx) {
        Object next;
        dc0 dc0Var;
        kotlin.jvm.internal.o.g(infoEx, "infoEx");
        LinkedList<w26> style = infoEx.f429607a.getStyle();
        kotlin.jvm.internal.o.f(style, "getStyle(...)");
        Iterator<T> it = style.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (((w26) next).getInteger(2) == 7) {
                break;
            }
        }
        w26 w26Var = (w26) next;
        if (w26Var == null || (dc0Var = (dc0) w26Var.getCustom(10)) == null) {
            return null;
        }
        return (as) dc0Var.getCustom(1);
    }

    public final as M(y42.l0 infoEx) {
        Object next;
        ec0 ec0Var;
        kotlin.jvm.internal.o.g(infoEx, "infoEx");
        LinkedList<w26> style = infoEx.f429607a.getStyle();
        kotlin.jvm.internal.o.f(style, "getStyle(...)");
        Iterator<T> it = style.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (((w26) next).getInteger(2) == 31) {
                break;
            }
        }
        w26 w26Var = (w26) next;
        if (w26Var == null || (ec0Var = (ec0) w26Var.getCustom(40)) == null) {
            return null;
        }
        return (as) ec0Var.getCustom(0);
    }

    public final int N(Context context) {
        return (int) ((qg.a(context).f196354a * 0.6d) - context.getResources().getDimensionPixelSize(R.dimen.f36541dl));
    }

    public final as O(y42.l0 infoEx) {
        Object next;
        ec0 ec0Var;
        kotlin.jvm.internal.o.g(infoEx, "infoEx");
        LinkedList<w26> style = infoEx.f429607a.getStyle();
        kotlin.jvm.internal.o.f(style, "getStyle(...)");
        Iterator<T> it = style.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (((w26) next).getInteger(2) == 31) {
                break;
            }
        }
        w26 w26Var = (w26) next;
        if (w26Var == null || (ec0Var = (ec0) w26Var.getCustom(40)) == null) {
            return null;
        }
        return (as) ec0Var.getCustom(1);
    }

    public final as P(y42.l0 infoEx) {
        Object next;
        dc0 dc0Var;
        kotlin.jvm.internal.o.g(infoEx, "infoEx");
        LinkedList<w26> style = infoEx.f429607a.getStyle();
        kotlin.jvm.internal.o.f(style, "getStyle(...)");
        Iterator<T> it = style.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (((w26) next).getInteger(2) == 7) {
                break;
            }
        }
        w26 w26Var = (w26) next;
        if (w26Var == null || (dc0Var = (dc0) w26Var.getCustom(10)) == null) {
            return null;
        }
        return (as) dc0Var.getCustom(0);
    }

    public final void Q(RoundedCornerFrameLayout roundedCornerFrameLayout, FinderJumpInfo finderJumpInfo) {
        roundedCornerFrameLayout.setRadius(finderJumpInfo.getBusiness_type() == 8 ? roundedCornerFrameLayout.getContext().getResources().getDimensionPixelSize(R.dimen.f36457bh) : roundedCornerFrameLayout.getContext().getResources().getDimensionPixelSize(R.dimen.f36462bl));
    }

    public final void R(c75.s0 s0Var, View view, FinderJumpInfo finderJumpInfo) {
        hj2.c.f262138a.e(s0Var, view, i(finderJumpInfo), finderJumpInfo.getBusiness_type() == 2);
    }

    public final void S(String str, View iconLayout, WeImageView iconView, boolean z16, di5.l lVar) {
        kotlin.jvm.internal.o.g(iconLayout, "iconLayout");
        kotlin.jvm.internal.o.g(iconView, "iconView");
        if (x8.K0(str)) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(iconLayout, arrayList.toArray(), "com/tencent/mm/plugin/finder/feed/component/FeedBaseCardJumperObserver", "loadImage", "(Ljava/lang/String;Landroid/view/View;Lcom/tencent/mm/ui/widget/imageview/WeImageView;ZLkotlin/jvm/functions/Function1;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            iconLayout.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(iconLayout, "com/tencent/mm/plugin/finder/feed/component/FeedBaseCardJumperObserver", "loadImage", "(Ljava/lang/String;Landroid/view/View;Lcom/tencent/mm/ui/widget/imageview/WeImageView;ZLkotlin/jvm/functions/Function1;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            return;
        }
        ArrayList arrayList2 = new ArrayList();
        ThreadLocal threadLocal2 = je0.c.f279565a;
        arrayList2.add(0);
        Collections.reverse(arrayList2);
        ie0.a.d(iconLayout, arrayList2.toArray(), "com/tencent/mm/plugin/finder/feed/component/FeedBaseCardJumperObserver", "loadImage", "(Ljava/lang/String;Landroid/view/View;Lcom/tencent/mm/ui/widget/imageview/WeImageView;ZLkotlin/jvm/functions/Function1;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        iconLayout.setVisibility(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(iconLayout, "com/tencent/mm/plugin/finder/feed/component/FeedBaseCardJumperObserver", "loadImage", "(Ljava/lang/String;Landroid/view/View;Lcom/tencent/mm/ui/widget/imageview/WeImageView;ZLkotlin/jvm/functions/Function1;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        oe2.p1 p1Var = oe2.p1.f319052a;
        gj0.c cVarB = p1Var.e().b(new oe2.z3(str, f40.f119622f), p1Var.h(oe2.o1.C));
        x1 x1Var = new x1(this, iconLayout, z16, lVar);
        cVarB.getClass();
        cVarB.f247285d = x1Var;
        cVarB.f247291j = new y1(this, iconLayout);
        cVarB.f247290i = new z1(this, iconLayout);
        cVarB.c(iconView);
    }

    public final void T(ImageView imageView, String str) {
        if (x8.K0(str) || imageView == null) {
            if (imageView == null) {
                return;
            }
            imageView.setVisibility(8);
        } else {
            imageView.setVisibility(0);
            oe2.p1 p1Var = oe2.p1.f319052a;
            p1Var.e().b(new oe2.z3(str, f40.f119622f), p1Var.h(oe2.o1.f319036r)).c(imageView);
        }
    }

    public final void U(TextView textView, CharSequence charSequence, boolean z16) {
        if (textView == null) {
            return;
        }
        if (z16) {
            pp2.w5 w5Var = (pp2.w5) bv4.n0.c(pp2.w5.class);
            if (charSequence == null) {
                charSequence = "";
            }
            charSequence = ((jk2.m0) w5Var).Ra(charSequence, (int) textView.getTextSize(), true);
        }
        textView.setText(charSequence);
        textView.setVisibility(x8.J0(textView.getText()) ? 8 : 0);
    }

    public final void V(c75.s0 holder, View jumpView, y42.l0 infoEx, String source) {
        kotlin.jvm.internal.o.g(holder, "holder");
        kotlin.jvm.internal.o.g(jumpView, "jumpView");
        kotlin.jvm.internal.o.g(infoEx, "infoEx");
        kotlin.jvm.internal.o.g(source, "source");
        Context context = holder.f20431e;
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        d05.z zVar = d05.z.f207384a;
        if (!(context instanceof AppCompatActivity)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        j7 j7Var = (j7) zVar.a((AppCompatActivity) context).e(j7.class);
        com.tencent.mm.sdk.platformtools.q3 q3Var = j7Var != null ? j7Var.f360771e : null;
        Object obj = f360848x;
        if (q3Var != null) {
            q3Var.removeCallbacksAndMessages(obj);
        }
        View viewFindViewById = jumpView.findViewById(R.id.h1t);
        boolean z16 = false;
        if (viewFindViewById != null && viewFindViewById.getVisibility() == 0) {
            z16 = true;
        }
        if (!z16) {
            com.tencent.mm.sdk.platformtools.m2.j(j(), "startCarouselDesc: has not shown big card, source=".concat(source), null);
            return;
        }
        int size = infoEx.f429608a0.size();
        if (size >= 2) {
            long jUptimeMillis = SystemClock.uptimeMillis() + 3000;
            if (q3Var != null) {
                q3Var.postAtTime(new c2(infoEx, jumpView, this, source, holder), obj, jUptimeMillis);
                return;
            }
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j(j(), "startCarouselDesc: descSize=" + size + ", source=" + source, null);
    }

    public final void W(Context context, String str) {
        com.tencent.mm.sdk.platformtools.m2.j(j(), "stopCarouselDesc: source=" + str, null);
        kotlin.jvm.internal.o.g(context, "context");
        d05.z zVar = d05.z.f207384a;
        if (!(context instanceof AppCompatActivity)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        j7 j7Var = (j7) zVar.a((AppCompatActivity) context).e(j7.class);
        com.tencent.mm.sdk.platformtools.q3 q3Var = j7Var != null ? j7Var.f360771e : null;
        if (q3Var != null) {
            q3Var.removeCallbacksAndMessages(f360848x);
        }
    }

    @Override // b52.h
    public hj2.a i(FinderJumpInfo info) {
        kotlin.jvm.internal.o.g(info, "info");
        return info.getBusiness_type() == 2 ? info.getExt_type() == 3 ? hj2.a.f262118h : hj2.a.f262120m : super.i(info);
    }

    @Override // b52.h
    public void u(c75.s0 holder, View jumpView, y42.l0 infoEx) throws JSONException {
        kotlin.jvm.internal.o.g(holder, "holder");
        kotlin.jvm.internal.o.g(jumpView, "jumpView");
        kotlin.jvm.internal.o.g(infoEx, "infoEx");
        super.u(holder, jumpView, infoEx);
        V(holder, jumpView, infoEx, "onJumpViewFocus");
    }

    @Override // b52.h
    public void v(c75.s0 holder, View jumpView, y42.l0 infoEx) throws JSONException {
        kotlin.jvm.internal.o.g(holder, "holder");
        kotlin.jvm.internal.o.g(jumpView, "jumpView");
        kotlin.jvm.internal.o.g(infoEx, "infoEx");
        super.v(holder, jumpView, infoEx);
        Context context = holder.f20431e;
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        W(context, "onJumpViewUnFocus");
    }

    @Override // b52.h
    public void w(View jumpView, y42.l0 infoEx) {
        kotlin.jvm.internal.o.g(jumpView, "jumpView");
        kotlin.jvm.internal.o.g(infoEx, "infoEx");
        super.w(jumpView, infoEx);
        Context context = jumpView.getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        W(context, "onPause");
    }
}
