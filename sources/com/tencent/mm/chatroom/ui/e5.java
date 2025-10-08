package com.tencent.mm.chatroom.ui;

import android.view.View;
import android.widget.Button;
import com.tencent.mm.R;
import com.tencent.mm.ui.oj;

/* loaded from: classes.dex */
public final class e5 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ View f61215d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e5(View view) {
        super(0);
        this.f61215d = view;
    }

    @Override // di5.a
    public Object invoke() {
        Button button = (Button) this.f61215d.findViewById(R.id.f39515nn);
        oj.p0(button.getPaint());
        return button;
    }
}
