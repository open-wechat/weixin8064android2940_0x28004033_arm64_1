package oc5;

import com.qq.taf.jce.JceInputStream;
import com.qq.taf.jce.JceOutputStream;
import com.qq.taf.jce.JceStruct;

/* loaded from: classes11.dex */
public final class a extends JceStruct {

    /* renamed from: d, reason: collision with root package name */
    public int f317927d = 0;

    /* renamed from: e, reason: collision with root package name */
    public int f317928e = 0;

    @Override // com.qq.taf.jce.JceStruct
    public void readFrom(JceInputStream jceInputStream) {
        this.f317927d = jceInputStream.read(this.f317927d, 0, true);
        this.f317928e = jceInputStream.read(this.f317928e, 1, false);
    }

    @Override // com.qq.taf.jce.JceStruct
    public void writeTo(JceOutputStream jceOutputStream) {
        jceOutputStream.write(this.f317927d, 0);
        jceOutputStream.write(this.f317928e, 1);
    }
}
