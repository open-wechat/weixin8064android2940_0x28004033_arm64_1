package eu4;

import com.tencent.mm.app.z;
import com.tencent.mm.autogen.mmdata.rpt.SystemServiceHookStatusStruct;
import kotlin.jvm.internal.q;
import oh5.f0;

/* loaded from: classes8.dex */
public final class f extends q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ long f224070d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f224071e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(long j16, int i16) {
        super(0);
        this.f224070d = j16;
        this.f224071e = i16;
    }

    @Override // di5.a
    public Object invoke() {
        SystemServiceHookStatusStruct systemServiceHookStatusStruct = new SystemServiceHookStatusStruct();
        systemServiceHookStatusStruct.f58107d = 3;
        systemServiceHookStatusStruct.f58114k = systemServiceHookStatusStruct.b("ProcessName", z.f51272c, true);
        systemServiceHookStatusStruct.f58118o = this.f224070d / 1000;
        systemServiceHookStatusStruct.f58119p = this.f224071e;
        systemServiceHookStatusStruct.f58117n = 3;
        g.a(g.f224072a, systemServiceHookStatusStruct);
        return f0.f319900a;
    }
}
