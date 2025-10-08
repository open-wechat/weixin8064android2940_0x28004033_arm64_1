package eu4;

import android.util.Log;
import com.tencent.mm.app.x;
import com.tencent.mm.app.z;
import com.tencent.mm.autogen.mmdata.rpt.SystemServiceHookStatusStruct;
import kotlin.jvm.internal.q;
import oh5.f0;
import wk5.i0;

/* loaded from: classes8.dex */
public final class c extends q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f224063d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f224064e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(String str, String str2) {
        super(0);
        this.f224063d = str;
        this.f224064e = str2;
    }

    @Override // di5.a
    public Object invoke() {
        SystemServiceHookStatusStruct systemServiceHookStatusStruct = new SystemServiceHookStatusStruct();
        systemServiceHookStatusStruct.f58107d = 0;
        systemServiceHookStatusStruct.f58114k = systemServiceHookStatusStruct.b("ProcessName", z.f51272c, true);
        systemServiceHookStatusStruct.f58115l = systemServiceHookStatusStruct.b("ErrStack", i0.t(this.f224063d + " \n " + Log.getStackTraceString(new Throwable()), ",", ";", false, 4, null), true);
        systemServiceHookStatusStruct.f58110g = systemServiceHookStatusStruct.b("CurrentActivity", x.INSTANCE.h(), true);
        systemServiceHookStatusStruct.f58108e = systemServiceHookStatusStruct.b("ServiceName", this.f224064e, true);
        systemServiceHookStatusStruct.f58117n = 3;
        g.a(g.f224072a, systemServiceHookStatusStruct);
        return f0.f319900a;
    }
}
