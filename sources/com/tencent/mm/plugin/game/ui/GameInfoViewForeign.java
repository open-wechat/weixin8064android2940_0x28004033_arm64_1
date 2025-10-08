package com.tencent.mm.plugin.game.ui;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.tencent.mm.R;

/* loaded from: classes6.dex */
public class GameInfoViewForeign extends RelativeLayout implements r75.a0 {

    /* renamed from: d */
    public final Context f132441d;

    /* renamed from: e */
    public TextView f132442e;

    /* renamed from: f */
    public int f132443f;

    /* renamed from: g */
    public int f132444g;

    /* renamed from: h */
    public final int f132445h;

    /* renamed from: i */
    public final View.OnClickListener f132446i;

    public GameInfoViewForeign(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f132443f = 0;
        this.f132444g = 0;
        this.f132445h = 2;
        this.f132446i = new y3(this);
        this.f132441d = context;
    }

    @Override // android.view.View, r75.a0
    public void onFinishInflate() {
        super.onFinishInflate();
        setOnClickListener(this.f132446i);
        this.f132442e = (TextView) findViewById(R.id.gnp);
        int iM1 = ((com.tencent.mm.plugin.game.p1) ((vt2.s1) bv4.n0.c(vt2.s1.class))).ga().m1();
        this.f132444g = iM1;
        if (iM1 > 0 && iM1 <= 99) {
            this.f132442e.setVisibility(0);
            this.f132442e.setText("" + this.f132444g);
        } else if (iM1 > 99) {
            this.f132442e.setVisibility(0);
            this.f132442e.setText("99+");
            this.f132442e.setTextSize(1, 9.0f);
        } else {
            this.f132442e.setVisibility(4);
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.GameInfoViewForeign", "initView finished", null);
    }

    public void setSourceScene(int i16) {
        this.f132443f = i16;
    }
}
