package com.tencent.mm.ui.chatting.viewitems;

import android.view.View;
import android.view.ViewStub;
import android.widget.CheckBox;
import android.widget.ProgressBar;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.ui.widget.MMNeat7extView;
import java.util.ArrayList;

/* loaded from: classes7.dex */
public final class db extends g0 {

    /* renamed from: b */
    public MMNeat7extView f190794b;

    /* renamed from: c */
    public TextView f190795c;

    /* renamed from: d */
    public TextView f190796d;

    /* renamed from: e */
    public o55.r f190797e;

    /* renamed from: f */
    public r55.t f190798f;

    /* renamed from: g */
    public com.tencent.mm.pluginsdk.ui.span.w f190799g;

    /* renamed from: h */
    public r55.q f190800h;

    /* renamed from: i */
    public final ArrayList f190801i = new ArrayList();

    /* renamed from: j */
    public View f190802j;

    /* renamed from: k */
    public ViewStub f190803k;

    /* renamed from: l */
    public ChattingItemTranslate f190804l;

    public db a(View view, boolean z16) {
        super.create(view);
        this.f190794b = (MMNeat7extView) view.findViewById(R.id.bkl);
        this.uploadingPB = (ProgressBar) view.findViewById(R.id.ott);
        this.f190795c = (TextView) view.findViewById(R.id.bjp);
        this.f190796d = (TextView) view.findViewById(R.id.bix);
        this.userTV = (TextView) view.findViewById(R.id.brc);
        this.checkBox = (CheckBox) view.findViewById(R.id.bkf);
        this.maskView = view.findViewById(R.id.bpa);
        this.f190802j = view.findViewById(R.id.bkj);
        this.f190803k = (ViewStub) view.findViewById(R.id.ojd);
        this.f190799g = new com.tencent.mm.pluginsdk.ui.span.w(this.f190794b, new com.tencent.mm.pluginsdk.ui.span.w0(this.f190794b.getContext()));
        return this;
    }

    @Override // com.tencent.mm.ui.chatting.viewitems.g0
    public View getMainContainerView() {
        return this.f190794b;
    }
}
