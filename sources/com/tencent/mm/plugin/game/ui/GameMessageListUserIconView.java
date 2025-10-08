package com.tencent.mm.plugin.game.ui;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.LinearLayout;

/* loaded from: classes9.dex */
public class GameMessageListUserIconView extends LinearLayout implements r75.a0 {

    /* renamed from: d, reason: collision with root package name */
    public final Context f132496d;

    /* renamed from: e, reason: collision with root package name */
    public com.tencent.mm.plugin.game.model.g1 f132497e;

    /* renamed from: f, reason: collision with root package name */
    public rj.j f132498f;

    public GameMessageListUserIconView(Context context) {
        super(context);
        this.f132496d = context;
        if (this.f132497e == null) {
            this.f132497e = new com.tencent.mm.plugin.game.model.g1(context);
        }
    }

    @Override // android.view.View, r75.a0
    public void onFinishInflate() {
        super.onFinishInflate();
        if (this.f132497e == null) {
            this.f132497e = new com.tencent.mm.plugin.game.model.g1(this.f132496d);
        }
    }

    public void setSourceScene(int i16) {
        com.tencent.mm.plugin.game.model.g1 g1Var = this.f132497e;
        if (g1Var != null) {
            g1Var.f131883d = i16;
        } else {
            this.f132497e = new com.tencent.mm.plugin.game.model.g1(this.f132496d, i16);
        }
    }

    public GameMessageListUserIconView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f132496d = context;
        if (this.f132497e == null) {
            this.f132497e = new com.tencent.mm.plugin.game.model.g1(context);
        }
    }
}
