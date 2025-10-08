package eu4;

import com.tencent.mm.app.x;
import com.tencent.mm.app.z;
import com.tencent.mm.autogen.mmdata.rpt.SystemServiceHookStatusStruct;
import kotlin.jvm.internal.q;
import oh5.f0;
import wk5.i0;

/* loaded from: classes8.dex */
public final class e extends q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f224068d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f224069e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(String str, String str2) {
        super(0);
        this.f224068d = str;
        this.f224069e = str2;
    }

    @Override // di5.a
    public Object invoke() {
        Throwable th6 = new Throwable();
        SystemServiceHookStatusStruct systemServiceHookStatusStruct = new SystemServiceHookStatusStruct();
        systemServiceHookStatusStruct.f58107d = 1;
        systemServiceHookStatusStruct.f58114k = systemServiceHookStatusStruct.b("ProcessName", z.f51272c, true);
        systemServiceHookStatusStruct.f58110g = systemServiceHookStatusStruct.b("CurrentActivity", x.INSTANCE.h(), true);
        systemServiceHookStatusStruct.f58111h = systemServiceHookStatusStruct.b("MethodStack", i0.r(oh5.a.b(th6), ",", ";", false), true);
        systemServiceHookStatusStruct.f58115l = systemServiceHookStatusStruct.b("ErrStack", i0.t(this.f224068d, ",", ";", false, 4, null), true);
        systemServiceHookStatusStruct.f58109f = systemServiceHookStatusStruct.b("MethodName", this.f224069e, true);
        systemServiceHookStatusStruct.f58117n = 4;
        g.a(g.f224072a, systemServiceHookStatusStruct);
        return f0.f319900a;
    }
}
