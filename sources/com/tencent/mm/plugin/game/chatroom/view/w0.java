package com.tencent.mm.plugin.game.chatroom.view;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.game.autogen.chatroom.Lbs;
import com.tencent.mm.ui.oj;
import java.util.List;

/* loaded from: classes9.dex */
public class w0 extends t0 {

    /* renamed from: e, reason: collision with root package name */
    public final TextView f130923e;

    /* renamed from: f, reason: collision with root package name */
    public final ImageView f130924f;

    /* renamed from: g, reason: collision with root package name */
    public final ImageView f130925g;

    public w0(View view) {
        super(view);
        this.f130923e = (TextView) view.findViewById(R.id.oml);
        this.f130924f = (ImageView) view.findViewById(R.id.hnd);
        this.f130925g = (ImageView) view.findViewById(R.id.hk9);
    }

    @Override // com.tencent.mm.plugin.game.chatroom.view.t0
    public void h(fu2.a aVar, Lbs lbs, int i16, long j16, long j17, List list) {
    }

    public void i(boolean z16, boolean z17) {
        TextView textView = this.f130923e;
        ImageView imageView = this.f130924f;
        ImageView imageView2 = this.f130925g;
        if (z16) {
            textView.setText("\u6536\u8d77\u5c0f\u7ec4");
            imageView.setVisibility(8);
            if (oj.C()) {
                imageView2.setImageResource(R.raw.icons_arrow_up_dark);
                return;
            } else {
                imageView2.setImageResource(R.raw.icons_arrow_up_grey);
                return;
            }
        }
        textView.setText("\u5c55\u5f00\u5c0f\u7ec4");
        if (oj.C()) {
            imageView2.setImageResource(R.raw.icons_arrow_down_dark);
        } else {
            imageView2.setImageResource(R.raw.icons_arrow_down_grey);
        }
        if (z17) {
            imageView.setVisibility(0);
        } else {
            imageView.setVisibility(8);
        }
    }
}
