package com.tencent.mm.plugin.game.ui.chat_tab;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.widget.LinearLayout;
import com.tencent.mm.R;

/* loaded from: classes.dex */
public class ChatTabTopArea extends LinearLayout {

    /* renamed from: d */
    public GameHotMsgView f132674d;

    public ChatTabTopArea(Context context) {
        super(context);
        a();
    }

    public final void a() {
        LayoutInflater.from(getContext()).inflate(R.layout.bf8, this);
        findViewById(R.id.jsv).setOnClickListener(new p(this));
        this.f132674d = (GameHotMsgView) findViewById(R.id.glk);
    }

    public ChatTabTopArea(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        a();
    }

    public ChatTabTopArea(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        a();
    }
}
