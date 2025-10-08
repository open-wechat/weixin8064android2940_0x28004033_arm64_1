package com.tencent.mm.ui.chatting.viewitems;

import android.content.res.Resources;
import android.view.View;
import android.view.ViewStub;
import android.widget.CheckBox;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.ui.base.AnimImageView;
import com.tencent.mm.ui.widget.MMNeat7extView;
import java.util.ArrayList;

/* loaded from: classes7.dex */
public final class cq extends g0 {

    /* renamed from: b */
    public MMNeat7extView f190748b;

    /* renamed from: c */
    public View f190749c;

    /* renamed from: d */
    public ViewStub f190750d;

    /* renamed from: e */
    public ChattingItemTranslate f190751e;

    /* renamed from: f */
    public AnimImageView f190752f;

    /* renamed from: g */
    public ProgressBar f190753g;

    /* renamed from: h */
    public o55.r f190754h;

    /* renamed from: i */
    public r55.t f190755i;

    /* renamed from: j */
    public com.tencent.mm.pluginsdk.ui.span.w f190756j;

    /* renamed from: k */
    public r55.q f190757k;

    /* renamed from: m */
    public o55.r f190759m;

    /* renamed from: n */
    public r55.t f190760n;

    /* renamed from: p */
    public TextView f190762p;

    /* renamed from: q */
    public LinearLayout f190763q;

    /* renamed from: r */
    public TextView f190764r;

    /* renamed from: s */
    public LinearLayout f190765s;

    /* renamed from: t */
    public TextView f190766t;

    /* renamed from: u */
    public ViewStub f190767u;

    /* renamed from: v */
    public LinearLayout f190768v;

    /* renamed from: w */
    public TextView f190769w;

    /* renamed from: l */
    public final ArrayList f190758l = new ArrayList();

    /* renamed from: o */
    public CharSequence f190761o = "";

    public static void b(com.tencent.mm.storage.i8 i8Var, cq cqVar, nx4.c cVar, Boolean bool) throws Resources.NotFoundException {
        if (cqVar == null) {
            return;
        }
        if (i8Var.getMsgId() == ((com.tencent.mm.ui.chatting.component.ji) ((hx4.w1) cVar.f315255c.a(hx4.w1.class))).f187616f) {
            cqVar.f190753g.setVisibility(0);
            if (bool.booleanValue()) {
                cqVar.f190748b.setBackgroundResource(R.drawable.bzq);
            } else {
                cqVar.f190748b.setBackgroundResource(R.drawable.bzw);
            }
        } else {
            cqVar.f190753g.setVisibility(8);
            if (bool.booleanValue()) {
                cqVar.f190748b.setBackgroundResource(R.drawable.mh);
            } else {
                cqVar.f190748b.setBackgroundResource(R.drawable.o_);
            }
        }
        if (i8Var.getMsgId() == ((com.tencent.mm.ui.chatting.component.ji) ((hx4.w1) cVar.f315255c.a(hx4.w1.class))).f187615e) {
            cqVar.f190752f.setVisibility(0);
            cqVar.f190752f.b();
        } else {
            cqVar.f190752f.setVisibility(8);
            cqVar.f190752f.c();
        }
    }

    public g0 a(View view, boolean z16) {
        int iO;
        boolean zO;
        super.create(view);
        this.timeTV = (TextView) view.findViewById(R.id.br1);
        this.userTV = (TextView) view.findViewById(R.id.brc);
        MMNeat7extView mMNeat7extView = (MMNeat7extView) view.findViewById(R.id.bkl);
        this.f190748b = mMNeat7extView;
        mMNeat7extView.setMaxWidth((int) (mMNeat7extView.getContext().getResources().getDimensionPixelSize(R.dimen.sa) / js4.e.f284028g));
        this.checkBox = (CheckBox) view.findViewById(R.id.bkf);
        this.maskView = view.findViewById(R.id.bpa);
        this.f190749c = view.findViewById(R.id.bkj);
        this.f190750d = (ViewStub) view.findViewById(R.id.ojd);
        this.f190763q = (LinearLayout) view.findViewById(R.id.sjb);
        this.f190764r = (TextView) view.findViewById(R.id.sjc);
        if (!z16) {
            this.stateIV = (ImageView) view.findViewById(R.id.bqx);
            ProgressBar progressBar = (ProgressBar) view.findViewById(R.id.ott);
            this.uploadingPB = progressBar;
            if (progressBar != null) {
                progressBar.setIndeterminateDrawable(is4.a.i(progressBar.getContext(), R.drawable.avm));
            }
        }
        this.f190756j = new com.tencent.mm.pluginsdk.ui.span.w(this.f190748b, new com.tencent.mm.pluginsdk.ui.span.w0(this.f190748b.getContext()));
        MMNeat7extView mMNeat7extView2 = this.f190748b;
        try {
            String strD = ((com.tencent.mm.plugin.zero.a) ((eo4.e) rg0.j1.s(eo4.e.class))).b().d("CellTextViewEnable");
            iO = com.tencent.mm.sdk.platformtools.x8.O(strD, 1);
            zO = rg0.j1.u().d().o(com.tencent.mm.storage.y2.USERINFO_CELLTEXTVIEW_CONFIG_BOOLEAN_SYNC, true);
            com.tencent.mm.sdk.platformtools.m2.j("NeatTextView", "[isOpenNeatTextView] value:%s isNeatTextViewOpen:%s local:%s", strD, Integer.valueOf(iO), Boolean.valueOf(zO));
        } catch (Exception unused) {
        }
        boolean z17 = 1 == iO && zO;
        mMNeat7extView2.setIsOpen(z17);
        this.f190748b.setTextCrashListener(new xp(null));
        this.f190762p = (TextView) view.findViewById(R.id.bjp);
        this.f190765s = (LinearLayout) view.findViewById(R.id.bjv);
        this.f190766t = (TextView) view.findViewById(R.id.bjw);
        AnimImageView animImageView = (AnimImageView) view.findViewById(R.id.bqu);
        this.f190752f = animImageView;
        if (animImageView != null) {
            animImageView.setType(3);
            if (z16) {
                this.f190752f.setFromVoice(true);
            } else {
                this.f190752f.setFromVoice(false);
            }
        }
        this.f190753g = (ProgressBar) view.findViewById(R.id.neo);
        if (((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).sa(iw1.d0.clicfg_group_todo_disable, 0) == 1) {
            this.f190765s.setVisibility(8);
        }
        if (z16) {
            this.f190767u = (ViewStub) view.findViewById(R.id.sjh);
        }
        return this;
    }

    @Override // com.tencent.mm.ui.chatting.viewitems.g0
    public View getMainContainerView() {
        return this.f190748b;
    }
}
