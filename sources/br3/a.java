package br3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes11.dex */
public class a extends l {

    /* renamed from: c */
    public final /* synthetic */ int f17500c;

    /* renamed from: d */
    public final /* synthetic */ e f17501d;

    public a(e eVar, f fVar, int i16) {
        this.f17501d = eVar;
        this.f17500c = i16;
    }

    @Override // br3.l
    public Object a() {
        SnsMethodCalculate.markStartTimeMs("computeValue", "com.tencent.mm.plugin.sns.ad.device.utils.ua.odex.ELFDataParser$ELFFileImpl$ELFHeaderImpl$1");
        c cVar = new c(this.f17501d, this.f17500c);
        SnsMethodCalculate.markEndTimeMs("computeValue", "com.tencent.mm.plugin.sns.ad.device.utils.ua.odex.ELFDataParser$ELFFileImpl$ELFHeaderImpl$1");
        return cVar;
    }
}
