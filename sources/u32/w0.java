package u32;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.convert.comment.FinderCommentImageGalleryView;
import com.tencent.mm.plugin.finder.storage.FinderItem;
import com.tencent.mm.plugin.finder.storage.ld0;
import com.tencent.mm.plugin.finder.view.CollapsibleTextView;
import com.tencent.mm.ui.widget.imageview.WeImageView;

/* loaded from: classes2.dex */
public final class w0 extends c75.r {

    /* renamed from: e, reason: collision with root package name */
    public final FinderItem f369523e;

    /* renamed from: f, reason: collision with root package name */
    public final int f369524f;

    /* renamed from: g, reason: collision with root package name */
    public final h52.n f369525g;

    /* renamed from: h, reason: collision with root package name */
    public final di5.l f369526h;

    /* renamed from: i, reason: collision with root package name */
    public final di5.l f369527i;

    /* renamed from: m, reason: collision with root package name */
    public final di5.l f369528m;

    public w0(FinderItem feedObj, int i16, h52.n menuData, di5.l onLikeComment, di5.l onOpenCommentInputFooter, di5.l onRunDragAnimation) {
        kotlin.jvm.internal.o.g(feedObj, "feedObj");
        kotlin.jvm.internal.o.g(menuData, "menuData");
        kotlin.jvm.internal.o.g(onLikeComment, "onLikeComment");
        kotlin.jvm.internal.o.g(onOpenCommentInputFooter, "onOpenCommentInputFooter");
        kotlin.jvm.internal.o.g(onRunDragAnimation, "onRunDragAnimation");
        this.f369523e = feedObj;
        this.f369524f = i16;
        this.f369525g = menuData;
        this.f369526h = onLikeComment;
        this.f369527i = onOpenCommentInputFooter;
        this.f369528m = onRunDragAnimation;
    }

    public static final void n(w0 w0Var, View view) {
        w0Var.getClass();
        if (view.getWidth() > 0) {
            View viewFindViewById = view.findViewById(R.id.hke);
            TextView textView = (TextView) view.findViewById(R.id.oog);
            View viewFindViewById2 = view.findViewById(R.id.tao);
            TextView textView2 = (TextView) view.findViewById(R.id.u2p);
            TextView textView3 = (TextView) view.findViewById(R.id.u2i);
            View viewFindViewById3 = view.findViewById(R.id.u2w);
            View viewFindViewById4 = view.findViewById(R.id.tez);
            int width = view.findViewById(R.id.tes).getWidth();
            kotlin.jvm.internal.o.d(viewFindViewById);
            int iP = w0Var.p(viewFindViewById);
            int iP2 = viewFindViewById2.getVisibility() == 0 ? w0Var.p(viewFindViewById2) : 0;
            kotlin.jvm.internal.o.d(textView2);
            int iQ = w0Var.q(textView2);
            kotlin.jvm.internal.o.d(textView3);
            int iQ2 = w0Var.q(textView3);
            kotlin.jvm.internal.o.d(viewFindViewById3);
            int iP3 = w0Var.p(viewFindViewById3);
            kotlin.jvm.internal.o.d(viewFindViewById4);
            int iP4 = w0Var.p(viewFindViewById4);
            kotlin.jvm.internal.o.d(textView);
            int iO = j42.a1.o(textView);
            com.tencent.mm.sdk.platformtools.m2.j("FinderCommentImageFlowConvert", "Width all:" + width + " avatar:" + iP + " finderIcon:" + iP2 + " ipRegion:" + iQ, null);
            com.tencent.mm.sdk.platformtools.m2.j("FinderCommentImageFlowConvert", "Width commentTime:" + iQ2 + " reply:" + iP3 + " thumbLikeContainer:" + iP4 + " char:" + iO, null);
            int i16 = ((((((width - iP) - iP2) - iQ) - iQ2) - iP3) - iP4) - iO;
            int i17 = (int) (((float) iO) * 2.5f);
            if (i16 < i17) {
                i16 = i17;
            }
            textView.setMaxWidth(i16);
        }
    }

    @Override // c75.r
    public int e() {
        return R.layout.e2g;
    }

