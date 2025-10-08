package com.tencent.tmassistantsdk.openSDK.param.jce;

import com.qq.taf.jce.JceInputStream;
import com.qq.taf.jce.JceOutputStream;
import com.qq.taf.jce.JceStruct;
import java.io.UnsupportedEncodingException;

/* loaded from: classes11.dex */
public final class URIActionRequest extends JceStruct {
    public String uri;

    public URIActionRequest() {
        this.uri = "";
    }

    @Override // com.qq.taf.jce.JceStruct
    public void readFrom(JceInputStream jceInputStream) {
        this.uri = jceInputStream.readString(0, true);
    }

    @Override // com.qq.taf.jce.JceStruct
    public void writeTo(JceOutputStream jceOutputStream) throws UnsupportedEncodingException {
        jceOutputStream.write(this.uri, 0);
    }

    public URIActionRequest(String str) {
        this.uri = str;
    }
}
