package com.tencent.mm.plugin.game.chatroom.view;

import android.graphics.Color;
import com.tencent.mm.R;

/* loaded from: classes4.dex */
public abstract class n1 extends p53.a {

    /* renamed from: e, reason: collision with root package name */
    public final Object f130834e;

    public n1(int i16, Object obj) {
        super(i16, null);
        this.f130834e = obj;
    }

    @Override // com.tencent.mm.pluginsdk.ui.span.x0
    public void setColorConfig(int i16) {
        setColor(Color.parseColor("#7D90A9"), com.tencent.mm.sdk.platformtools.a3.f181960a.getResources().getColor(R.color.BW_100_Alpha_0_0_5));
    }
}
