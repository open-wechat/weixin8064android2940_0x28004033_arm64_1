package k82;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.live.plugin.rk;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.ui.nk;
import com.tencent.mm.ui.oj;
import com.tencent.mm.ui.pg;
import com.tencent.mm.ui.qg;
import com.tencent.mm.view.recyclerview.MaxWidthRecyclerView;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedList;
import wq4.r56;
import wq4.s56;

/* loaded from: classes3.dex */
public final class e1 {

    /* renamed from: a */
    public final Context f287134a;

    /* renamed from: b */
    public final ViewGroup f287135b;

    /* renamed from: c */
    public final di5.a f287136c;

    /* renamed from: d */
    public final di5.p f287137d;

    /* renamed from: e */
    public final View f287138e;

    /* renamed from: f */
    public final ImageView f287139f;

    /* renamed from: g */
    public r56 f287140g;

    /* renamed from: h */
    public z52.h f287141h;

    /* renamed from: i */
    public final LinkedList f287142i;

    /* renamed from: j */
    public ViewGroup f287143j;

    /* renamed from: k */
    public final o0 f287144k;

    /* renamed from: l */
    public final MaxWidthRecyclerView f287145l;

    /* renamed from: m */
    public final oh5.g f287146m;

    /* renamed from: n */
    public final oh5.g f287147n;

    /* renamed from: o */
    public final oh5.g f287148o;

    /* renamed from: p */
    public final oh5.g f287149p;

    /* renamed from: q */
    public final oh5.g f287150q;

    /* renamed from: r */
    public final oh5.g f287151r;

    /* renamed from: s */
    public final oh5.g f287152s;

    /* renamed from: t */
    public final oh5.g f287153t;

