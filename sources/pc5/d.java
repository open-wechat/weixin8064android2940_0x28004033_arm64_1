package pc5;

import com.qq.taf.jce.JceInputStream;
import com.qq.taf.jce.JceOutputStream;
import com.qq.taf.jce.JceStruct;
import java.io.UnsupportedEncodingException;

/* loaded from: classes11.dex */
public final class d extends JceStruct {

    /* renamed from: d, reason: collision with root package name */
    public String f326604d = "";

    /* renamed from: e, reason: collision with root package name */
    public String f326605e = "";

    /* renamed from: f, reason: collision with root package name */
    public String f326606f = "";

    /* renamed from: g, reason: collision with root package name */
    public String f326607g = "";

    /* renamed from: h, reason: collision with root package name */
    public int f326608h = 0;

    /* renamed from: i, reason: collision with root package name */
    public String f326609i = "";

    /* renamed from: m, reason: collision with root package name */
    public String f326610m = "";

    /* renamed from: n, reason: collision with root package name */
    public int f326611n = 0;

    @Override // com.qq.taf.jce.JceStruct
    public JceStruct newInit() {
        return new d();
    }

    @Override // com.qq.taf.jce.JceStruct
    public void readFrom(JceInputStream jceInputStream) {
        this.f326604d = jceInputStream.readString(0, false);
        this.f326605e = jceInputStream.readString(1, false);
        this.f326606f = jceInputStream.readString(2, false);
        this.f326607g = jceInputStream.readString(3, false);
        this.f326608h = jceInputStream.read(this.f326608h, 4, false);
        this.f326609i = jceInputStream.readString(5, false);
        this.f326610m = jceInputStream.readString(6, false);
        this.f326611n = jceInputStream.read(this.f326611n, 7, false);
    }

    @Override // com.qq.taf.jce.JceStruct
    public void writeTo(JceOutputStream jceOutputStream) throws UnsupportedEncodingException {
        String str = this.f326604d;
        if (str != null) {
            jceOutputStream.write(str, 0);
        }
        String str2 = this.f326605e;
        if (str2 != null) {
            jceOutputStream.write(str2, 1);
        }
        String str3 = this.f326606f;
        if (str3 != null) {
            jceOutputStream.write(str3, 2);
        }
        String str4 = this.f326607g;
        if (str4 != null) {
            jceOutputStream.write(str4, 3);
        }
        int i16 = this.f326608h;
        if (i16 != 0) {
            jceOutputStream.write(i16, 4);
        }
        String str5 = this.f326609i;
        if (str5 != null) {
            jceOutputStream.write(str5, 5);
        }
        String str6 = this.f326610m;
        if (str6 != null) {
            jceOutputStream.write(str6, 6);
        }
        int i17 = this.f326611n;
        if (i17 != 0) {
            jceOutputStream.write(i17, 7);
        }
    }
}
