package br3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes11.dex */
public class b extends l {

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f17502c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f17503d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ c f17504e;

    public b(c cVar, e eVar, int i16, int i17) {
        this.f17504e = cVar;
        this.f17502c = i16;
        this.f17503d = i17;
    }

    @Override // br3.l
    public Object a() {
        SnsMethodCalculate.markStartTimeMs("computeValue", "com.tencent.mm.plugin.sns.ad.device.utils.ua.odex.ELFDataParser$ELFFileImpl$ELFHeaderImpl$ELFSectionHeaderImpl$1");
        d dVar = new d(this.f17504e.f17509e, this.f17502c, this.f17503d);
        SnsMethodCalculate.markEndTimeMs("computeValue", "com.tencent.mm.plugin.sns.ad.device.utils.ua.odex.ELFDataParser$ELFFileImpl$ELFHeaderImpl$ELFSectionHeaderImpl$1");
        return dVar;
    }
}
