package fk2;

import com.tencent.midas.comm.log.util.APLogFileUtil;
import com.tencent.mm.autogen.mmdata.rpt.FinderFeedLoadingTimeExStruct;

/* loaded from: classes11.dex */
public final class n1 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderFeedLoadingTimeExStruct f230494d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n1(FinderFeedLoadingTimeExStruct finderFeedLoadingTimeExStruct) {
        super(0);
        this.f230494d = finderFeedLoadingTimeExStruct;
    }

    @Override // di5.a
    public Object invoke() {
        if (wg.t.f391875k == null) {
            synchronized ("Matrix.battery.LifeCycle") {
                if (wg.t.f391875k == null) {
                    throw new IllegalStateException("Call #init() first!".toString());
                }
            }
        }
        wg.t tVar = wg.t.f391875k;
        kotlin.jvm.internal.o.d(tVar);
        wg.c cVarC = tVar.c();
        this.f230494d.I = cVarC.b();
        this.f230494d.f53958J = cVarC.c() ? 1L : 0L;
        FinderFeedLoadingTimeExStruct finderFeedLoadingTimeExStruct = this.f230494d;
        cVarC.f();
        finderFeedLoadingTimeExStruct.K = 0L;
        this.f230494d.k();
        String strN = this.f230494d.n();
        kotlin.jvm.internal.o.f(strN, "toShowString(...)");
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLoadingTimeReporter", "report20713 info:".concat(wk5.i0.r(strN, APLogFileUtil.SEPARATOR_LINE, " ", false)), null);
        return oh5.f0.f319900a;
    }
}
