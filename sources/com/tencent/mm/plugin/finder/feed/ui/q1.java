package com.tencent.mm.plugin.finder.feed.ui;

import androidx.appcompat.app.AppCompatActivity;

/* loaded from: classes2.dex */
public final class q1 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ FinderAtTimelineUI f104644d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q1(FinderAtTimelineUI finderAtTimelineUI) {
        super(0);
        this.f104644d = finderAtTimelineUI;
    }

    @Override // di5.a
    public Object invoke() {
        FinderAtTimelineUI finderAtTimelineUI = this.f104644d;
        String stringExtra = finderAtTimelineUI.getIntent().getStringExtra("KEY_USERNAME");
        if (stringExtra != null) {
            return stringExtra;
        }
        AppCompatActivity context = finderAtTimelineUI.getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        return np2.c.e(context);
    }
}
