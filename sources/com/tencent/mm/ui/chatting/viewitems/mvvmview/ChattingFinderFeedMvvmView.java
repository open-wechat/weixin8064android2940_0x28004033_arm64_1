package com.tencent.mm.ui.chatting.viewitems.mvvmview;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.util.Size;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import b32.g1;
import b32.l;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.mvvm.MvvmView;
import com.tencent.mm.plugin.finder.feed.RoundLinearLayout;
import com.tencent.mm.plugin.finder.storage.f40;
import com.tencent.mm.plugin.sns.ui.view.ImageIndicatorView;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.gk;
import com.tencent.mm.ui.oj;
import com.tencent.mm.view.NinePatchCropImageView;
import fj0.d;
import hl.k;
import hn.b;
import ie0.a;
import java.util.ArrayList;
import java.util.Collections;
import je0.c;
import ju0.i;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import oe2.o1;
import oe2.p1;
import oe2.z3;
import pp2.f5;
import yw0.p;

@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B'\b\u0007\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\r\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u000f\u00a2\u0006\u0004\b\u0011\u0010\u0012R\"\u0010\n\u001a\u00020\u00038\u0006@\u0006X\u0086.\u00a2\u0006\u0012\n\u0004\b\u0004\u0010\u0005\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\t\u00a8\u0006\u0013"}, d2 = {"Lcom/tencent/mm/ui/chatting/viewitems/mvvmview/ChattingFinderFeedMvvmView;", "Lcom/tencent/mm/mvvm/MvvmView;", "Lju0/i;", "Lhl/k;", "f", "Lhl/k;", "getHolder", "()Lhl/k;", "setHolder", "(Lhl/k;)V", "holder", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "def", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "app_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes7.dex */
public final class ChattingFinderFeedMvvmView extends MvvmView<i> {

