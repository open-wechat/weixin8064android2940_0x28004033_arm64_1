package ih1;

import com.tencent.wechat.aff.affroam.t0;
import kotlin.jvm.internal.o;
import org.json.JSONObject;

/* loaded from: classes7.dex */
public final class d {

    /* renamed from: i */
    public static final c f270020i = new c(null);

    /* renamed from: a */
    public String f270021a;

    /* renamed from: b */
    public g f270022b;

    /* renamed from: c */
    public String f270023c;

    /* renamed from: d */
    public String f270024d;

    /* renamed from: e */
    public String f270025e;

    /* renamed from: f */
    public String f270026f;

    /* renamed from: g */
    public String f270027g;

    /* renamed from: h */
    public boolean f270028h;

    public d(String deviceId, g deviceType, String deviceNickname, String deviceRemark, String devicePath, String deviceUUID, String uriPath) {
        o.g(deviceId, "deviceId");
        o.g(deviceType, "deviceType");
        o.g(deviceNickname, "deviceNickname");
        o.g(deviceRemark, "deviceRemark");
        o.g(devicePath, "devicePath");
        o.g(deviceUUID, "deviceUUID");
        o.g(uriPath, "uriPath");
        this.f270021a = deviceId;
        this.f270022b = deviceType;
        this.f270023c = deviceNickname;
        this.f270024d = deviceRemark;
        this.f270025e = devicePath;
        this.f270026f = deviceUUID;
        this.f270027g = uriPath;
    }

    public static d a(d dVar, String deviceId, g gVar, String str, String str2, String str3, String str4, String str5, int i16, Object obj) {
        if ((i16 & 1) != 0) {
            deviceId = dVar.f270021a;
        }
        if ((i16 & 2) != 0) {
            gVar = dVar.f270022b;
        }
        g deviceType = gVar;
        if ((i16 & 4) != 0) {
            str = dVar.f270023c;
        }
        String deviceNickname = str;
        if ((i16 & 8) != 0) {
            str2 = dVar.f270024d;
        }
        String deviceRemark = str2;
        if ((i16 & 16) != 0) {
            str3 = dVar.f270025e;
        }
        String devicePath = str3;
        if ((i16 & 32) != 0) {
            str4 = dVar.f270026f;
        }
        String deviceUUID = str4;
        if ((i16 & 64) != 0) {
            str5 = dVar.f270027g;
        }
        String uriPath = str5;
        dVar.getClass();
        o.g(deviceId, "deviceId");
        o.g(deviceType, "deviceType");
        o.g(deviceNickname, "deviceNickname");
        o.g(deviceRemark, "deviceRemark");
        o.g(devicePath, "devicePath");
        o.g(deviceUUID, "deviceUUID");
        o.g(uriPath, "uriPath");
        return new d(deviceId, deviceType, deviceNickname, deviceRemark, devicePath, deviceUUID, uriPath);
    }

    public final String b() {
        String str = this.f270024d;
        return str.length() == 0 ? this.f270023c : str;
    }

    public final String c() {
        String string = new JSONObject().put("deviceId", this.f270021a).put("deviceType", this.f270022b.h()).put("deviceNickname", this.f270023c).put("deviceRemark", this.f270024d).put("devicePath", this.f270025e).put("deviceUUID", this.f270026f).put("uriPath", this.f270027g).toString();
        o.f(string, "toString(...)");
        return string;
    }

    public final void d(String str) {
        o.g(str, "<set-?>");
        this.f270025e = str;
    }

    public final t0 e() {
        t0 t0Var = new t0();
        t0Var.f202592d = this.f270022b.h();
        t0Var.f202593e = this.f270021a;
        t0Var.f202594f = this.f270025e;
        t0Var.f202595g = this.f270023c;
        t0Var.f202596h = this.f270026f;
        t0Var.f202597i = this.f270027g;
        t0Var.f202598m = this.f270024d;
        t0Var.f202599n = this.f270028h;
        return t0Var;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return o.b(this.f270021a, dVar.f270021a) && this.f270022b == dVar.f270022b && o.b(this.f270023c, dVar.f270023c) && o.b(this.f270024d, dVar.f270024d) && o.b(this.f270025e, dVar.f270025e) && o.b(this.f270026f, dVar.f270026f) && o.b(this.f270027g, dVar.f270027g);
    }

    public int hashCode() {
        return (((((((((((this.f270021a.hashCode() * 31) + this.f270022b.hashCode()) * 31) + this.f270023c.hashCode()) * 31) + this.f270024d.hashCode()) * 31) + this.f270025e.hashCode()) * 31) + this.f270026f.hashCode()) * 31) + this.f270027g.hashCode();
    }

    public String toString() {
        String str = "UnifyDeviceInfo@" + hashCode() + "(deviceId: " + this.f270021a + ", deviceType: " + this.f270022b + ", deviceNickname: " + this.f270023c + ", deviceRemark: " + this.f270024d + ", devicePath: " + this.f270025e + ", deviceUUID: " + this.f270026f + ", uriPath: " + this.f270027g + ')';
        o.f(str, "toString(...)");
        return str;
    }
}
