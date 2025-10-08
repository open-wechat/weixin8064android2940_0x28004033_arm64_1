package com.tencent.mm.plugin.location.ui;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.ui.base.MMImageButton;

/* loaded from: classes7.dex */
public class ShareHeader extends LinearLayout {

    /* renamed from: d, reason: collision with root package name */
    public final Context f135988d;

    /* renamed from: e, reason: collision with root package name */
    public ViewGroup f135989e;

    /* renamed from: f, reason: collision with root package name */
    public MMImageButton f135990f;

    /* renamed from: g, reason: collision with root package name */
    public MMImageButton f135991g;

    /* renamed from: h, reason: collision with root package name */
    public TextView f135992h;

    public ShareHeader(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        this.f135988d = context;
        a();
    }

    public final void a() {
        View viewInflate = View.inflate(this.f135988d, R.layout.f45467cn2, this);
        this.f135989e = (ViewGroup) viewInflate.findViewById(R.id.gy8);
        this.f135990f = (MMImageButton) viewInflate.findViewById(R.id.ocq);
        this.f135991g = (MMImageButton) viewInflate.findViewById(R.id.f43522od2);
        this.f135992h = (TextView) viewInflate.findViewById(R.id.obc);
    }

    public ViewGroup getHeaderBar() {
        return this.f135989e;
    }

    public void setOnLeftClickListener(View.OnClickListener onClickListener) {
        this.f135990f.setOnClickListener(onClickListener);
    }

    public void setOnRightClickListener(View.OnClickListener onClickListener) {
        this.f135991g.setOnClickListener(onClickListener);
    }

    public void setTitle(String str) {
        this.f135992h.setText(str);
    }

    public void setTitleColor(int i16) {
        this.f135992h.setTextColor(i16);
    }

    public ShareHeader(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f135988d = context;
        a();
    }
}
