package com.tencent.mm.plugin.expt.hellhound.ext.session.report;

import android.os.Process;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.ArrayList;
import java.util.List;
import ql3.a;
import rg0.j1;
import vg0.c;

/* loaded from: classes8.dex */
public class HellCommonReportStruct extends a {

    /* renamed from: d, reason: collision with root package name */
    public final int f94252d;

    /* renamed from: e, reason: collision with root package name */
    public int f94253e = 0;

    /* renamed from: f, reason: collision with root package name */
    public String f94254f = "";

    /* renamed from: g, reason: collision with root package name */
    public long f94255g = 0;

    /* renamed from: h, reason: collision with root package name */
    public long f94256h = 0;

    /* renamed from: i, reason: collision with root package name */
    public long f94257i = 0;

    /* renamed from: j, reason: collision with root package name */
    public String f94258j = "";

    public HellCommonReportStruct(int i16) {
        this.f94252d = 0;
        this.f94252d = i16;
    }

    public static boolean p(int i16, String str, int i17) {
        if (x8.K0(str) || i16 <= 0) {
            return false;
        }
        List listC = a.c(str.replace(',', '#'), i17);
        if (listC != null) {
            HellCommonReportStruct hellCommonReportStruct = new HellCommonReportStruct(i16);
            hellCommonReportStruct.f94253e = Process.myPid();
            hellCommonReportStruct.f94254f = hellCommonReportStruct.b("PName", ((c) j1.p().a()).f381488a, true);
            hellCommonReportStruct.f94255g = a.e();
            ArrayList arrayList = (ArrayList) listC;
            hellCommonReportStruct.f94257i = arrayList.size();
            for (int i18 = 0; i18 < arrayList.size(); i18++) {
                hellCommonReportStruct.f94256h = i18;
                hellCommonReportStruct.f94258j = hellCommonReportStruct.b("DataContent", (String) arrayList.get(i18), false);
                hellCommonReportStruct.k();
            }
        }
        return true;
    }

    @Override // ql3.a
    public int g() {
        return this.f94252d;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f94253e);
        stringBuffer.append(",");
        stringBuffer.append(this.f94254f);
        stringBuffer.append(",");
        stringBuffer.append(this.f94255g);
        stringBuffer.append(",");
        stringBuffer.append(this.f94256h);
        stringBuffer.append(",");
        stringBuffer.append(this.f94257i);
        stringBuffer.append(",");
        stringBuffer.append(this.f94258j);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("PId:");
        stringBuffer.append(this.f94253e);
        stringBuffer.append("\r\nPName:");
        stringBuffer.append(this.f94254f);
        stringBuffer.append("\r\nSeq:");
        stringBuffer.append(this.f94255g);
        stringBuffer.append("\r\nSubSeq:");
        stringBuffer.append(this.f94256h);
        stringBuffer.append("\r\nSubSeqSum:");
        stringBuffer.append(this.f94257i);
        stringBuffer.append("\r\nDataContent:");
        stringBuffer.append(this.f94258j);
        return stringBuffer.toString();
    }
}
