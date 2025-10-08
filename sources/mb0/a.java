package mb0;

import com.tencent.mm.autogen.mmdata.rpt.VoIPMobileReportStruct;
import kotlin.jvm.internal.o;

/* loaded from: classes13.dex */
public final class a {

    /* renamed from: b */
    public int f303739b;

    /* renamed from: c */
    public int f303740c;

    /* renamed from: d */
    public int f303741d;

    /* renamed from: e */
    public boolean f303742e;

    /* renamed from: a */
    public String f303738a = "";

    /* renamed from: f */
    public int f303743f = -1;

    public final void a() {
        boolean z16;
        if (o.b(this.f303738a, "0")) {
            this.f303742e = true;
            return;
        }
        if (this.f303743f < 3) {
            this.f303743f = 3;
            z16 = true;
        } else {
            z16 = false;
        }
        if (z16) {
            this.f303742e = false;
            VoIPMobileReportStruct voIPMobileReportStruct = new VoIPMobileReportStruct();
            voIPMobileReportStruct.f58719e = voIPMobileReportStruct.b("RoomUin", this.f303738a, true);
            voIPMobileReportStruct.f58721g = this.f303739b;
            voIPMobileReportStruct.f58720f = this.f303740c;
            voIPMobileReportStruct.f58718d = this.f303741d;
            voIPMobileReportStruct.f58722h = 1;
            voIPMobileReportStruct.f58723i = 2;
            voIPMobileReportStruct.o();
            voIPMobileReportStruct.k();
        }
    }
}
