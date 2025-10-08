package com.tencent.mm.ui.contact;

import android.content.Context;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.ui.base.MaskLayout;

/* loaded from: classes.dex */
public class i8 extends LinearLayout {

    /* renamed from: d, reason: collision with root package name */
    public final Context f193888d;

    /* renamed from: e, reason: collision with root package name */
    public final String f193889e;

    public i8(Context context, String str) {
        super(context);
        this.f193888d = context;
        this.f193889e = str;
        View viewInflate = View.inflate(getContext(), R.layout.c8s, this);
        View viewFindViewById = findViewById(R.id.dgy);
        viewInflate.setOnClickListener(new g8(this));
        viewFindViewById.setOnTouchListener(new h8(this));
        MaskLayout maskLayout = (MaskLayout) viewFindViewById.findViewById(R.id.ajy);
        ((ox0.i2) ((mx0.b0) bv4.n0.c(mx0.b0.class))).sa(str, "openim_acct_type_icon", mx0.a0.TYPE_URL);
        if (str.equals("cloudim")) {
            ((ImageView) maskLayout.getContentView()).setImageResource(R.raw.avatar_wechat_frame);
        }
        ((TextView) findViewById(R.id.dgz)).setText(((ox0.i2) ((mx0.b0) bv4.n0.c(mx0.b0.class))).sa(str, "openim_acct_type_title", mx0.a0.TYPE_WORDING));
    }
}
