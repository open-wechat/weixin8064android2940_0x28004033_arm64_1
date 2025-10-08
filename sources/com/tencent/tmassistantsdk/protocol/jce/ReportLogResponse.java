package com.tencent.tmassistantsdk.protocol.jce;

import com.qq.taf.jce.JceDisplayer;
import com.qq.taf.jce.JceInputStream;
import com.qq.taf.jce.JceOutputStream;
import com.qq.taf.jce.JceStruct;
import com.qq.taf.jce.JceUtil;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes11.dex */
public final class ReportLogResponse extends JceStruct implements Cloneable {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    private static final String TAG = "ReportLogResponse";
    public int ret;

    public ReportLogResponse() {
        this.ret = 0;
    }

    public String className() {
        return "jce.ReportLogResponse";
    }

    public Object clone() {
        try {
            return super.clone();
        } catch (CloneNotSupportedException unused) {
            return null;
        }
    }

    @Override // com.qq.taf.jce.JceStruct
    public void display(StringBuilder sb6, int i16) {
        new JceDisplayer(sb6, i16).display(this.ret, "ret");
    }

    @Override // com.qq.taf.jce.JceStruct
    public void displaySimple(StringBuilder sb6, int i16) {
        new JceDisplayer(sb6, i16).displaySimple(this.ret, false);
    }

    public boolean equals(Object obj) {
        if (obj == null) {
            return false;
        }
        return JceUtil.equals(this.ret, ((ReportLogResponse) obj).ret);
    }

    public String fullClassName() {
        return TAG;
    }

    public int getRet() {
        return this.ret;
    }

    public int hashCode() throws Exception {
        try {
            throw new Exception("Need define key first!");
        } catch (Exception e16) {
            m2.n(TAG, e16, "", new Object[0]);
            return 0;
        }
    }

    @Override // com.qq.taf.jce.JceStruct
    public void readFrom(JceInputStream jceInputStream) {
        this.ret = jceInputStream.read(this.ret, 0, true);
    }

    public void setRet(int i16) {
        this.ret = i16;
    }

    @Override // com.qq.taf.jce.JceStruct
    public void writeTo(JceOutputStream jceOutputStream) {
        jceOutputStream.write(this.ret, 0);
    }

    public ReportLogResponse(int i16) {
        this.ret = i16;
    }
}
