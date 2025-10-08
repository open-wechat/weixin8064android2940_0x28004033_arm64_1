package oc5;

import com.qq.taf.jce.JceInputStream;
import com.qq.taf.jce.JceOutputStream;
import com.qq.taf.jce.JceStruct;

/* loaded from: classes11.dex */
public final class b extends JceStruct {

    /* renamed from: d, reason: collision with root package name */
    public int f317929d = 0;

    /* renamed from: e, reason: collision with root package name */
    public int f317930e = 0;

    /* renamed from: f, reason: collision with root package name */
    public int f317931f = 0;

    @Override // com.qq.taf.jce.JceStruct
    public void readFrom(JceInputStream jceInputStream) {
        this.f317929d = jceInputStream.read(this.f317929d, 1, true);
        this.f317930e = jceInputStream.read(this.f317930e, 2, true);
        this.f317931f = jceInputStream.read(this.f317931f, 3, true);
    }

    @Override // com.qq.taf.jce.JceStruct
    public void writeTo(JceOutputStream jceOutputStream) {
        jceOutputStream.write(this.f317929d, 1);
        jceOutputStream.write(this.f317930e, 2);
        jceOutputStream.write(this.f317931f, 3);
    }
}
