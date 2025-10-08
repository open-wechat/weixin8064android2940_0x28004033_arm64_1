package tk0;

import com.tencent.midas.comm.log.util.APLogFileUtil;
import com.tencent.mm.autogen.mmdata.rpt.MagicCardIndexSystemReporterStruct;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes8.dex */
public final class y extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f365155d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.h0 f365156e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ boolean f365157f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.h0 f365158g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ String f365159h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y(String str, kotlin.jvm.internal.h0 h0Var, boolean z16, kotlin.jvm.internal.h0 h0Var2, String str2) {
        super(0);
        this.f365155d = str;
        this.f365156e = h0Var;
        this.f365157f = z16;
        this.f365158g = h0Var2;
        this.f365159h = str2;
    }

    @Override // di5.a
    public Object invoke() {
        MagicCardIndexSystemReporterStruct magicCardIndexSystemReporterStruct = new MagicCardIndexSystemReporterStruct();
        magicCardIndexSystemReporterStruct.f56207g = magicCardIndexSystemReporterStruct.b("Action", this.f365155d, true);
        magicCardIndexSystemReporterStruct.f56204d = magicCardIndexSystemReporterStruct.b("BizScene", (String) this.f365156e.f292782d, true);
        magicCardIndexSystemReporterStruct.f56206f = this.f365157f ? 1 : 0;
        magicCardIndexSystemReporterStruct.f56209i = magicCardIndexSystemReporterStruct.b("TraceId", (String) this.f365158g.f292782d, true);
        String str = this.f365159h;
        magicCardIndexSystemReporterStruct.f56208h = magicCardIndexSystemReporterStruct.b("ExtraJson", str != null ? wk5.i0.r(str, ",", ";", false) : null, true);
        magicCardIndexSystemReporterStruct.l();
        String strN = magicCardIndexSystemReporterStruct.n();
        kotlin.jvm.internal.o.f(strN, "toShowString(...)");
        m2.j("MagicCardIndexSystemReporter", "mediaEvent, struct: ".concat(wk5.i0.r(strN, APLogFileUtil.SEPARATOR_LINE, ", ", false)), null);
        return oh5.f0.f319900a;
    }
}
