package sb2;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.text.style.ImageSpan;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.live.plugin.ae;
import com.tencent.mm.plugin.finder.live.plugin.vf;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.ui.nk;
import com.tencent.mm.ui.widget.MMNeat7extView;
import com.tencent.neattextview.textview.layout.NeatLayout;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import qb2.fd;
import qb2.m4;
import wq4.ub1;
import wq4.xa1;

/* loaded from: classes3.dex */
public final class f0 extends r62.h {

    /* renamed from: l */
    public static final v f354480l = new v(null);

    /* renamed from: m */
    public static boolean f354481m;

    /* renamed from: n */
    public static boolean f354482n;

    /* renamed from: i */
    public final String f354483i;

    /* renamed from: j */
    public final oh5.g f354484j;

    /* renamed from: k */
    public final char f354485k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f0(r62.a commentItemDependency) {
        super(commentItemDependency);
        kotlin.jvm.internal.o.g(commentItemDependency, "commentItemDependency");
        this.f354483i = "CommentItemComboLiveReward";
        this.f354484j = oh5.h.a(w.f354600d);
        this.f354485k = '\u2026';
    }

    public static final com.tencent.mm.pluginsdk.ui.span.d0 A(oh5.g gVar) {
        return (com.tencent.mm.pluginsdk.ui.span.d0) gVar.getValue();
    }

    public static final com.tencent.mm.pluginsdk.ui.span.d0 B(oh5.g gVar) {
        return (com.tencent.mm.pluginsdk.ui.span.d0) gVar.getValue();
    }