    public e1(Context context, ViewGroup parentRoot, di5.a closeGiftPanel, di5.p pVar) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(parentRoot, "parentRoot");
        kotlin.jvm.internal.o.g(closeGiftPanel, "closeGiftPanel");
        this.f287134a = context;
        this.f287135b = parentRoot;
        this.f287136c = closeGiftPanel;
        this.f287137d = pVar;
        View viewInflate = LayoutInflater.from(context).inflate(R.layout.as9, (ViewGroup) null);
        this.f287138e = viewInflate;
        this.f287139f = (ImageView) viewInflate.findViewById(R.id.a4f);
        this.f287140g = new r56();
        this.f287141h = new z52.h();
        LinkedList linkedList = new LinkedList();
        this.f287142i = linkedList;
        o0 o0Var = new o0(this, linkedList);
        this.f287144k = o0Var;
        MaxWidthRecyclerView maxWidthRecyclerView = (MaxWidthRecyclerView) viewInflate.findViewById(R.id.lqa);
        maxWidthRecyclerView.setLayoutManager(new LinearLayoutManager(maxWidthRecyclerView.getContext(), 0, false));
        maxWidthRecyclerView.setVerticalFadingEdgeEnabled(false);
        maxWidthRecyclerView.setVerticalScrollBarEnabled(false);
        maxWidthRecyclerView.setOverScrollMode(2);
        maxWidthRecyclerView.setAdapter(o0Var);
        this.f287145l = maxWidthRecyclerView;
        this.f287146m = oh5.h.a(new y0(this));
        this.f287147n = oh5.h.a(new b1(this));
        this.f287148o = oh5.h.a(new z0(this));
        this.f287149p = oh5.h.a(new a1(this));
        this.f287150q = oh5.h.a(new s0(this));
        this.f287151r = oh5.h.a(new r0(this));
        this.f287152s = oh5.h.a(new u0(this));
        this.f287153t = oh5.h.a(new w0(this));
        maxWidthRecyclerView.N(new p0(this));
    }

    public static final void a(e1 e1Var, ViewGroup viewGroup) {
        int width;
        Drawable drawable;
        int i16;
        e1Var.getClass();
        int i17 = nk.b(a3.f181960a).x;
        int[] iArrS = ah0.v.s(viewGroup);
        boolean z16 = true;
        int i18 = iArrS[1];
        int height = e1Var.e().getHeight();
        ImageView imageView = e1Var.f287139f;
        int height2 = i18 - (height + imageView.getHeight());
        int width2 = iArrS[0] + (viewGroup.getWidth() / 2);
        Context context = e1Var.f287134a;
        int iB = is4.a.b(context, 16);
        if (width2 - (e1Var.e().getWidth() / 2) < iB) {
            width = iB;
        } else {
            int i19 = i17 - iB;
            width = (e1Var.e().getWidth() / 2) + width2 > i19 ? (i19 - e1Var.e().getWidth()) - e1Var.e().getContext().getResources().getDimensionPixelOffset(R.dimen.bj) : width2 - (e1Var.e().getWidth() / 2);
        }
        ViewGroup.LayoutParams layoutParams = e1Var.e().getLayoutParams();
        ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
        if (marginLayoutParams != null) {
            if (width < iB) {
                width = iB;
            }
            marginLayoutParams.leftMargin = width;
            marginLayoutParams.topMargin = height2;
            marginLayoutParams.rightMargin = iB;
        }
        ViewGroup.LayoutParams layoutParams2 = e1Var.e().getLayoutParams();
        ViewGroup.MarginLayoutParams marginLayoutParams2 = layoutParams2 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams2 : null;
        pg pgVarA = qg.a(a3.f181960a);
        System.nanoTime();
        if (!oj.y() && !oj.Q() && !oj.A()) {
            z16 = false;
        }
        String str = com.tencent.mm.sdk.platformtools.z.f182616a;
        int i26 = pgVarA.f196354a;
        if (!z16 && i26 > (i16 = pgVarA.f196355b)) {
            i26 = i16;
        }
        int paddingLeft = (((((i26 - (marginLayoutParams2 != null ? marginLayoutParams2.leftMargin : 0)) - (marginLayoutParams2 != null ? marginLayoutParams2.rightMargin : 0)) - e1Var.e().getPaddingLeft()) - e1Var.e().getPaddingRight()) - e1Var.d().getPaddingLeft()) - e1Var.d().getPaddingRight();
        MaxWidthRecyclerView maxWidthRecyclerView = e1Var.f287145l;
        maxWidthRecyclerView.setMaxWidth(paddingLeft);
        oh5.g gVar = e1Var.f287146m;
        if (((View) ((oh5.n) gVar).getValue()).getVisibility() == 0) {
            ((View) ((oh5.n) gVar).getValue()).getWidth();
        }
        maxWidthRecyclerView.requestLayout();
        Drawable drawable2 = imageView.getDrawable();
        LayerDrawable layerDrawable = drawable2 instanceof LayerDrawable ? (LayerDrawable) drawable2 : null;
        if (layerDrawable != null && (drawable = layerDrawable.getDrawable(0)) != null) {
            drawable.setColorFilter(new PorterDuffColorFilter(context.getResources().getColor(R.color.om), PorterDuff.Mode.SRC_IN));
        }
        ViewGroup.LayoutParams layoutParams3 = imageView.getLayoutParams();
        ViewGroup.MarginLayoutParams marginLayoutParams3 = layoutParams3 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams3 : null;
        if (marginLayoutParams3 != null) {
            marginLayoutParams3.leftMargin = width2 - (imageView.getWidth() / 2);
        }
        View view = e1Var.f287138e;
        view.requestLayout();
        view.post(new q0(e1Var));
    }

    public static final String b(e1 e1Var) {
        ViewGroup viewGroup = e1Var.f287143j;
        if (viewGroup != null) {
            Object tag = viewGroup.getTag(R.id.f2u);
            Integer num = tag instanceof Integer ? (Integer) tag : null;
            if (num != null) {
                String str = rk.C1;
                int iIntValue = (num.intValue() / 4) + 1;
                int iIntValue2 = (num.intValue() + 1) % 4;
                StringBuilder sb6 = new StringBuilder();
                sb6.append(iIntValue);
                sb6.append('-');
                sb6.append(iIntValue2);
                return sb6.toString();
            }
        }
        return "";
    }

    public static final void c(e1 e1Var, s56 s56Var) {
        e1Var.getClass();
        boolean z16 = s56Var.getBoolean(8);
        oh5.g gVar = e1Var.f287146m;
        if (!z16) {
            View view = (View) ((oh5.n) gVar).getValue();
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/live/gift/widget/GiftSkinSelectPanelWidget", "refreshCustomTextEntrance", "(Lcom/tencent/mm/protocal/protobuf/SwitchSkinItem;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/finder/live/gift/widget/GiftSkinSelectPanelWidget", "refreshCustomTextEntrance", "(Lcom/tencent/mm/protocal/protobuf/SwitchSkinItem;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            return;
        }
        View view2 = (View) ((oh5.n) gVar).getValue();
        ArrayList arrayList2 = new ArrayList();
        ThreadLocal threadLocal2 = je0.c.f279565a;
        arrayList2.add(0);
        Collections.reverse(arrayList2);
        ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/finder/live/gift/widget/GiftSkinSelectPanelWidget", "refreshCustomTextEntrance", "(Lcom/tencent/mm/protocal/protobuf/SwitchSkinItem;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(view2, "com/tencent/mm/plugin/finder/live/gift/widget/GiftSkinSelectPanelWidget", "refreshCustomTextEntrance", "(Lcom/tencent/mm/protocal/protobuf/SwitchSkinItem;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        boolean z17 = e1Var.f287140g.getBoolean(4);
        oh5.g gVar2 = e1Var.f287147n;
        oh5.g gVar3 = e1Var.f287148o;
        if (z17) {
            View view3 = (View) ((oh5.n) gVar3).getValue();
            ArrayList arrayList3 = new ArrayList();
            arrayList3.add(8);
            Collections.reverse(arrayList3);
            ie0.a.d(view3, arrayList3.toArray(), "com/tencent/mm/plugin/finder/live/gift/widget/GiftSkinSelectPanelWidget", "refreshCustomTextEntrance", "(Lcom/tencent/mm/protocal/protobuf/SwitchSkinItem;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view3.setVisibility(((Integer) arrayList3.get(0)).intValue());
            ie0.a.f(view3, "com/tencent/mm/plugin/finder/live/gift/widget/GiftSkinSelectPanelWidget", "refreshCustomTextEntrance", "(Lcom/tencent/mm/protocal/protobuf/SwitchSkinItem;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            ((TextView) ((oh5.n) gVar2).getValue()).setText(s56Var.getString(11));
            return;
        }
        View view4 = (View) ((oh5.n) gVar3).getValue();
        ArrayList arrayList4 = new ArrayList();
        arrayList4.add(0);
        Collections.reverse(arrayList4);
        ie0.a.d(view4, arrayList4.toArray(), "com/tencent/mm/plugin/finder/live/gift/widget/GiftSkinSelectPanelWidget", "refreshCustomTextEntrance", "(Lcom/tencent/mm/protocal/protobuf/SwitchSkinItem;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view4.setVisibility(((Integer) arrayList4.get(0)).intValue());
        ie0.a.f(view4, "com/tencent/mm/plugin/finder/live/gift/widget/GiftSkinSelectPanelWidget", "refreshCustomTextEntrance", "(Lcom/tencent/mm/protocal/protobuf/SwitchSkinItem;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        ((TextView) ((oh5.n) gVar2).getValue()).setText(s56Var.getString(9));
        ((TextView) ((oh5.n) e1Var.f287149p).getValue()).setText(String.valueOf((int) (s56Var.getFloat(5) - e1Var.f287141h.field_price)));
    }

    /* JADX WARN: Code restructure failed: missing block: B:197:0x0202, code lost:
    
        r5 = r6.get(r2.f287219e);
        kotlin.jvm.internal.o.f(r5, "get(...)");
        c(r3, (wq4.s56) r5);
        r2.notifyItemRangeChanged(0, r1.size());
     */
    /* JADX WARN: Removed duplicated region for block: B:127:0x003c  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x00b9  */
    /* JADX WARN: Removed duplicated region for block: B:160:0x011b  */
    /* JADX WARN: Removed duplicated region for block: B:185:0x01d0  */
    /* JADX WARN: Removed duplicated region for block: B:189:0x01e5  */
    /* JADX WARN: Removed duplicated region for block: B:198:0x021b  */
    /* JADX WARN: Removed duplicated region for block: B:215:0x0202 A[EDGE_INSN: B:215:0x0202->B:197:0x0202 BREAK  A[LOOP:1: B:187:0x01df->B:194:0x01fc], SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static boolean h(k82.e1 r19, android.view.ViewGroup r20, z52.h r21, boolean r22, boolean r23, int r24, java.lang.Object r25) {
        /*
            Method dump skipped, instructions count: 694
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: k82.e1.h(k82.e1, android.view.ViewGroup, z52.h, boolean, boolean, int, java.lang.Object):boolean");
    }

    public final View d() {
        return (View) ((oh5.n) this.f287151r).getValue();
    }

    public final View e() {
        return (View) ((oh5.n) this.f287150q).getValue();
    }

    public final void f() {
        View view = this.f287138e;
        if (view.getVisibility() == 0) {
            View view2 = this.f287138e;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(4);
            Collections.reverse(arrayList);
            ie0.a.d(view2, arrayList.toArray(), "com/tencent/mm/plugin/finder/live/gift/widget/GiftSkinSelectPanelWidget", "hideWidget", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view2.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view2, "com/tencent/mm/plugin/finder/live/gift/widget/GiftSkinSelectPanelWidget", "hideWidget", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            this.f287135b.removeView(view);
        }
    }

    public final void g(ViewGroup viewGroup, boolean z16, boolean z17) {
        if (z17) {
            View view = this.f287138e;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(4);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/live/gift/widget/GiftSkinSelectPanelWidget", "refreshCustomGiftGuideText", "(Landroid/view/ViewGroup;ZZ)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/finder/live/gift/widget/GiftSkinSelectPanelWidget", "refreshCustomGiftGuideText", "(Landroid/view/ViewGroup;ZZ)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            this.f287138e.getViewTreeObserver().addOnGlobalLayoutListener(new d1(this, viewGroup));
        }
        oh5.g gVar = this.f287153t;
        TextView textView = (TextView) ((oh5.n) gVar).getValue();
        Context context = this.f287134a;
        textView.setText(z16 ? context.getString(R.string.dbx) : context.getString(R.string.dbw));
        View viewD = d();
        ArrayList arrayList2 = new ArrayList();
        ThreadLocal threadLocal2 = je0.c.f279565a;
        arrayList2.add(8);
        Collections.reverse(arrayList2);
        ie0.a.d(viewD, arrayList2.toArray(), "com/tencent/mm/plugin/finder/live/gift/widget/GiftSkinSelectPanelWidget", "refreshCustomGiftGuideText", "(Landroid/view/ViewGroup;ZZ)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewD.setVisibility(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(viewD, "com/tencent/mm/plugin/finder/live/gift/widget/GiftSkinSelectPanelWidget", "refreshCustomGiftGuideText", "(Landroid/view/ViewGroup;ZZ)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        ((TextView) ((oh5.n) this.f287152s).getValue()).setVisibility(8);
        ((TextView) ((oh5.n) gVar).getValue()).setVisibility(0);
    }
}
