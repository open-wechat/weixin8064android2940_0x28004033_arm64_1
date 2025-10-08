package com.tencent.mm.plugin.finder.live.plugin;

import android.content.res.Resources;
import android.widget.TextView;
import com.tencent.mm.autogen.events.FollowUserEvent;
import org.json.JSONException;

/* loaded from: classes3.dex */
public final class fa0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FollowUserEvent f106615d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ za0 f106616e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fa0(FollowUserEvent followUserEvent, za0 za0Var) {
        super(0);
        this.f106615d = followUserEvent;
        this.f106616e = za0Var;
    }

    @Override // di5.a
    public Object invoke() throws JSONException, Resources.NotFoundException {
        FollowUserEvent followUserEvent = this.f106615d;
        String str = followUserEvent.f51691g.f214635a;
        za0 za0Var = this.f106616e;
        boolean zB = kotlin.jvm.internal.o.b(str, ((zd2.v0) za0Var.P0(zd2.v0.class)).f444185n);
        dl.yd ydVar = followUserEvent.f51691g;
        if (zB || kotlin.jvm.internal.o.b(ydVar.f214635a, za0Var.w1())) {
            int i16 = ydVar.f214636b;
            boolean z16 = true;
            if (!(i16 == 4 || i16 == 1)) {
                if (i16 != 5 && i16 != 2) {
                    z16 = false;
                }
                if (z16 && za0Var.B.getVisibility() != 0) {
                    za0Var.y1().sendEmptyMessageDelayed(za0Var.f109244J, 0L);
                }
            } else if (i16 == 4) {
                md2.k4 k4Var = md2.k4.f304092a;
                TextView view = za0Var.f109255z;
                kotlin.jvm.internal.o.g(view, "view");
                view.performHapticFeedback(1, 3);
                za0Var.F1(true, "#4", Boolean.TRUE, Boolean.FALSE);
                aj0.c.e(za0Var.f109245p, aj0.b.Q, null, 2, null);
                za0Var.y1().sendEmptyMessageDelayed(za0Var.K, 5000L);
            }
        }
        return oh5.f0.f319900a;
    }
}
