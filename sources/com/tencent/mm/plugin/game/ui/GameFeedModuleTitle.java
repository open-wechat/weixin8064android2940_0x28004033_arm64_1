package com.tencent.mm.plugin.game.ui;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes9.dex */
public class GameFeedModuleTitle extends LinearLayout implements r75.a0 {

    /* renamed from: d, reason: collision with root package name */
    public TextView f132374d;

    public GameFeedModuleTitle(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    @Override // android.view.View, r75.a0
    public void onFinishInflate() {
        super.onFinishInflate();
        this.f132374d = (TextView) findViewById(R.id.gl6);
    }

    public void setData(com.tencent.mm.plugin.game.model.c cVar) {
        if (cVar == null || x8.K0(cVar.f131808c)) {
            setVisibility(8);
        } else {
            setVisibility(0);
            this.f132374d.setText(cVar.f131808c);
        }
    }
}
