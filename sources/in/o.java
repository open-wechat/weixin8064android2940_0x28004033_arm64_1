package in;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.util.Size;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import b32.g1;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.feed.RoundLinearLayout;
import com.tencent.mm.plugin.finder.storage.f40;
import com.tencent.mm.plugin.sns.ui.view.ImageIndicatorView;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.gk;
import com.tencent.mm.ui.oj;
import com.tencent.mm.view.NinePatchCropImageView;
import java.util.ArrayList;
import java.util.Collections;
import oe2.o1;
import oe2.p1;
import oe2.z3;
import pp2.f5;

/* loaded from: classes7.dex */
public final class o implements yw0.n {

    /* renamed from: a, reason: collision with root package name */
    public hl.e0 f271184a;

    /* renamed from: b, reason: collision with root package name */
    public ux4.c f271185b;

    @Override // yw0.n
    public View a(Context context) {
        kotlin.jvm.internal.o.g(context, "context");
        if (this.f271184a == null) {
            this.f271184a = new hl.e0(LayoutInflater.from(context).inflate(R.layout.dn6, (ViewGroup) null));
            c(null, this.f271185b);
        }
        hl.e0 e0Var = this.f271184a;
        kotlin.jvm.internal.o.d(e0Var);
        View view = e0Var.f262585a;
        kotlin.jvm.internal.o.f(view, "getInflateRootView(...)");
        return view;
    }

    @Override // yw0.n
    public void b(yw0.p pVar) {
        ux4.c cVar = (ux4.c) pVar;
        ux4.c cVar2 = this.f271185b;
        this.f271185b = cVar;
        c(cVar2, cVar);
    }

