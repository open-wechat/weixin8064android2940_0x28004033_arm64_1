package com.tencent.mm.plugin.finder.feed.ui;

import androidx.appcompat.app.AppCompatActivity;

/* loaded from: classes2.dex */
public final class ql extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderTopicTimelineUI f104668d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ql(FinderTopicTimelineUI finderTopicTimelineUI) {
        super(0);
        this.f104668d = finderTopicTimelineUI;
    }

    @Override // di5.a
    public Object invoke() {
        FinderTopicTimelineUI finderTopicTimelineUI = this.f104668d;
        String stringExtra = finderTopicTimelineUI.getIntent().getStringExtra("KEY_COLLECTION_PREVIEW_WORDING");
        if (stringExtra != null) {
            AppCompatActivity context = finderTopicTimelineUI.getContext();
            int i16 = com.tencent.mm.ui.widget.dialog.c4.f198366n;
            com.tencent.mm.ui.widget.dialog.b4 b4Var = new com.tencent.mm.ui.widget.dialog.b4(context);
            b4Var.f198353c = stringExtra;
            b4Var.c();
        }
        return oh5.f0.f319900a;
    }
}
