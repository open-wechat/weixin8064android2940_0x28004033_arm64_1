package com.tencent.mm.ui.tools;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.util.AttributeSet;
import com.tencent.mm.ui.widget.DrawnCallBackLinearLayout;

/* loaded from: classes9.dex */
public class TestTimeForChatting extends DrawnCallBackLinearLayout {

    /* renamed from: d, reason: collision with root package name */
    public int f197012d;

    /* renamed from: e, reason: collision with root package name */
    public sb f197013e;

    /* renamed from: f, reason: collision with root package name */
    public int f197014f;

    /* renamed from: g, reason: collision with root package name */
    public int f197015g;

    public TestTimeForChatting(Context context) {
        super(context);
        this.f197012d = 0;
        this.f197014f = 0;
        this.f197015g = 0;
    }

    public void d() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TestTimeForChatting", "klem frameCount:%d", Integer.valueOf(this.f197012d));
        com.tencent.mm.plugin.report.service.g0.INSTANCE.c(11198, Integer.valueOf(this.f197012d));
    }

    @Override // com.tencent.mm.ui.widget.DrawnCallBackLinearLayout, android.view.ViewGroup, android.view.View
    public void dispatchDraw(Canvas canvas) {
        this.f197012d++;
        try {
            super.dispatchDraw(canvas);
        } catch (Throwable th6) {
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.TestTimeForChatting", th6, "dispatchDraw", new Object[0]);
        }
        com.tencent.mm.plugin.report.service.f0.b(9);
        com.tencent.mm.plugin.report.service.f0.b(18);
        com.tencent.mm.plugin.report.service.f0.b(25);
        com.tencent.mm.plugin.report.service.f0.b(24);
        com.tencent.mm.plugin.report.service.f0.b(20);
        com.tencent.mm.plugin.report.service.f0.b(18);
        if (this.f197013e != null) {
            post(new qb(this));
        }
    }

    public void e() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TestTimeForChatting", "start chatting response time: %dms", Long.valueOf(System.currentTimeMillis() - 0));
        this.f197012d = 0;
    }

    @Override // android.view.View
    public boolean fitSystemWindows(Rect rect) {
        rect.toString();
        rect.bottom += this.f197014f;
        rect.right += this.f197015g;
        return super.fitSystemWindows(rect);
    }

    public void setOndispatchDraw(sb sbVar) {
        this.f197013e = sbVar;
    }

    public TestTimeForChatting(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f197012d = 0;
        this.f197014f = 0;
        this.f197015g = 0;
    }
}
