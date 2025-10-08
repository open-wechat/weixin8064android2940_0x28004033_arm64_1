package com.tencent.mm.ui.chatting.viewitems;

import android.content.Context;
import android.content.Intent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.view.animation.Animation;
import android.widget.CheckBox;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.ui.base.AnimImageView;
import com.tencent.mm.ui.chatting.TextPreviewUI;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes7.dex */
public final class nr extends g0 {
    public RelativeLayout A;
    public TextView B;
    public Animation C;
    public View D;

    /* renamed from: b, reason: collision with root package name */
    public int f191914b;

    /* renamed from: c, reason: collision with root package name */
    public TextView f191915c;

    /* renamed from: d, reason: collision with root package name */
    public TextView f191916d;

    /* renamed from: e, reason: collision with root package name */
    public AnimImageView f191917e;

    /* renamed from: f, reason: collision with root package name */
    public ViewStub f191918f;

    /* renamed from: g, reason: collision with root package name */
    public ViewStub f191919g;

    /* renamed from: h, reason: collision with root package name */
    public ChattingItemTranslate f191920h;

    /* renamed from: i, reason: collision with root package name */
    public ChattingItemTranslate f191921i;

    /* renamed from: j, reason: collision with root package name */
    public o55.r f191922j;

    /* renamed from: k, reason: collision with root package name */
    public r55.t f191923k;

    /* renamed from: l, reason: collision with root package name */
    public o55.r f191924l;

    /* renamed from: m, reason: collision with root package name */
    public r55.t f191925m;

    /* renamed from: n, reason: collision with root package name */
    public CharSequence f191926n = "";

    /* renamed from: o, reason: collision with root package name */
    public FrameLayout f191927o;

    /* renamed from: p, reason: collision with root package name */
    public FrameLayout f191928p;

    /* renamed from: q, reason: collision with root package name */
    public ImageView f191929q;

    /* renamed from: r, reason: collision with root package name */
    public TextView f191930r;

    /* renamed from: s, reason: collision with root package name */
    public ProgressBar f191931s;

    /* renamed from: t, reason: collision with root package name */
    public AnimImageView f191932t;

    /* renamed from: u, reason: collision with root package name */
    public TextView f191933u;

    /* renamed from: v, reason: collision with root package name */
    public ProgressBar f191934v;

    /* renamed from: w, reason: collision with root package name */
    public TextView f191935w;

    /* renamed from: x, reason: collision with root package name */
    public ImageView f191936x;

    /* renamed from: y, reason: collision with root package name */
    public RelativeLayout f191937y;

    /* renamed from: z, reason: collision with root package name */
    public TextView f191938z;

