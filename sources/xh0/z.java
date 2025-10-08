package xh0;

import com.tencent.mm.autogen.mmdata.rpt.FinderLiveErrorReportStruct;

/* loaded from: classes13.dex */
public final class z extends kotlin.jvm.internal.q implements di5.q {

    /* renamed from: d, reason: collision with root package name */
    public static final z f423715d = new z();

    public z() {
        super(3);
    }

    @Override // di5.q
    public Object invoke(Object obj, Object obj2, Object obj3) {
        y scene = (y) obj;
        int iIntValue = ((Number) obj2).intValue();
        String msg = (String) obj3;
        kotlin.jvm.internal.o.g(scene, "scene");
        kotlin.jvm.internal.o.g(msg, "msg");
        FinderLiveErrorReportStruct finderLiveErrorReportStruct = new FinderLiveErrorReportStruct();
        finderLiveErrorReportStruct.f54318e = iIntValue;
        finderLiveErrorReportStruct.f54321h = scene.f423714d;
        finderLiveErrorReportStruct.f54319f = finderLiveErrorReportStruct.b("opMsg", msg, true);
        finderLiveErrorReportStruct.k();
        return oh5.f0.f319900a;
    }
}
