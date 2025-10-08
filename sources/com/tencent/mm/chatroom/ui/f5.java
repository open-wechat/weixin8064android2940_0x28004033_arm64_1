package com.tencent.mm.chatroom.ui;

import android.view.View;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.ui.oj;

/* loaded from: classes.dex */
public final class f5 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ View f61237d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f5(View view) {
        super(0);
        this.f61237d = view;
    }

    @Override // di5.a
    public Object invoke() {
        TextView textView = (TextView) this.f61237d.findViewById(R.id.f39523nv);
        oj.p0(textView.getPaint());
        return textView;
    }
}
