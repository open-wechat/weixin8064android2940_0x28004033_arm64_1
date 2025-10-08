package com.tencent.mm.ui.chatting.component;

import android.app.Activity;
import android.widget.TextView;

/* loaded from: classes.dex */
public final class q5 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Activity f187987d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f187988e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q5(Activity activity, String str) {
        super(0);
        this.f187987d = activity;
        this.f187988e = str;
    }

    @Override // di5.a
    public Object invoke() {
        Activity activity = this.f187987d;
        com.tencent.mm.ui.widget.dialog.r1 r1Var = new com.tencent.mm.ui.widget.dialog.r1(activity);
        r1Var.n("\u4e0d\u518d\u663e\u793a");
        TextView textView = new TextView(activity);
        textView.setText(this.f187988e);
        textView.setTextIsSelectable(true);
        textView.setGravity(8388611);
        r1Var.d(textView);
        r1Var.a(true);
        r1Var.b(p5.f187918a);
        r1Var.o();
        return oh5.f0.f319900a;
    }
}