    public static void a(Context context, CharSequence charSequence, nx4.c cVar, com.tencent.mm.storage.i8 i8Var) {
        Intent intent = new Intent(context, (Class<?>) TextPreviewUI.class);
        intent.putExtra("key_chat_from", context.getClass().getName());
        intent.putExtra("key_chat_text", charSequence);
        intent.putExtra("Chat_Msg_Id", i8Var.getMsgId());
        intent.putExtra("Chat_User", i8Var.V0());
        if (cVar != null) {
            intent.putExtra("is_group_chat", cVar.B());
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(intent);
        Collections.reverse(arrayList);
        ie0.a.d(context, arrayList.toArray(), "com/tencent/mm/ui/chatting/viewitems/ChattingItemVoice$VoiceItemHolder", "goPreviewText", "(Landroid/content/Context;Ljava/lang/CharSequence;Lcom/tencent/mm/ui/chatting/context/ChattingContext;Lcom/tencent/mm/storage/MsgInfo;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        context.startActivity((Intent) arrayList.get(0));
        ie0.a.f(context, "com/tencent/mm/ui/chatting/viewitems/ChattingItemVoice$VoiceItemHolder", "goPreviewText", "(Landroid/content/Context;Ljava/lang/CharSequence;Lcom/tencent/mm/ui/chatting/context/ChattingContext;Lcom/tencent/mm/storage/MsgInfo;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        tw4.f.h(context);
    }

    public static int c(int i16) {
        int i17;
        if (i16 <= 2) {
            return 80;
        }
        if (i16 < 10) {
            i17 = i16 - 2;
        } else {
            if (i16 >= 60) {
                return 204;
            }
            i17 = (i16 / 10) + 7;
        }
        return (i17 * 9) + 80;
    }

    public static void d(nr nrVar, boolean z16) {
        View view = nrVar.D;
        if (view != null) {
            RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) view.getLayoutParams();
            int i16 = z16 ? R.id.f40379bs0 : R.id.brr;
            if (i16 != layoutParams.getRule(3)) {
                layoutParams.addRule(3, i16);
                nrVar.D.setLayoutParams(layoutParams);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:114:0x0517  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x0578  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x059a  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x05bd  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x05c1  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x05dd  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x05df  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00f9  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x01e0  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0393  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x039e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void e(com.tencent.mm.ui.chatting.viewitems.a0 r37, com.tencent.mm.ui.chatting.viewitems.nr r38, com.tencent.mm.storage.i8 r39, com.tencent.mm.ui.chatting.adapter.q r40, nx4.c r41, boolean r42, boolean r43, android.view.View.OnLongClickListener r44, com.tencent.mm.ui.chatting.a6 r45) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 1519
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.ui.chatting.viewitems.nr.e(com.tencent.mm.ui.chatting.viewitems.a0, com.tencent.mm.ui.chatting.viewitems.nr, com.tencent.mm.storage.i8, com.tencent.mm.ui.chatting.adapter.q, nx4.c, boolean, boolean, android.view.View$OnLongClickListener, com.tencent.mm.ui.chatting.a6):void");
    }

    public static void f(nr nrVar, int i16, int i17, boolean z16, boolean z17, boolean z18) {
        nrVar.stateIV.setVisibility(i17);
        nrVar.f191930r.setVisibility(i17);
        nrVar.f191927o.setVisibility(i17);
        if (z16) {
            nrVar.f191932t.setVisibility(i16);
            nrVar.f191933u.setVisibility(i17);
            return;
        }
        TextView textView = nrVar.f191935w;
        if (textView != null) {
            textView.setVisibility(i16);
        }
        TextView textView2 = nrVar.f191935w;
        if (textView2 == null || textView2.getVisibility() != 0) {
            d(nrVar, false);
        } else {
            d(nrVar, true);
        }
    }

    public g0 b(View view, boolean z16, boolean z17) {
        super.create(view);
        this.timeTV = (TextView) view.findViewById(R.id.f40375br1);
        this.userTV = (TextView) view.findViewById(R.id.brc);
        this.f191916d = (TextView) view.findViewById(R.id.brp);
        this.checkBox = (CheckBox) view.findViewById(R.id.bkf);
        this.maskView = view.findViewById(R.id.bpa);
        this.stateIV = (ImageView) view.findViewById(R.id.bqx);
        this.f191930r = (TextView) view.findViewById(R.id.bkl);
        this.f191927o = (FrameLayout) view.findViewById(R.id.brq);
        this.f191931s = (ProgressBar) view.findViewById(R.id.brm);
        this.f191918f = (ViewStub) view.findViewById(R.id.ojd);
        this.f191919g = (ViewStub) view.findViewById(R.id.u5f);
        this.f191915c = (TextView) view.findViewById(R.id.brn);
        AnimImageView animImageView = (AnimImageView) view.findViewById(R.id.brl);
        this.f191917e = animImageView;
        animImageView.setType(1);
        this.A = (RelativeLayout) view.findViewById(R.id.blz);
        this.B = (TextView) view.findViewById(R.id.bly);
        this.D = view.findViewById(R.id.f43573u21);
        if (z16) {
            this.f191917e.setFromVoice(true);
            this.f191917e.setFromGroup(z17);
            this.f191933u = (TextView) view.findViewById(R.id.bix);
            AnimImageView animImageView2 = (AnimImageView) view.findViewById(R.id.bro);
            this.f191932t = animImageView2;
            animImageView2.setFromVoice(true);
            this.f191932t.setFromGroup(z17);
            this.f191932t.setType(0);
            this.f191936x = (ImageView) view.findViewById(R.id.blt);
            this.f191937y = (RelativeLayout) view.findViewById(R.id.blv);
            this.f191938z = (TextView) view.findViewById(R.id.blu);
        } else {
            this.f191928p = (FrameLayout) view.findViewById(R.id.brx);
            this.f191929q = (ImageView) view.findViewById(R.id.bry);
            this.f191934v = (ProgressBar) view.findViewById(R.id.brz);
            this.uploadingPB = (ProgressBar) view.findViewById(R.id.ott);
            this.f191935w = (TextView) view.findViewById(R.id.f40379bs0);
            this.f191917e.setFromVoice(false);
            this.f191917e.setFromGroup(z17);
        }
        ((t75.l) ((t75.k) bv4.n0.c(t75.k.class))).Ca();
        in.a0 a0Var = new in.a0();
        uy4.b bVar = a0Var.f271127b;
        a0Var.f271127b = null;
        a0Var.c(bVar, null);
        View viewA = a0Var.a(view.getContext());
        View viewFindViewById = viewA.findViewById(R.id.tqd);
        ((RelativeLayout) this.D.getParent()).addView(viewA);
        RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) viewA.getLayoutParams();
        layoutParams.addRule(3, R.id.f43573u21);
        if (z16) {
            layoutParams.addRule(5, R.id.brc);
        } else {
            layoutParams.addRule(0, R.id.f40331bk4);
            layoutParams.addRule(7, R.id.brc);
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) viewFindViewById.getLayoutParams();
            marginLayoutParams.leftMargin = 0;
            marginLayoutParams.rightMargin = is4.a.b(viewFindViewById.getContext(), 5);
            viewFindViewById.setLayoutParams(marginLayoutParams);
        }
        setQuoteView(a0Var);
        return this;
    }

    public final void g() {
        Animation animation = this.C;
        if (animation != null) {
            animation.cancel();
            this.C = null;
        }
    }

    @Override // com.tencent.mm.ui.chatting.viewitems.g0
    public View getMainContainerView() {
        return this.f191927o;
    }
}
