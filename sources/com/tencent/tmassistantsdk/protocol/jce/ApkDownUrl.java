package com.tencent.tmassistantsdk.protocol.jce;

import com.qq.taf.jce.JceInputStream;
import com.qq.taf.jce.JceOutputStream;
import com.qq.taf.jce.JceStruct;
import java.io.UnsupportedEncodingException;
import java.util.ArrayList;
import java.util.Collection;

/* loaded from: classes11.dex */
public final class ApkDownUrl extends JceStruct {
    static ArrayList<String> cache_urlList;
    public byte type;
    public ArrayList<String> urlList;

    public ApkDownUrl() {
        this.type = (byte) 0;
        this.urlList = null;
    }

    @Override // com.qq.taf.jce.JceStruct
    public void readFrom(JceInputStream jceInputStream) {
        this.type = jceInputStream.read(this.type, 0, true);
        if (cache_urlList == null) {
            ArrayList<String> arrayList = new ArrayList<>();
            cache_urlList = arrayList;
            arrayList.add("");
        }
        this.urlList = (ArrayList) jceInputStream.read((JceInputStream) cache_urlList, 1, true);
    }

    @Override // com.qq.taf.jce.JceStruct
    public void writeTo(JceOutputStream jceOutputStream) throws UnsupportedEncodingException {
        jceOutputStream.write(this.type, 0);
        jceOutputStream.write((Collection) this.urlList, 1);
    }

    public ApkDownUrl(byte b16, ArrayList<String> arrayList) {
        this.type = b16;
        this.urlList = arrayList;
    }
}