    /* JADX WARN: Removed duplicated region for block: B:115:0x0360  */
    @Override // c75.r
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void h(c75.s0 r28, c75.c r29, int r30, int r31, boolean r32, java.util.List r33) {
        /*
            Method dump skipped, instructions count: 1287
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: u32.w0.h(c75.s0, c75.c, int, int, boolean, java.util.List):void");
    }

    @Override // c75.r
    public void i(RecyclerView recyclerView, c75.s0 holder, int i16) {
        kotlin.jvm.internal.o.g(recyclerView, "recyclerView");
        kotlin.jvm.internal.o.g(holder, "holder");
        FinderCommentImageGalleryView finderCommentImageGalleryView = (FinderCommentImageGalleryView) holder.n(R.id.tam);
        finderCommentImageGalleryView.setMenuData(this.f369525g);
        finderCommentImageGalleryView.setSingleClickOverListener(new t0(this, holder));
        finderCommentImageGalleryView.setOnItemSelectedListener(new u0(this, finderCommentImageGalleryView));
        holder.n(R.id.sl7).setClickable(true);
        CollapsibleTextView collapsibleTextView = (CollapsibleTextView) holder.n(R.id.u2h);
        Object obj = u3.j.f369215a;
        Context context = holder.f20431e;
        int iA = u3.f.a(context, R.color.BW_100_Alpha_0_8);
        int iA2 = u3.f.a(context, R.color.f35825ai2);
        collapsibleTextView.f123043p.setTextColor(iA);
        collapsibleTextView.f123044q.setTextColor(iA2);
        float dimension = context.getResources().getDimension(R.dimen.f36492cb) * is4.a.q(context);
        collapsibleTextView.f123044q.setTextSize(0, dimension);
        collapsibleTextView.f123043p.setTextSize(0, dimension);
        collapsibleTextView.setOnClickListener(new v0(this, holder));
    }

    public final void o(c75.s0 s0Var, sf2.y0 y0Var) {
        jm2.m1 m1Var = jm2.m1.f281151h;
        FinderItem finderItem = this.f369523e;
        long j16 = finderItem.field_id;
        ld0 ld0Var = y0Var.f355659d;
        int i16 = this.f369524f;
        r(s0Var, m1Var.i(j16, ld0Var, i16), m1Var.b(finderItem.field_id, y0Var.f355659d, i16));
        ((ViewGroup) s0Var.n(R.id.tez)).setOnClickListener(new q0(this, s0Var, y0Var));
    }

    public final int p(View view) {
        int width = view.getWidth();
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        int iC = width + (layoutParams instanceof ViewGroup.MarginLayoutParams ? g4.y.c((ViewGroup.MarginLayoutParams) layoutParams) : 0);
        ViewGroup.LayoutParams layoutParams2 = view.getLayoutParams();
        return iC + (layoutParams2 instanceof ViewGroup.MarginLayoutParams ? g4.y.b((ViewGroup.MarginLayoutParams) layoutParams2) : 0);
    }

    public final int q(TextView textView) {
        int iQ = j42.a1.q(textView, textView.getPaddingStart() + textView.getPaddingEnd());
        ViewGroup.LayoutParams layoutParams = textView.getLayoutParams();
        int iC = iQ + (layoutParams instanceof ViewGroup.MarginLayoutParams ? g4.y.c((ViewGroup.MarginLayoutParams) layoutParams) : 0);
        ViewGroup.LayoutParams layoutParams2 = textView.getLayoutParams();
        return iC + (layoutParams2 instanceof ViewGroup.MarginLayoutParams ? g4.y.b((ViewGroup.MarginLayoutParams) layoutParams2) : 0);
    }

    public final void r(c75.s0 s0Var, boolean z16, int i16) {
        int iA;
        TextView textView = (TextView) s0Var.n(R.id.f43637u33);
        if (i16 > 0) {
            textView.setVisibility(0);
            textView.setText(com.tencent.mm.plugin.finder.assist.w2.d(i16));
        } else {
            textView.setVisibility(8);
            textView.setText("");
        }
        Context context = s0Var.f20431e;
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        if (this.f369523e.isCommentClose()) {
            Object obj = u3.j.f369215a;
            iA = u3.f.a(context, R.color.BW_90);
        } else if (z16) {
            Object obj2 = u3.j.f369215a;
            iA = u3.f.a(context, R.color.Red_100);
        } else {
            Object obj3 = u3.j.f369215a;
            iA = u3.f.a(context, R.color.BW_100_Alpha_0_5);
        }
        textView.setTextColor(iA);
        WeImageView weImageView = (WeImageView) s0Var.n(R.id.tat);
        weImageView.setImageResource(z16 ? R.raw.icons_filled_good : R.raw.icons_outlined_star_new);
        weImageView.setIconColor(iA);
        ViewGroup.LayoutParams layoutParams = weImageView.getLayoutParams();
        if (layoutParams != null) {
            int iH = is4.a.h(context, R.dimen.f36506cn);
            layoutParams.width = iH;
            layoutParams.height = iH;
        }
    }
}