    public final void c(ux4.c cVar, ux4.c cVar2) {
        hl.e0 e0Var;
        Drawable drawableE;
        if (cVar2 == null || (e0Var = this.f271184a) == null) {
            return;
        }
        ImageView imageView = (ImageView) e0Var.b().findViewById(R.id.bnk);
        TextView textView = (TextView) e0Var.b().findViewById(R.id.bnp);
        ImageView imageView2 = (ImageView) e0Var.b().findViewById(R.id.bne);
        RoundLinearLayout roundLinearLayoutA = e0Var.a();
        kotlin.jvm.internal.o.f(roundLinearLayoutA, "getChattingClickArea(...)");
        Size size = cVar2.f376816e;
        roundLinearLayoutA.setOnClickListener(cVar2.f376817f);
        ViewGroup.LayoutParams layoutParams = roundLinearLayoutA.getLayoutParams();
        kotlin.jvm.internal.o.e(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
        layoutParams.width = size.getWidth();
        layoutParams.height = size.getHeight();
        roundLinearLayoutA.setLayoutParams(layoutParams);
        RoundLinearLayout roundLinearLayoutA2 = e0Var.a();
        kotlin.jvm.internal.o.f(roundLinearLayoutA2, "getChattingClickArea(...)");
        String str = cVar2.f376818g;
        if (str == null) {
            str = "";
        }
        roundLinearLayoutA2.setContentDescription(str);
        ImageView imageView3 = e0Var.f262591g;
        View view = e0Var.f262585a;
        if (imageView3 == null) {
            e0Var.f262591g = (ImageView) view.findViewById(R.id.f40359bo1);
        }
        ImageView imageView4 = e0Var.f262591g;
        kotlin.jvm.internal.o.f(imageView4, "getChattingItemFinderThumb(...)");
        Size size2 = cVar2.f376821m;
        int i16 = cVar2.f376822n;
        String str2 = cVar2.f376819h;
        String str3 = cVar2.f376820i;
        b32.l lVar = b32.l.f11570a;
        if (str2 != null) {
            ((f5) bv4.n0.c(f5.class)).getClass();
            lVar.d(str2, imageView4, o1.E);
        }
        if (str3 != null) {
            ((f5) bv4.n0.c(f5.class)).getClass();
            lVar.d(str3, null, o1.C);
        }
        ViewGroup.LayoutParams layoutParams2 = imageView4.getLayoutParams();
        kotlin.jvm.internal.o.e(layoutParams2, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
        FrameLayout.LayoutParams layoutParams3 = (FrameLayout.LayoutParams) layoutParams2;
        layoutParams3.width = size2.getWidth();
        layoutParams3.height = size2.getHeight();
        imageView4.setLayoutParams(layoutParams3);
        imageView4.setVisibility(i16);
        if (imageView4 instanceof NinePatchCropImageView) {
            ((NinePatchCropImageView) imageView4).setNinePatchId(R.drawable.c0j);
        }
        RoundLinearLayout roundLinearLayoutA3 = e0Var.a();
        kotlin.jvm.internal.o.f(roundLinearLayoutA3, "getChattingClickArea(...)");
        Size size3 = cVar2.f376816e;
        roundLinearLayoutA3.setOnClickListener(cVar2.f376817f);
        ViewGroup.LayoutParams layoutParams4 = roundLinearLayoutA3.getLayoutParams();
        kotlin.jvm.internal.o.e(layoutParams4, "null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
        layoutParams4.width = size3.getWidth();
        layoutParams4.height = size3.getHeight();
        roundLinearLayoutA3.setLayoutParams(layoutParams4);
        if (e0Var.f262593i == null) {
            e0Var.f262593i = (TextView) view.findViewById(R.id.bni);
        }
        TextView textView2 = e0Var.f262593i;
        kotlin.jvm.internal.o.f(textView2, "getChattingItemFinderDesc(...)");
        CharSequence charSequence = cVar2.f376823o;
        int i17 = cVar2.f376824p;
        if (charSequence == null) {
            charSequence = "";
        }
        textView2.setText(charSequence);
        textView2.setVisibility(i17);
        if (e0Var.f262590f == null) {
            e0Var.f262590f = (TextView) view.findViewById(R.id.f40358bo0);
        }
        TextView textView3 = e0Var.f262590f;
        kotlin.jvm.internal.o.f(textView3, "getChattingItemFinderText(...)");
        CharSequence charSequence2 = cVar2.f376825q;
        int i18 = cVar2.f376826r;
        if (charSequence2 == null) {
            charSequence2 = "";
        }
        textView3.setText(charSequence2);
        textView3.setVisibility(i18);
        if (e0Var.f262587c == null) {
            e0Var.f262587c = (ImageView) view.findViewById(R.id.bno);
        }
        ImageView imageView5 = e0Var.f262587c;
        kotlin.jvm.internal.o.f(imageView5, "getChattingItemFinderMediaType(...)");
        imageView5.setVisibility(cVar2.f376827s);
        if (e0Var.f262596l == null) {
            e0Var.f262596l = (ImageIndicatorView) view.findViewById(R.id.bnn);
        }
        ImageIndicatorView imageIndicatorView = e0Var.f262596l;
        kotlin.jvm.internal.o.f(imageIndicatorView, "getChattingItemFinderImageIndicator(...)");
        int i19 = cVar2.f376829u;
        int i26 = cVar2.f376830v;
        int i27 = cVar2.f376828t;
        int i28 = cVar2.f376831w;
        imageIndicatorView.f160785e = i27;
        imageIndicatorView.f160789i = i26;
        imageIndicatorView.f160788h = i19;
        imageIndicatorView.setVisibility(i28);
        if (e0Var.f262588d == null) {
            e0Var.f262588d = (LinearLayout) view.findViewById(R.id.qz_);
        }
        LinearLayout linearLayout = e0Var.f262588d;
        kotlin.jvm.internal.o.f(linearLayout, "getLayoutCoverImageCounter(...)");
        CharSequence charSequence3 = cVar2.f376833y;
        int i29 = cVar2.f376832x;
        TextView textView4 = (TextView) linearLayout.findViewById(R.id.pth);
        if (textView4 != null) {
            textView4.setText(charSequence3);
        }
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Integer.valueOf(i29));
        Collections.reverse(arrayList);
        ie0.a.d(linearLayout, arrayList.toArray(), "com/tencent/mm/chatting/viewfactory/ChattingFinderFeedView", "updateCoverImageCounter", "(Landroid/view/View;Ljava/lang/CharSequence;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        linearLayout.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(linearLayout, "com/tencent/mm/chatting/viewfactory/ChattingFinderFeedView", "updateCoverImageCounter", "(Landroid/view/View;Ljava/lang/CharSequence;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        LinearLayout linearLayoutB = e0Var.b();
        kotlin.jvm.internal.o.f(linearLayoutB, "getLlCoverBottomMask(...)");
        int i36 = cVar2.f376834z;
        int i37 = cVar2.A;
        int i38 = cVar2.B;
        hn.b.b(linearLayoutB, i36, i37);
        linearLayoutB.setVisibility(i38);
        if (imageView != null && (drawableE = gk.e(imageView.getContext(), R.raw.icons_filled_channel, is4.a.d(imageView.getContext(), R.color.f35367a7))) != null) {
            imageView.setImageDrawable(drawableE);
        }
        if (textView != null) {
            CharSequence charSequence4 = cVar2.C;
            boolean z16 = cVar2.D;
            textView.setText(charSequence4);
            if (z16) {
                oj.o0(textView.getPaint(), 0.8f);
            } else {
                oj.q0(textView.getPaint());
            }
        }
        if (textView != null && imageView2 != null) {
            int i39 = cVar2.E;
            String str4 = cVar2.F;
            int i46 = cVar2.G;
            ((f5) bv4.n0.c(f5.class)).getClass();
            g1.f11555a.c(textView, i46, imageView2, i39, str4);
        }
        View viewFindViewById = view.findViewById(R.id.fsk);
        if (viewFindViewById != null) {
            int i47 = cVar2.H;
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(Integer.valueOf(i47));
            Collections.reverse(arrayList2);
            ie0.a.d(viewFindViewById, arrayList2.toArray(), "com/tencent/mm/chatting/viewfactory/ChattingFinderFeedView", "updateMemberWaterMark", "(Landroid/view/View;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(viewFindViewById, "com/tencent/mm/chatting/viewfactory/ChattingFinderFeedView", "updateMemberWaterMark", "(Landroid/view/View;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        if (e0Var.f262594j == null) {
            e0Var.f262594j = (TextView) view.findViewById(R.id.r1f);
        }
        TextView textView5 = e0Var.f262594j;
        kotlin.jvm.internal.o.f(textView5, "getTvFooterTitle(...)");
        CharSequence charSequence5 = cVar2.I;
        int i48 = cVar2.f376814J;
        if (charSequence5 == null) {
            charSequence5 = "";
        }
        textView5.setText(charSequence5);
        textView5.setVisibility(i48);
        if (e0Var.f262592h == null) {
            e0Var.f262592h = (LinearLayout) view.findViewById(R.id.qzc);
        }
        LinearLayout linearLayout2 = e0Var.f262592h;
        kotlin.jvm.internal.o.f(linearLayout2, "getLlFooterContainer(...)");
        int i49 = cVar2.K;
        int i56 = cVar2.L;
        linearLayout2.setPadding(linearLayout2.getPaddingLeft(), i49, linearLayout2.getPaddingRight(), linearLayout2.getPaddingBottom());
        linearLayout2.setVisibility(i56);
        if (e0Var.f262597m == null) {
            e0Var.f262597m = (ImageView) view.findViewById(R.id.qz5);
        }
        ImageView imageView6 = e0Var.f262597m;
        kotlin.jvm.internal.o.f(imageView6, "getIvFooterAvatar(...)");
        String str5 = cVar2.M;
        Size size4 = cVar2.N;
        p1 p1Var = p1.f319052a;
        fj0.d dVarA = p1Var.a();
        ((f5) bv4.n0.c(f5.class)).getClass();
        boolean z17 = x8.f182599a;
        dVarA.c(new z3(str5 != null ? str5 : "", f40.f119622f), imageView6, p1Var.h(o1.f319034p));
        ViewGroup.LayoutParams layoutParams5 = imageView6.getLayoutParams();
        kotlin.jvm.internal.o.e(layoutParams5, "null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
        LinearLayout.LayoutParams layoutParams6 = (LinearLayout.LayoutParams) layoutParams5;
        layoutParams6.width = size4.getWidth();
        layoutParams6.height = size4.getHeight();
        imageView6.setLayoutParams(layoutParams6);
        if (e0Var.f262589e == null) {
            e0Var.f262589e = (TextView) view.findViewById(R.id.r1e);
        }
        TextView textView6 = e0Var.f262589e;
        kotlin.jvm.internal.o.f(textView6, "getTvFooterNickName(...)");
        CharSequence charSequence6 = cVar2.P;
        int i57 = cVar2.Q;
        textView6.setText(charSequence6);
        textView6.setTextSize(0, i57);
    }

    @Override // yw0.n
    public yw0.p getViewModel() {
        return this.f271185b;
    }
}
