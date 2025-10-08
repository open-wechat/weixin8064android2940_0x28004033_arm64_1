package kz2;

import com.tencent.mm.autogen.mmdata.rpt.ContactTagManagementReportStruct;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes.dex */
public class m implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ long f294664d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ long f294665e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ long f294666f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ long f294667g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ long f294668h;

    public m(long j16, long j17, long j18, long j19, long j26) {
        this.f294664d = j16;
        this.f294665e = j17;
        this.f294666f = j18;
        this.f294667g = j19;
        this.f294668h = j26;
    }

    @Override // java.lang.Runnable
    public void run() {
        ContactTagManagementReportStruct contactTagManagementReportStruct = new ContactTagManagementReportStruct();
        long j16 = this.f294664d;
        contactTagManagementReportStruct.f53018d = j16;
        long j17 = this.f294665e;
        contactTagManagementReportStruct.f53019e = j17;
        long j18 = this.f294666f;
        contactTagManagementReportStruct.f53020f = j18;
        long j19 = this.f294667g;
        contactTagManagementReportStruct.f53021g = j19;
        long j26 = this.f294668h;
        contactTagManagementReportStruct.f53022h = j26;
        contactTagManagementReportStruct.k();
        m2.j("MicroMsg.Label.LabelUtils", "24176 setSource = " + j16 + ",setAction = " + j17 + ",setOperate_label_cnt = " + j18 + ",setAdd_member_cnt = " + j19 + ",setRemove_member_cnt = " + j26, null);
    }
}
