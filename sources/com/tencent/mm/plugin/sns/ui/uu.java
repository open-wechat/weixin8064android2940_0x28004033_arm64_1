package com.tencent.mm.plugin.sns.ui;

import android.app.Activity;
import com.tencent.mm.autogen.events.SnsStarFeedOperateEvent;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import java.util.ArrayList;

/* loaded from: classes4.dex */
public final class uu {

    /* renamed from: a, reason: collision with root package name */
    public final Activity f160724a;

    /* renamed from: b, reason: collision with root package name */
    public final String f160725b;

    /* renamed from: c, reason: collision with root package name */
    public final boolean f160726c;

    /* renamed from: d, reason: collision with root package name */
    public final fy3.y f160727d;

    /* renamed from: e, reason: collision with root package name */
    public ArrayList f160728e;

    /* renamed from: f, reason: collision with root package name */
    public int f160729f;

    /* renamed from: g, reason: collision with root package name */
    public int f160730g;

    /* renamed from: h, reason: collision with root package name */
    public final kotlinx.coroutines.x0 f160731h;

    /* renamed from: i, reason: collision with root package name */
    public final IListener f160732i;

    public uu(Activity context, String userName, boolean z16) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(userName, "userName");
        this.f160724a = context;
        this.f160725b = userName;
        this.f160726c = z16;
        this.f160727d = new fy3.y(context, userName, z16);
        this.f160728e = new ArrayList();
        this.f160731h = kotlinx.coroutines.y0.a(kotlinx.coroutines.p1.f293216c.plus(kotlinx.coroutines.r3.a(null, 1, null)));
        final com.tencent.mm.app.b0 b0Var = com.tencent.mm.app.b0.f50648d;
        this.f160732i = new IListener<SnsStarFeedOperateEvent>(b0Var) { // from class: com.tencent.mm.plugin.sns.ui.SnsUserStarSlotHelper$operateListener$1
            {
                this.__eventId = 778735630;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                SnsMethodCalculate.markStartTimeMs("callback", "com.tencent.mm.plugin.sns.ui.SnsUserStarSlotHelper$operateListener$1");
                SnsStarFeedOperateEvent event = (SnsStarFeedOperateEvent) iEvent;
                SnsMethodCalculate.markStartTimeMs("callback", "com.tencent.mm.plugin.sns.ui.SnsUserStarSlotHelper$operateListener$1");
                kotlin.jvm.internal.o.g(event, "event");
                ((rd5.t0) rd5.t0.f344539d).B(new tu(event, this.f157868d));
                SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.ui.SnsUserStarSlotHelper$operateListener$1");
                SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.ui.SnsUserStarSlotHelper$operateListener$1");
                return false;
            }
        };
    }

    public final String a() {
        SnsMethodCalculate.markStartTimeMs("getUserName", "com.tencent.mm.plugin.sns.ui.SnsUserStarSlotHelper");
        SnsMethodCalculate.markEndTimeMs("getUserName", "com.tencent.mm.plugin.sns.ui.SnsUserStarSlotHelper");
        return this.f160725b;
    }

    public final void b() {
        SnsMethodCalculate.markStartTimeMs("loadSlotData", "com.tencent.mm.plugin.sns.ui.SnsUserStarSlotHelper");
        if (qy3.b.f340926a.a()) {
            kotlinx.coroutines.l.d(this.f160731h, null, null, new su(this, null), 3, null);
        }
        SnsMethodCalculate.markEndTimeMs("loadSlotData", "com.tencent.mm.plugin.sns.ui.SnsUserStarSlotHelper");
    }
}
