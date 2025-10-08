package com.tencent.mm.autogen.mmdata.rpt;

import com.tencent.mm.sdk.platformtools.x8;
import java.util.Arrays;
import ql3.a;

/* loaded from: classes7.dex */
public final class BackupReportErrorStruct extends a {

    /* renamed from: d, reason: collision with root package name */
    public int f52672d;

    /* renamed from: e, reason: collision with root package name */
    public int f52673e;

    /* renamed from: f, reason: collision with root package name */
    public int f52674f;

    /* renamed from: g, reason: collision with root package name */
    public int f52675g;

    /* renamed from: h, reason: collision with root package name */
    public int f52676h;

    public BackupReportErrorStruct() {
        this.f52672d = 0;
        this.f52673e = 0;
        this.f52674f = 0;
        this.f52675g = 0;
        this.f52676h = 0;
    }

    @Override // ql3.a
    public int g() {
        return 22772;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f52672d);
        stringBuffer.append(",");
        stringBuffer.append(this.f52673e);
        stringBuffer.append(",");
        stringBuffer.append(this.f52674f);
        stringBuffer.append(",");
        stringBuffer.append(this.f52675g);
        stringBuffer.append(",");
        stringBuffer.append(this.f52676h);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("Scene:");
        stringBuffer.append(this.f52672d);
        stringBuffer.append("\r\nErrorCode:");
        stringBuffer.append(this.f52673e);
        stringBuffer.append("\r\nFailedTime:");
        stringBuffer.append(this.f52674f);
        stringBuffer.append("\r\nMergeSession:");
        stringBuffer.append(this.f52675g);
        stringBuffer.append("\r\nTotalSession:");
        stringBuffer.append(this.f52676h);
        return stringBuffer.toString();
    }

    public BackupReportErrorStruct(String str) {
        String[] strArrSplit;
        this.f52672d = 0;
        this.f52673e = 0;
        this.f52674f = 0;
        this.f52675g = 0;
        this.f52676h = 0;
        if (str == null || (strArrSplit = str.split(",")) == null) {
            return;
        }
        if (strArrSplit.length < 5) {
            String[] strArr = new String[5];
            Arrays.fill(strArr, 0, 5, "");
            System.arraycopy(strArrSplit, 0, strArr, 0, strArrSplit.length);
            strArrSplit = strArr;
        }
        this.f52672d = x8.O(strArrSplit[0], 0);
        this.f52673e = x8.O(strArrSplit[1], 0);
        this.f52674f = x8.O(strArrSplit[2], 0);
        this.f52675g = x8.O(strArrSplit[3], 0);
        this.f52676h = x8.O(strArrSplit[4], 0);
    }
}
