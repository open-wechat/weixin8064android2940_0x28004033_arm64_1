package com.tencent.mm.plugin.finder.feed.ui;

import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.storage.nd0;
import wq4.nu0;

/* loaded from: classes2.dex */
public final class ol extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ nd0 f104604d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ FinderTopicTimelineUI f104605e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Integer f104606f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ol(nd0 nd0Var, FinderTopicTimelineUI finderTopicTimelineUI, Integer num) {
        super(0);
        this.f104604d = nd0Var;
        this.f104605e = finderTopicTimelineUI;
        this.f104606f = num;
    }

    @Override // di5.a
    public Object invoke() {
        nu0 nu0Var = this.f104604d.field_courseInfo;
        long j16 = nu0Var != null ? nu0Var.getLong(0) : 0L;
        Integer num = this.f104606f;
        FinderTopicTimelineUI finderTopicTimelineUI = this.f104605e;
        if (j16 != 0) {
            AppCompatActivity context = finderTopicTimelineUI.getContext();
            int i16 = com.tencent.mm.ui.widget.dialog.c4.f198366n;
            com.tencent.mm.ui.widget.dialog.b4 b4Var = new com.tencent.mm.ui.widget.dialog.b4(context);
            b4Var.f198353c = finderTopicTimelineUI.getContext().getString(R.string.lqd, num.toString());
            b4Var.c();
        } else {
            AppCompatActivity context2 = finderTopicTimelineUI.getContext();
            int i17 = com.tencent.mm.ui.widget.dialog.c4.f198366n;
            com.tencent.mm.ui.widget.dialog.b4 b4Var2 = new com.tencent.mm.ui.widget.dialog.b4(context2);
            b4Var2.f198353c = finderTopicTimelineUI.getContext().getString(R.string.f47268mh2, num.toString());
            b4Var2.c();
        }
        return oh5.f0.f319900a;
    }
}
