package com.tencent.mm.ui.conversation;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.tencent.mm.R;

/* loaded from: classes2.dex */
public class ChatBotConversationTextLine extends LinearLayout {

    /* renamed from: d, reason: collision with root package name */
    public TextView f194347d;

    /* renamed from: e, reason: collision with root package name */
    public ImageView f194348e;

    /* renamed from: f, reason: collision with root package name */
    public TextView f194349f;

    /* renamed from: g, reason: collision with root package name */
    public String f194350g;

    /* renamed from: h, reason: collision with root package name */
    public boolean f194351h;

    public ChatBotConversationTextLine(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f194351h = false;
        a();
    }

    public final void a() {
        View.inflate(getContext(), R.layout.dyu, this);
        this.f194347d = (TextView) findViewById(R.id.f40305sj4);
        this.f194348e = (ImageView) findViewById(R.id.f40302sj1);
        this.f194349f = (TextView) findViewById(R.id.f40303sj2);
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z16, int i16, int i17, int i18, int i19) {
        super.onLayout(z16, i16, i17, i18, i19);
        if (this.f194351h) {
            this.f194351h = false;
            int width = (((i18 - i16) - this.f194348e.getWidth()) - this.f194349f.getWidth()) - is4.a.b(getContext(), 16);
            this.f194347d.setText(this.f194350g);
            if (width > 0) {
                this.f194347d.setMaxWidth(width);
            }
        }
    }

    public ChatBotConversationTextLine(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        this.f194351h = false;
        a();
    }
}
