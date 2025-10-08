package com.tencent.mm.ui.chatting.viewitems;

import android.content.res.Resources;
import android.view.View;
import android.view.ViewStub;
import android.widget.CheckBox;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.ui.base.AnimImageView;
import com.tencent.mm.ui.widget.MMNeat7extView;

/* loaded from: classes7.dex */
public final class rc extends g0 {

    /* renamed from: b, reason: collision with root package name */
    public MMNeat7extView f192268b;

    /* renamed from: c, reason: collision with root package name */
    public TextView f192269c;

    /* renamed from: d, reason: collision with root package name */
    public ImageView f192270d;

    /* renamed from: e, reason: collision with root package name */
    public ImageView f192271e;

    /* renamed from: f, reason: collision with root package name */
    public FrameLayout f192272f;

    /* renamed from: g, reason: collision with root package name */
    public AnimImageView f192273g;

    /* renamed from: h, reason: collision with root package name */
    public ProgressBar f192274h;

    /* renamed from: i, reason: collision with root package name */
    public o55.r f192275i;

    /* renamed from: j, reason: collision with root package name */
    public r55.t f192276j;

    /* renamed from: k, reason: collision with root package name */
    public com.tencent.mm.pluginsdk.ui.span.w f192277k;

    /* renamed from: l, reason: collision with root package name */
    public LinearLayout f192278l;

    /* renamed from: m, reason: collision with root package name */
    public TextView f192279m;

    /* renamed from: n, reason: collision with root package name */
    public View f192280n;

    /* renamed from: o, reason: collision with root package name */
    public ViewStub f192281o;

    /* renamed from: p, reason: collision with root package name */
    public ChattingItemTranslate f192282p;

    /* renamed from: q, reason: collision with root package name */
    public View f192283q;

    public static void b(com.tencent.mm.storage.i8 i8Var, rc rcVar, nx4.c cVar, Boolean bool) throws Resources.NotFoundException {
        if (rcVar == null) {
            return;
        }
        if (i8Var.getMsgId() == ((com.tencent.mm.ui.chatting.component.ji) ((hx4.w1) cVar.f315255c.a(hx4.w1.class))).f187616f) {
            rcVar.f192274h.setVisibility(0);
            if (bool.booleanValue()) {
                rcVar.f192268b.setBackgroundResource(R.drawable.bzq);
            } else {
                rcVar.f192268b.setBackgroundResource(R.drawable.bzw);
            }
        } else {
            rcVar.f192274h.setVisibility(8);
            if (bool.booleanValue()) {
                rcVar.f192268b.setBackgroundResource(R.drawable.f37983mh);
            } else {
                rcVar.f192268b.setBackgroundResource(R.drawable.o_);
            }
        }
        if (i8Var.getMsgId() == ((com.tencent.mm.ui.chatting.component.ji) ((hx4.w1) cVar.f315255c.a(hx4.w1.class))).f187615e) {
            rcVar.f192273g.setVisibility(0);
            rcVar.f192273g.b();
        } else {
            rcVar.f192273g.setVisibility(8);
            rcVar.f192273g.c();
        }
    }

    public rc a(View view, boolean z16) {
        super.create(view);
        MMNeat7extView mMNeat7extView = (MMNeat7extView) view.findViewById(R.id.bkl);
        this.f192268b = mMNeat7extView;
        mMNeat7extView.setMaxWidth((int) (is4.a.f(mMNeat7extView.getContext(), R.dimen.f37058sa) / js4.e.f284028g));
        this.uploadingPB = (ProgressBar) view.findViewById(R.id.ott);
        this.f192269c = (TextView) view.findViewById(R.id.bjp);
        this.f192272f = (FrameLayout) view.findViewById(R.id.jts);
        this.f192270d = (ImageView) view.findViewById(R.id.jtt);
        this.f192271e = (ImageView) view.findViewById(R.id.jtx);
        this.userTV = (TextView) view.findViewById(R.id.brc);
        this.checkBox = (CheckBox) view.findViewById(R.id.bkf);
        this.maskView = view.findViewById(R.id.bpa);
        this.clickArea = view.findViewById(R.id.lgx);
        this.f192283q = view.findViewById(R.id.lgy);
        this.f192280n = view.findViewById(R.id.bkj);
        this.f192281o = (ViewStub) view.findViewById(R.id.ojd);
        this.f192277k = new com.tencent.mm.pluginsdk.ui.span.w(this.f192268b, new com.tencent.mm.pluginsdk.ui.span.w0(this.f192268b.getContext()));
        AnimImageView animImageView = (AnimImageView) view.findViewById(R.id.bqu);
        this.f192273g = animImageView;
        animImageView.setType(3);
        this.f192278l = (LinearLayout) this.convertView.findViewById(R.id.sjb);
        this.f192279m = (TextView) this.convertView.findViewById(R.id.sjc);
        if (z16) {
            this.f192273g.setFromVoice(true);
        } else {
            this.f192273g.setFromVoice(false);
        }
        this.f192274h = (ProgressBar) view.findViewById(R.id.neo);
        return this;
    }

    @Override // com.tencent.mm.ui.chatting.viewitems.g0
    public View getMainContainerView() {
        return this.f192268b;
    }
}
