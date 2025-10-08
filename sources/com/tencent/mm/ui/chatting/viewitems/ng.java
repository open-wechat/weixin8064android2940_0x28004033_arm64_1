package com.tencent.mm.ui.chatting.viewitems;

import android.view.View;
import android.widget.CheckBox;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.ting.widget.MusicView;
import com.tencent.mm.ui.widget.MMRoundCornerImageView;

/* loaded from: classes7.dex */
public final class ng extends g0 {

    /* renamed from: h, reason: collision with root package name */
    public static final mg f191876h = new mg(null);

    /* renamed from: i, reason: collision with root package name */
    public static final oh5.g f191877i = oh5.h.a(jg.f191574d);

    /* renamed from: b, reason: collision with root package name */
    public MusicView f191878b;

    /* renamed from: c, reason: collision with root package name */
    public LinearLayout f191879c;

    /* renamed from: d, reason: collision with root package name */
    public MMRoundCornerImageView f191880d;

    /* renamed from: e, reason: collision with root package name */
    public TextView f191881e;

    /* renamed from: f, reason: collision with root package name */
    public int f191882f;

    /* renamed from: g, reason: collision with root package name */
    public int f191883g;

    public final g0 a(View convertView, boolean z16) {
        kotlin.jvm.internal.o.g(convertView, "convertView");
        super.create(convertView);
        this.clickArea = convertView.findViewById(R.id.bpl);
        View viewFindViewById = convertView.findViewById(R.id.bpm);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        View viewFindViewById2 = convertView.findViewById(R.id.brc);
        kotlin.jvm.internal.o.e(viewFindViewById2, "null cannot be cast to non-null type android.widget.TextView");
        this.userTV = (TextView) viewFindViewById2;
        View viewFindViewById3 = convertView.findViewById(R.id.q3t);
        kotlin.jvm.internal.o.f(viewFindViewById3, "findViewById(...)");
        this.f191878b = (MusicView) viewFindViewById3;
        View viewFindViewById4 = convertView.findViewById(R.id.bps);
        kotlin.jvm.internal.o.e(viewFindViewById4, "null cannot be cast to non-null type android.widget.LinearLayout");
        this.f191879c = (LinearLayout) viewFindViewById4;
        View viewFindViewById5 = convertView.findViewById(R.id.bpt);
        kotlin.jvm.internal.o.e(viewFindViewById5, "null cannot be cast to non-null type com.tencent.mm.ui.widget.MMRoundCornerImageView");
        this.f191880d = (MMRoundCornerImageView) viewFindViewById5;
        View viewFindViewById6 = convertView.findViewById(R.id.bpu);
        kotlin.jvm.internal.o.e(viewFindViewById6, "null cannot be cast to non-null type android.widget.TextView");
        this.f191881e = (TextView) viewFindViewById6;
        View viewFindViewById7 = convertView.findViewById(R.id.bkf);
        kotlin.jvm.internal.o.e(viewFindViewById7, "null cannot be cast to non-null type android.widget.CheckBox");
        this.checkBox = (CheckBox) viewFindViewById7;
        this.maskView = convertView.findViewById(R.id.bpa);
        View viewFindViewById8 = convertView.findViewById(R.id.ott);
        this.uploadingPB = viewFindViewById8 instanceof ProgressBar ? (ProgressBar) viewFindViewById8 : null;
        if (!z16) {
            View viewFindViewById9 = convertView.findViewById(R.id.bqz);
            kotlin.jvm.internal.o.e(viewFindViewById9, "null cannot be cast to non-null type android.widget.ImageView");
        }
        this.f191882f = com.tencent.mm.ui.chatting.l5.e(convertView.getContext());
        this.f191883g = is4.a.b(convertView.getContext(), 28);
        return this;
    }
}
