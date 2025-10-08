package com.tencent.mm.plugin.wallet_core.ui.view;

import android.content.Context;
import android.text.TextUtils;
import android.text.method.LinkMovementMethod;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes6.dex */
public class SwitchPhoneItemView extends RelativeLayout {

    /* renamed from: d, reason: collision with root package name */
    public TextView f170664d;

    /* renamed from: e, reason: collision with root package name */
    public TextView f170665e;

    /* renamed from: f, reason: collision with root package name */
    public ImageView f170666f;

    /* renamed from: g, reason: collision with root package name */
    public final int f170667g;

    public SwitchPhoneItemView(Context context, int i16) {
        super(context);
        this.f170667g = 0;
        this.f170667g = i16;
        b(context);
    }

    public void a(CharSequence charSequence, CharSequence charSequence2) {
        if (x8.J0(charSequence)) {
            this.f170664d.setVisibility(8);
        } else {
            this.f170664d.setText(charSequence);
        }
        if (x8.J0(charSequence2)) {
            this.f170665e.setVisibility(8);
            return;
        }
        this.f170665e.setMaxLines(2);
        this.f170665e.setSelected(true);
        this.f170665e.setEllipsize(TextUtils.TruncateAt.MIDDLE);
        this.f170665e.setText(charSequence2);
        this.f170665e.setMovementMethod(LinkMovementMethod.getInstance());
    }

    public final void b(Context context) {
        int i16 = this.f170667g;
        View viewInflate = i16 > 0 ? View.inflate(context, i16, this) : View.inflate(context, R.layout.d8g, this);
        this.f170664d = (TextView) viewInflate.findViewById(R.id.kuu);
        this.f170665e = (TextView) viewInflate.findViewById(R.id.f42629ku2);
        this.f170666f = (ImageView) viewInflate.findViewById(R.id.f42628ku1);
    }

    public SwitchPhoneItemView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f170667g = 0;
        b(context);
    }

    public SwitchPhoneItemView(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        this.f170667g = 0;
        b(context);
    }
}
