package fr3;

import bv4.n0;
import com.tencent.mm.app.b0;
import com.tencent.mm.autogen.events.FollowUserEvent;
import com.tencent.mm.plugin.finder.service.t1;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.sdk.platformtools.m2;
import di5.l;
import dl.yd;
import kotlin.jvm.internal.o;
import pp2.i5;

/* loaded from: classes2.dex */
public abstract class j {
    public static final void a(final String username, int i16, final l callback) {
        SnsMethodCalculate.markStartTimeMs("follow", "com.tencent.mm.plugin.sns.ad.finder.FinderUserFollowHelper");
        o.g(username, "username");
        o.g(callback, "callback");
        try {
            m2.j("FinderFollow", "it is begin to follow finder", null);
            new IListener<FollowUserEvent>(username, callback) { // from class: com.tencent.mm.plugin.sns.ad.finder.FinderUserFollowHelper$FollowUserEventListener

                /* renamed from: d, reason: collision with root package name */
                public final String f152905d;

                /* renamed from: e, reason: collision with root package name */
                public final l f152906e;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(b0.f50648d);
                    o.g(username, "username");
                    o.g(callback, "callback");
                    this.f152905d = username;
                    this.f152906e = callback;
                    this.__eventId = 398763182;
                }

                @Override // com.tencent.mm.sdk.event.IListener
                public boolean callback(IEvent iEvent) {
                    SnsMethodCalculate.markStartTimeMs("callback", "com.tencent.mm.plugin.sns.ad.finder.FinderUserFollowHelper$FollowUserEventListener");
                    FollowUserEvent event = (FollowUserEvent) iEvent;
                    SnsMethodCalculate.markStartTimeMs("callback", "com.tencent.mm.plugin.sns.ad.finder.FinderUserFollowHelper$FollowUserEventListener");
                    o.g(event, "event");
                    boolean z16 = true;
                    try {
                        dead();
                        boolean z17 = false;
                        yd ydVar = event.f51691g;
                        if (ydVar == null) {
                            SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.ad.finder.FinderUserFollowHelper$FollowUserEventListener");
                            z16 = false;
                        } else {
                            m2.j("FinderFollow", "the follow user name is " + ydVar.f214635a, null);
                            String str = ydVar.f214635a;
                            if (str != null && str.equals(this.f152905d)) {
                                z17 = true;
                            }
                            if (z17 && ydVar.f214636b == 1) {
                                this.f152906e.invoke(Boolean.valueOf(ydVar.f214637c));
                            }
                            SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.ad.finder.FinderUserFollowHelper$FollowUserEventListener");
                        }
                    } catch (Throwable unused) {
                        SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.ad.finder.FinderUserFollowHelper$FollowUserEventListener");
                    }
                    SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.ad.finder.FinderUserFollowHelper$FollowUserEventListener");
                    return z16;
                }
            }.alive();
            ((t1) ((i5) n0.c(i5.class))).ma(username, 1, 0L, false, i16, 0);
        } catch (Throwable th6) {
            m2.e("FinderFollow", "the finder follow exception: " + th6.getMessage(), null);
        }
        SnsMethodCalculate.markEndTimeMs("follow", "com.tencent.mm.plugin.sns.ad.finder.FinderUserFollowHelper");
    }
}
