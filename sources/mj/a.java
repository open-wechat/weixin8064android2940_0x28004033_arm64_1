package mj;

import com.tencent.mm.autogen.mmdata.rpt.MagicAdReportStruct;
import com.tencent.mm.sdk.platformtools.m2;
import dj.a0;
import wk5.i0;

/* loaded from: classes7.dex */
public final class a implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f305566d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f305567e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ a0 f305568f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f305569g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ String f305570h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ String f305571i;

    public a(String str, String str2, a0 a0Var, int i16, String str3, String str4) {
        this.f305566d = str;
        this.f305567e = str2;
        this.f305568f = a0Var;
        this.f305569g = i16;
        this.f305570h = str3;
        this.f305571i = str4;
    }

    @Override // java.lang.Runnable
    public final void run() {
        MagicAdReportStruct magicAdReportStruct = new MagicAdReportStruct();
        magicAdReportStruct.f56152d = magicAdReportStruct.b("PosId", this.f305566d, true);
        magicAdReportStruct.f56153e = magicAdReportStruct.b("Aid", this.f305567e, true);
        magicAdReportStruct.f56154f = this.f305568f.f211798d;
        magicAdReportStruct.f56155g = this.f305569g;
        String str = this.f305570h;
        magicAdReportStruct.f56156h = magicAdReportStruct.b("Extra", str != null ? i0.s(str, ',', ';', false, 4, null) : null, true);
        String str2 = this.f305571i;
        magicAdReportStruct.f56157i = magicAdReportStruct.b("Extra2", str2 != null ? i0.s(str2, ',', ';', false, 4, null) : null, true);
        magicAdReportStruct.k();
        m2.j("MicroMsg.MagicAdCommonReporter", "35978, posId = " + magicAdReportStruct.f56152d + ", aid = " + magicAdReportStruct.f56153e + ", actionType = " + magicAdReportStruct.f56154f + ", value = " + magicAdReportStruct.f56155g + ", extra = " + magicAdReportStruct.f56156h + ", extra2 = " + magicAdReportStruct.f56157i, null);
    }
}
