package com.tencent.mm.plugin.game.chatroom.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.game.autogen.chatroom.RestrictRule;

/* loaded from: classes9.dex */
public class JoinChatRoomConfirmView extends LinearLayout {

    /* renamed from: d, reason: collision with root package name */
    public Context f130584d;

    /* renamed from: e, reason: collision with root package name */
    public long f130585e;

    /* renamed from: f, reason: collision with root package name */
    public long f130586f;

    /* renamed from: g, reason: collision with root package name */
    public TextView f130587g;

    /* renamed from: h, reason: collision with root package name */
    public LinearLayout f130588h;

    /* renamed from: i, reason: collision with root package name */
    public TextView f130589i;

    /* renamed from: m, reason: collision with root package name */
    public ImageView f130590m;

    /* renamed from: n, reason: collision with root package name */
    public TextView f130591n;

    public JoinChatRoomConfirmView(Context context) {
        super(context);
        a();
    }

    public final void a() {
        Context context = getContext();
        this.f130584d = context;
        LayoutInflater.from(context).inflate(R.layout.bmk, (ViewGroup) this, true);
        this.f130587g = (TextView) findViewById(R.id.f41875hp1);
        this.f130588h = (LinearLayout) findViewById(R.id.hoz);
        this.f130589i = (TextView) findViewById(R.id.hon);
        this.f130590m = (ImageView) findViewById(R.id.hp6);
        this.f130591n = (TextView) findViewById(R.id.hoq);
    }

    public final View b(RestrictRule restrictRule) {
        View viewInflate = LayoutInflater.from(this.f130584d).inflate(R.layout.f44516sn, (ViewGroup) this, false);
        TextView textView = (TextView) viewInflate.findViewById(R.id.f41876hp2);
        ImageView imageView = (ImageView) viewInflate.findViewById(R.id.f41874hp0);
        textView.setText(restrictRule.rule_desc);
        float fQ = is4.a.q(getContext());
        imageView.getLayoutParams().height = (int) (imageView.getLayoutParams().height * fQ);
        imageView.getLayoutParams().width = (int) (imageView.getLayoutParams().width * fQ);
        imageView.requestLayout();
        if (restrictRule.can_pass) {
            textView.setTextColor(this.f130584d.getResources().getColor(R.color.f35391al));
            imageView.setImageResource(R.raw.chat_room_rule_pass_dark);
        } else {
            textView.setTextColor(this.f130584d.getResources().getColor(R.color.BW_100_Alpha_0_5));
            imageView.setImageResource(R.raw.chat_room_rule_reject_dark);
        }
        viewInflate.measure(0, 0);
        return viewInflate;
    }

    public JoinChatRoomConfirmView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        a();
    }

    public JoinChatRoomConfirmView(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        a();
    }
}
