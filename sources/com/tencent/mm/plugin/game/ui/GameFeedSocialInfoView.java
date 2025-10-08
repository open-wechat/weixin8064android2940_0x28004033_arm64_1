package com.tencent.mm.plugin.game.ui;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.game.widget.GameSmallAvatarList;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes4.dex */
public class GameFeedSocialInfoView extends LinearLayout implements r75.a0 {

    /* renamed from: d, reason: collision with root package name */
    public LinearLayout f132391d;

    /* renamed from: e, reason: collision with root package name */
    public GameSmallAvatarList f132392e;

    /* renamed from: f, reason: collision with root package name */
    public TextView f132393f;

    /* renamed from: g, reason: collision with root package name */
    public LinearLayout f132394g;

    /* renamed from: h, reason: collision with root package name */
    public TextView f132395h;

    public GameFeedSocialInfoView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    @Override // android.view.View, r75.a0
    public void onFinishInflate() {
        super.onFinishInflate();
        this.f132391d = (LinearLayout) findViewById(R.id.a_7);
        this.f132392e = (GameSmallAvatarList) findViewById(R.id.a_d);
        this.f132393f = (TextView) findViewById(R.id.a9y);
        this.f132394g = (LinearLayout) findViewById(R.id.f40666cu2);
        this.f132395h = (TextView) findViewById(R.id.cus);
    }

    public void setData(vv2.o0 o0Var) {
        if (x8.L0(o0Var.f386646e) && o0Var.f386647f == null) {
            this.f132391d.setVisibility(8);
        } else {
            this.f132391d.setVisibility(0);
            this.f132392e.setData(o0Var.f386646e);
            String str = o0Var.f386647f;
            if (str != null) {
                this.f132393f.setText(str);
                this.f132393f.setVisibility(0);
            } else {
                this.f132393f.setVisibility(8);
            }
        }
        if (o0Var.f386648g == null) {
            this.f132394g.setVisibility(8);
        } else {
            this.f132394g.setVisibility(0);
            this.f132395h.setText(o0Var.f386648g);
        }
    }
}