    public static final void C(f0 f0Var, com.tencent.mm.pluginsdk.ui.span.d0 d0Var, List list, List list2) throws Resources.NotFoundException {
        f0Var.getClass();
        Drawable drawableA = ud2.u.a(ud2.v.f372356f, f0Var.r(), 0.0f, 0.0f, 6, null);
        String strR = f0Var.r();
        float f16 = ud2.w.f372362k;
        ud2.v vVar = new ud2.v(drawableA, new ud2.w(strR, f16, f16, a3.f181960a.getResources().getColor(R.color.BW_100_Alpha_0_3), ud2.w.f372360i, a3.f181960a.getResources().getColor(R.color.ab0), ud2.w.f372361j, 0.0f, 128, null));
        String strR2 = f0Var.r();
        d0Var.getClass();
        d0Var.b(vVar, 0, strR2.length() + 0, 33);
        int length = f0Var.r().length();
        if (list != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                int i16 = length + 1;
                d0Var.b((ImageSpan) it.next(), length, i16, 33);
                length = i16;
            }
        }
    }

    public static final com.tencent.mm.pluginsdk.ui.span.d0 x(oh5.g gVar) {
        return (com.tencent.mm.pluginsdk.ui.span.d0) gVar.getValue();
    }

    public static final com.tencent.mm.pluginsdk.ui.span.d0 y(oh5.g gVar) {
        return (com.tencent.mm.pluginsdk.ui.span.d0) gVar.getValue();
    }

    public static final com.tencent.mm.pluginsdk.ui.span.d0 z(oh5.g gVar) {
        return (com.tencent.mm.pluginsdk.ui.span.d0) gVar.getValue();
    }

    @Override // r62.h
    public void c(Context context, od2.b2 holder, fd msg, int i16) throws Exception {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(holder, "holder");
        kotlin.jvm.internal.o.g(msg, "msg");
        super.c(context, holder, msg, i16);
        Object objB = msg.B();
        if (objB instanceof ub1) {
            ub1 ub1Var = (ub1) objB;
            holder.itemView.setTag(ub1Var.getString(4));
            w(context, holder, msg, ub1Var);
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.e(this.f354483i, "onBindComboLiveRewardMsg payloadContent isn't FinderLiveAppMsgComboLiveRewardInfo", null);
        View view = holder.itemView;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(8);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/live/model/commentitem/CommentItemComboLiveReward", "fillItem", "(Landroid/content/Context;Lcom/tencent/mm/plugin/finder/live/view/adapter/FinderLiveCommentAdapter$LiveCommentItemHolder;Lcom/tencent/mm/plugin/finder/live/model/IFinderLiveMsg;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/finder/live/model/commentitem/CommentItemComboLiveReward", "fillItem", "(Landroid/content/Context;Lcom/tencent/mm/plugin/finder/live/view/adapter/FinderLiveCommentAdapter$LiveCommentItemHolder;Lcom/tencent/mm/plugin/finder/live/model/IFinderLiveMsg;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }

    @Override // r62.h
    public fd d(xa1 msg) {
        kotlin.jvm.internal.o.g(msg, "msg");
        return new m4(msg);
    }

    @Override // r62.h
    public int m() {
        return 20013;
    }

    @Override // r62.h
    public void n() {
        f354481m = false;
    }

    public final CharSequence p(CharSequence charSequence, int i16, int i17, od2.b2 b2Var) throws Exception {
        MMNeat7extView mMNeat7extView = b2Var.f318002e;
        int iU = (u(b2Var) - mMNeat7extView.getPaddingLeft()) - mMNeat7extView.getPaddingRight();
        ViewParent parent = mMNeat7extView.getParent();
        ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
        int i18 = 0;
        int paddingLeft = iU - (viewGroup != null ? viewGroup.getPaddingLeft() : 0);
        ViewParent parent2 = mMNeat7extView.getParent();
        ViewGroup viewGroup2 = parent2 instanceof ViewGroup ? (ViewGroup) parent2 : null;
        int paddingRight = paddingLeft - (viewGroup2 != null ? viewGroup2.getPaddingRight() : 0);
        if (paddingRight <= 0) {
            return charSequence;
        }
        int maxLines = mMNeat7extView.getMaxLines();
        mMNeat7extView.setMaxLines(Integer.MAX_VALUE);
        mMNeat7extView.b(charSequence);
        rb5.a aVarI = mMNeat7extView.i(paddingRight, Integer.MAX_VALUE);
        int i19 = ((NeatLayout) aVarI).L;
        mMNeat7extView.setMaxLines(maxLines);
        if (i19 <= 1) {
            return charSequence;
        }
        rb5.c cVar = (rb5.c) aVarI;
        float f16 = 300;
        if (!((((float) paddingRight) - cVar.o(1)) - f16 <= ((float) q()))) {
            return charSequence;
        }
        int i26 = i19 - 1;
        float fO = 0.0f;
        if (i26 >= 0) {
            while (true) {
                if (i18 > 1) {
                    fO += cVar.o(i18);
                }
                if (i18 == i26) {
                    break;
                }
                i18++;
            }
        }
        int i27 = i16 + i17;
        return wk5.n0.X(charSequence, i27 - (((int) (((fO + f16) / mMNeat7extView.getTextSize()) + 1)) + 2), i27, String.valueOf(this.f354485k));
    }

    public final int q() {
        return ((Number) ((oh5.n) this.f354484j).getValue()).intValue();
    }

    public final String r() throws Resources.NotFoundException {
        if (f354482n) {
            String string = a3.f181960a.getResources().getString(R.string.d5u);
            kotlin.jvm.internal.o.f(string, "getString(...)");
            return string;
        }
        String string2 = a3.f181960a.getResources().getString(R.string.dyq);
        kotlin.jvm.internal.o.f(string2, "getString(...)");
        return string2;
    }

    public final boolean t(CharSequence charSequence, od2.b2 b2Var, int i16) {
        String str = this.f354483i;
        try {
            MMNeat7extView mMNeat7extView = b2Var.f318002e;
            int iU = (u(b2Var) - mMNeat7extView.getPaddingLeft()) - mMNeat7extView.getPaddingRight();
            ViewParent parent = mMNeat7extView.getParent();
            ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
            int paddingLeft = iU - (viewGroup != null ? viewGroup.getPaddingLeft() : 0);
            ViewParent parent2 = mMNeat7extView.getParent();
            ViewGroup viewGroup2 = parent2 instanceof ViewGroup ? (ViewGroup) parent2 : null;
            int paddingRight = (paddingLeft - (viewGroup2 != null ? viewGroup2.getPaddingRight() : 0)) - 6;
            if (paddingRight <= 0 || paddingRight <= q()) {
                com.tencent.mm.sdk.platformtools.m2.j(str, "giftSingleLine " + paddingRight + ", " + ((Object) charSequence), null);
                return false;
            }
            int maxLines = mMNeat7extView.getMaxLines();
            mMNeat7extView.setMaxLines(Integer.MAX_VALUE);
            mMNeat7extView.b(charSequence);
            rb5.a aVarI = mMNeat7extView.i(paddingRight - q(), Integer.MAX_VALUE);
            int i17 = ((NeatLayout) aVarI).L;
            mMNeat7extView.setMaxLines(maxLines);
            return i17 > 1 && ((rb5.c) aVarI).b(1) > i16;
        } catch (Throwable th6) {
            com.tencent.mm.sdk.platformtools.m2.n(str, th6, "", new Object[0]);
            return false;
        }
    }

    public final int u(od2.b2 b2Var) {
        vf vfVar;
        r62.a aVar = this.f342825a;
        com.tencent.mm.plugin.finder.live.view.k0 k0VarN = aVar.n();
        if (k0VarN != null && k0VarN.isLandscape()) {
            return (int) (nk.b(a3.f181960a).x * 0.5d);
        }
        com.tencent.mm.plugin.finder.live.view.k0 k0VarN2 = aVar.n();
        if (k0VarN2 != null && (vfVar = (vf) k0VarN2.getPlugin(vf.class)) != null) {
            Integer numValueOf = Integer.valueOf(vfVar.B1().getWidth());
            if (!(numValueOf.intValue() > 0)) {
                numValueOf = null;
            }
            if (numValueOf != null) {
                int iIntValue = numValueOf.intValue() - a3.f181960a.getResources().getDimensionPixelOffset(R.dimen.yn);
                ViewGroup.LayoutParams layoutParams = b2Var.f318005h.getLayoutParams();
                ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
                int i16 = iIntValue - (marginLayoutParams != null ? marginLayoutParams.leftMargin : 0);
                ViewGroup.LayoutParams layoutParams2 = b2Var.f318005h.getLayoutParams();
                ViewGroup.MarginLayoutParams marginLayoutParams2 = layoutParams2 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams2 : null;
                return i16 - (marginLayoutParams2 != null ? marginLayoutParams2.rightMargin : 0);
            }
        }
        float dimensionPixelOffset = nk.b(a3.f181960a).x - a3.f181960a.getResources().getDimensionPixelOffset(R.dimen.ys);
        ae aeVar = vf.f108684y0;
        return (int) (dimensionPixelOffset - vf.f108677r1);
    }

    public final boolean v(CharSequence charSequence, od2.b2 b2Var) throws Exception {
        MMNeat7extView mMNeat7extView = b2Var.f318002e;
        int iU = (u(b2Var) - mMNeat7extView.getPaddingLeft()) - mMNeat7extView.getPaddingRight();
        ViewParent parent = mMNeat7extView.getParent();
        ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
        int paddingLeft = iU - (viewGroup != null ? viewGroup.getPaddingLeft() : 0);
        ViewParent parent2 = mMNeat7extView.getParent();
        ViewGroup viewGroup2 = parent2 instanceof ViewGroup ? (ViewGroup) parent2 : null;
        int paddingRight = paddingLeft - (viewGroup2 != null ? viewGroup2.getPaddingRight() : 0);
        if (paddingRight <= 0) {
            com.tencent.mm.sdk.platformtools.m2.j(this.f354483i, "matchRules " + paddingRight + ", " + ((Object) charSequence), null);
            return true;
        }
        int maxLines = mMNeat7extView.getMaxLines();
        mMNeat7extView.setMaxLines(Integer.MAX_VALUE);
        mMNeat7extView.b(charSequence);
        rb5.a aVarI = mMNeat7extView.i(paddingRight, Integer.MAX_VALUE);
        int i16 = ((NeatLayout) aVarI).L;
        mMNeat7extView.setMaxLines(maxLines);
        if (i16 <= 1) {
            return true;
        }
        return i16 <= 2 && ((float) paddingRight) - ((rb5.c) aVarI).o(1) > ((float) q());
    }

    /*  JADX ERROR: Type inference failed
        jadx.core.utils.exceptions.JadxOverflowException: Type inference error: updates count limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:77)
        */
    public final void w(android.content.Context r51, od2.b2 r52, qb2.fd r53, wq4.ub1 r54) throws java.lang.Exception {
        /*
            Method dump skipped, instructions count: 3543
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: sb2.f0.w(android.content.Context, od2.b2, qb2.fd, wq4.ub1):void");
    }
}
