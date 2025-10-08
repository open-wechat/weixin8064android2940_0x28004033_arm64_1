package ri2;

import com.tencent.mm.autogen.mmdata.rpt.FinderFPSMonitorStruct;
import com.tencent.mm.sdk.platformtools.m2;
import oh5.f0;

/* loaded from: classes14.dex */
public final class n extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f346358d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f346359e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n(int i16, String str) {
        super(0);
        this.f346358d = i16;
        this.f346359e = str;
    }

    @Override // di5.a
    public Object invoke() {
        FinderFPSMonitorStruct finderFPSMonitorStruct = new FinderFPSMonitorStruct();
        finderFPSMonitorStruct.f53913d = this.f346358d;
        String str = this.f346359e;
        finderFPSMonitorStruct.f53914e = Long.parseLong(str);
        finderFPSMonitorStruct.f53915f = finderFPSMonitorStruct.b("commentSceneString", str, true);
        finderFPSMonitorStruct.l();
        m2.j("Finder.FinderFpsReporter", "[fpsReporter] " + finderFPSMonitorStruct.n(), null);
        return f0.f319900a;
    }
}
