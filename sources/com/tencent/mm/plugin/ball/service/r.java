package com.tencent.mm.plugin.ball.service;

import android.view.View;
import com.tencent.mm.sdk.platformtools.z9;
import java.util.Map;

/* loaded from: classes12.dex */
public final class r implements zh1.u {

    /* renamed from: a, reason: collision with root package name */
    public static final oh5.g f87799a = oh5.h.b(oh5.i.f319903d, n.f87787d);

    @Override // zh1.u
    public void a(long j16, int i16) {
        oh5.g gVar = m.f87773c;
        ((m) m.f87773c.getValue()).a(j16, i16);
    }

    @Override // zh1.u
    public void b(boolean z16) {
        oh5.g gVar = m.f87773c;
        ((m) m.f87773c.getValue()).b(z16);
    }

    @Override // zh1.u
    public void c(View view, Map map, Long l16) {
        kotlin.jvm.internal.o.g(view, "view");
        oh5.g gVar = m.f87773c;
        ((m) m.f87773c.getValue()).c(view, map, l16);
    }

    @Override // zh1.u
    public void d(int i16, boolean z16, boolean z17) {
        com.tencent.mm.ipcinvoker.extension.l.a(z9.f182649a, new FloatBallReportServiceProxy$MarkExitPageTaskData(i16, z16, z17), o.class, q.f87797d);
    }
}
