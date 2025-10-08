package hn4;

import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import gp3.j;

/* loaded from: classes6.dex */
public class a extends j {

    /* renamed from: d, reason: collision with root package name */
    public final int f263454d;

    public a() {
        int iAppendAttrs = super.appendAttrs(new com.tencent.mm.protobuf.j[]{com.tencent.mm.protobuf.j.e(0, "billno", "", 1, false, null), com.tencent.mm.protobuf.j.e(0, "newaatype", "", 2, false, null), com.tencent.mm.protobuf.j.e(0, "receivertitle", "", 1, false, null), com.tencent.mm.protobuf.j.e(0, "launchertitle", "", 1, false, null), com.tencent.mm.protobuf.j.e(0, "notinertitle", "", 1, false, null), com.tencent.mm.protobuf.j.e(0, "receiverlist", "", 1, false, null), com.tencent.mm.protobuf.j.e(0, "payertitle", "", 1, false, null), com.tencent.mm.protobuf.j.e(0, "payerlist", "", 1, false, null), com.tencent.mm.protobuf.j.e(0, "customize_payerlist", "", 1, false, null), com.tencent.mm.protobuf.j.e(0, "outtradeno", "", 1, false, null), com.tencent.mm.protobuf.j.e(0, TPReportKeys.Common.COMMON_SEQ, "", 2, false, null), com.tencent.mm.protobuf.j.e(0, "launcherusername", "", 1, false, null)});
        this.f263454d = iAppendAttrs;
        super.set__serialName("newaa");
        super.set__xmlPrefixTag("");
        super.set__trim(true);
        super.replaceDefault(iAppendAttrs, new Object[]{null, 0, null, null, null, null, null, null, null, null, 0, null});
    }

    public int k() {
        return super.getInteger(this.f263454d + 1);
    }
}
