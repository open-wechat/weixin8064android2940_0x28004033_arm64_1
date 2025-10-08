package com.tencent.mm.plugin.nearby.ui;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.LinearLayout;
import com.tencent.mm.R;
import com.tencent.mm.ui.widget.imageview.WeImageView;

/* loaded from: classes.dex */
public class BindMobileOrQQHeaderView extends LinearLayout {

    /* renamed from: d */
    public WeImageView f143251d;

    /* renamed from: e */
    public final b f143252e;

    /* renamed from: f */
    public final View.OnClickListener f143253f;

    public BindMobileOrQQHeaderView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f143253f = new a(this);
        a(context);
    }

    public final void a(Context context) {
        View viewInflate = View.inflate(context, R.layout.c5z, this);
        this.f143251d = (WeImageView) viewInflate.findViewById(R.id.k5f);
        int iOrdinal = this.f143252e.ordinal();
        View.OnClickListener onClickListener = this.f143253f;
        if (iOrdinal == 0) {
            setOnClickListener(onClickListener);
            this.f143251d.setImageResource(R.raw.icons_outlined_cellphone);
        } else {
            if (iOrdinal != 1) {
                return;
            }
            setOnClickListener(onClickListener);
            this.f143251d.setImageResource(R.raw.icons_outlined_contacts);
        }
    }

    public BindMobileOrQQHeaderView(Context context) {
        super(context);
        this.f143253f = new a(this);
        this.f143252e = b.Mobile;
        a(context);
    }
}