    /* renamed from: f, reason: from kotlin metadata */
    public k holder;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ChattingFinderFeedMvvmView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        o.g(context, "context");
    }

    @Override // com.tencent.mm.mvvm.MvvmView
    public View a(Context context) {
        o.g(context, "context");
        View viewInflate = LayoutInflater.from(context).inflate(R.layout.dz6, (ViewGroup) this, false);
        setHolder(new k(viewInflate));
        o.f(viewInflate, "getInflateRootView(...)");
        return viewInflate;
    }

    @Override // com.tencent.mm.mvvm.MvvmView
    public void c(p pVar, p pVar2) {
        String str;
        Drawable drawableE;
        i iVar = (i) pVar2;
        if (iVar == null) {
            return;
        }
        k holder = getHolder();
        ImageView imageView = (ImageView) holder.b().findViewById(R.id.bnk);
        TextView textView = (TextView) holder.b().findViewById(R.id.bnp);
        ImageView imageView2 = (ImageView) holder.b().findViewById(R.id.bne);
        RoundLinearLayout roundLinearLayoutA = holder.a();
        o.f(roundLinearLayoutA, "getChattingClickArea(...)");
        Size size = iVar.f284205e;
        roundLinearLayoutA.setOnClickListener(iVar.Q);
        ViewGroup.LayoutParams layoutParams = roundLinearLayoutA.getLayoutParams();
        o.e(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
        layoutParams.width = size.getWidth();
        layoutParams.height = size.getHeight();
        roundLinearLayoutA.setLayoutParams(layoutParams);
        RoundLinearLayout roundLinearLayoutA2 = holder.a();
        o.f(roundLinearLayoutA2, "getChattingClickArea(...)");
        String str2 = iVar.f284206f;
        if (str2 == null) {
            str2 = "";
        }
        roundLinearLayoutA2.setContentDescription(str2);
        ImageView imageView3 = holder.f262744g;
        View view = holder.f262738a;
        if (imageView3 == null) {
            holder.f262744g = (ImageView) view.findViewById(R.id.bo1);
        }
        ImageView imageView4 = holder.f262744g;
        o.f(imageView4, "getChattingItemFinderThumb(...)");
        Size size2 = iVar.f284209i;
        int i16 = iVar.f284210m;
        String str3 = iVar.f284207g;
        String str4 = iVar.f284208h;
        l lVar = l.f11570a;
        if (str3 != null) {
            ((f5) n0.c(f5.class)).getClass();
            str = "";
            lVar.d(str3, imageView4, o1.E);
        } else {
            str = "";
        }
        if (str4 != null) {
            ((f5) n0.c(f5.class)).getClass();
            lVar.d(str4, null, o1.C);
        }
        ViewGroup.LayoutParams layoutParams2 = imageView4.getLayoutParams();
        FrameLayout.LayoutParams layoutParams3 = layoutParams2 instanceof FrameLayout.LayoutParams ? (FrameLayout.LayoutParams) layoutParams2 : null;
        if (layoutParams3 != null) {
            layoutParams3.width = size2.getWidth();
            layoutParams3.height = size2.getHeight();
            imageView4.setLayoutParams(layoutParams3);
            imageView4.setVisibility(i16);
            if (imageView4 instanceof NinePatchCropImageView) {
                ((NinePatchCropImageView) imageView4).setNinePatchId(R.drawable.c0j);
            }
        }
        RoundLinearLayout roundLinearLayoutA3 = holder.a();
        o.f(roundLinearLayoutA3, "getChattingClickArea(...)");
        Size size3 = iVar.f284205e;
        roundLinearLayoutA3.setOnClickListener(iVar.Q);
        ViewGroup.LayoutParams layoutParams4 = roundLinearLayoutA3.getLayoutParams();
        o.e(layoutParams4, "null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
        layoutParams4.width = size3.getWidth();
        layoutParams4.height = size3.getHeight();
        roundLinearLayoutA3.setLayoutParams(layoutParams4);
        if (holder.f262746i == null) {
            holder.f262746i = (TextView) view.findViewById(R.id.bni);
        }
        TextView textView2 = holder.f262746i;
        o.f(textView2, "getChattingItemFinderDesc(...)");
        CharSequence charSequence = iVar.f284211n;
        int i17 = iVar.f284212o;
        if (charSequence == null) {
            charSequence = str;
        }
        textView2.setText(charSequence);
        textView2.setVisibility(i17);
        if (holder.f262743f == null) {
            holder.f262743f = (TextView) view.findViewById(R.id.bo0);
        }
        TextView textView3 = holder.f262743f;
        o.f(textView3, "getChattingItemFinderText(...)");
        CharSequence charSequence2 = iVar.f284213p;
        int i18 = iVar.f284214q;
        if (charSequence2 == null) {
            charSequence2 = str;
        }
        textView3.setText(charSequence2);
        textView3.setVisibility(i18);
        if (holder.f262740c == null) {
            holder.f262740c = (ImageView) view.findViewById(R.id.bno);
        }
        ImageView imageView5 = holder.f262740c;
        o.f(imageView5, "getChattingItemFinderMediaType(...)");
        imageView5.setVisibility(iVar.f284215r);
        if (holder.f262749l == null) {
            holder.f262749l = (ImageIndicatorView) view.findViewById(R.id.bnn);
        }
        ImageIndicatorView imageIndicatorView = holder.f262749l;
        o.f(imageIndicatorView, "getChattingItemFinderImageIndicator(...)");
        int i19 = iVar.f284217t;
        int i26 = iVar.f284218u;
        int i27 = iVar.f284216s;
        int i28 = iVar.f284219v;
        imageIndicatorView.f160785e = i27;
        imageIndicatorView.f160789i = i26;
        imageIndicatorView.f160788h = i19;
        imageIndicatorView.setVisibility(i28);
        if (holder.f262741d == null) {
            holder.f262741d = (LinearLayout) view.findViewById(R.id.qz_);
        }
        LinearLayout linearLayout = holder.f262741d;
        o.f(linearLayout, "getLayoutCoverImageCounter(...)");
        CharSequence charSequence3 = iVar.f284221x;
        int i29 = iVar.f284220w;
        TextView textView4 = (TextView) linearLayout.findViewById(R.id.pth);
        if (textView4 != null) {
            textView4.setText(charSequence3);
        }
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = c.f279565a;
        arrayList.add(Integer.valueOf(i29));
        Collections.reverse(arrayList);
        a.d(linearLayout, arrayList.toArray(), "com/tencent/mm/ui/chatting/viewitems/mvvmview/ChattingFinderFeedMvvmView", "updateCoverImageCounter", "(Landroid/view/View;Ljava/lang/CharSequence;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        linearLayout.setVisibility(((Integer) arrayList.get(0)).intValue());
        a.f(linearLayout, "com/tencent/mm/ui/chatting/viewitems/mvvmview/ChattingFinderFeedMvvmView", "updateCoverImageCounter", "(Landroid/view/View;Ljava/lang/CharSequence;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        LinearLayout linearLayoutB = holder.b();
        o.f(linearLayoutB, "getLlCoverBottomMask(...)");
        int i36 = iVar.f284222y;
        int i37 = iVar.f284223z;
        int i38 = iVar.A;
        b.b(linearLayoutB, i36, i37);
        linearLayoutB.setVisibility(i38);
        if (imageView != null && (drawableE = gk.e(imageView.getContext(), R.raw.icons_filled_channel, is4.a.d(imageView.getContext(), R.color.a7))) != null) {
            imageView.setImageDrawable(drawableE);
        }
        if (textView != null) {
            CharSequence charSequence4 = iVar.B;
            boolean z16 = iVar.C;
            textView.setText(charSequence4);
            if (z16) {
                oj.o0(textView.getPaint(), 0.8f);
            } else {
                oj.q0(textView.getPaint());
            }
        }
        if (textView != null && imageView2 != null) {
            int i39 = iVar.D;
            String str5 = iVar.E;
            int i46 = iVar.F;
            ((f5) n0.c(f5.class)).getClass();
            g1.f11555a.c(textView, i46, imageView2, i39, str5);
        }
        View viewFindViewById = view.findViewById(R.id.fsk);
        if (viewFindViewById != null) {
            int i47 = iVar.G;
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(Integer.valueOf(i47));
            Collections.reverse(arrayList2);
            a.d(viewFindViewById, arrayList2.toArray(), "com/tencent/mm/ui/chatting/viewitems/mvvmview/ChattingFinderFeedMvvmView", "updateMemberWaterMark", "(Landroid/view/View;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById.setVisibility(((Integer) arrayList2.get(0)).intValue());
            a.f(viewFindViewById, "com/tencent/mm/ui/chatting/viewitems/mvvmview/ChattingFinderFeedMvvmView", "updateMemberWaterMark", "(Landroid/view/View;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        if (holder.f262747j == null) {
            holder.f262747j = (TextView) view.findViewById(R.id.r1f);
        }
        TextView textView5 = holder.f262747j;
        o.f(textView5, "getTvFooterTitle(...)");
        CharSequence charSequence5 = iVar.H;
        int i48 = iVar.I;
        if (charSequence5 == null) {
            charSequence5 = str;
        }
        textView5.setText(charSequence5);
        textView5.setVisibility(i48);
        if (holder.f262745h == null) {
            holder.f262745h = (LinearLayout) view.findViewById(R.id.qzc);
        }
        LinearLayout linearLayout2 = holder.f262745h;
        o.f(linearLayout2, "getLlFooterContainer(...)");
        int i49 = iVar.f284203J;
        int i56 = iVar.K;
        linearLayout2.setPadding(linearLayout2.getPaddingLeft(), i49, linearLayout2.getPaddingRight(), linearLayout2.getPaddingBottom());
        linearLayout2.setVisibility(i56);
        if (holder.f262750m == null) {
            holder.f262750m = (ImageView) view.findViewById(R.id.qz5);
        }
        ImageView imageView6 = holder.f262750m;
        o.f(imageView6, "getIvFooterAvatar(...)");
        String str6 = iVar.L;
        Size size4 = iVar.M;
        p1 p1Var = p1.f319052a;
        d dVarA = p1Var.a();
        ((f5) n0.c(f5.class)).getClass();
        boolean z17 = x8.f182599a;
        if (str6 == null) {
            str6 = str;
        }
        dVarA.c(new z3(str6, f40.f119622f), imageView6, p1Var.h(o1.f319034p));
        ViewGroup.LayoutParams layoutParams5 = imageView6.getLayoutParams();
        o.e(layoutParams5, "null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
        LinearLayout.LayoutParams layoutParams6 = (LinearLayout.LayoutParams) layoutParams5;
        layoutParams6.width = size4.getWidth();
        layoutParams6.height = size4.getHeight();
        imageView6.setLayoutParams(layoutParams6);
        if (holder.f262742e == null) {
            holder.f262742e = (TextView) view.findViewById(R.id.r1e);
        }
        TextView textView6 = holder.f262742e;
        o.f(textView6, "getTvFooterNickName(...)");
        CharSequence charSequence6 = iVar.N;
        int i57 = iVar.P;
        textView6.setText(charSequence6);
        textView6.setTextSize(0, i57);
        setOnClickListener(iVar.Q);
        setOnLongClickListener(null);
        setOnTouchListener(null);
    }

    public final k getHolder() {
        k kVar = this.holder;
        if (kVar != null) {
            return kVar;
        }
        o.o("holder");
        throw null;
    }

    public final void setHolder(k kVar) {
        o.g(kVar, "<set-?>");
        this.holder = kVar;
    }

    public /* synthetic */ ChattingFinderFeedMvvmView(Context context, AttributeSet attributeSet, int i16, int i17, kotlin.jvm.internal.i iVar) {
        this(context, (i17 & 2) != 0 ? null : attributeSet, (i17 & 4) != 0 ? 0 : i16);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ChattingFinderFeedMvvmView(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        o.g(context, "context");
    }
}
