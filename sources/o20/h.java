package o20;

import com.tencent.mm.storage.i8;

/* loaded from: classes10.dex */
public class h {

    /* renamed from: a */
    public final double f316075a;

    /* renamed from: b */
    public final double f316076b;

    /* renamed from: c */
    public int f316077c;

    /* renamed from: d */
    public int f316078d;

    /* renamed from: e */
    public String f316079e;

    /* renamed from: f */
    public Object f316080f;

    /* renamed from: g */
    public boolean f316081g;

    public h(double d16, double d17) {
        this(d16, d17, false);
    }

    public boolean equals(Object obj) {
        if (obj == null || !(obj instanceof h)) {
            return false;
        }
        return ((h) obj).toString().equals(toString());
    }

    public String toString() {
        StringBuilder sb6 = new StringBuilder();
        sb6.append((int) (this.f316075a * 1000000.0d));
        String string = "";
        sb6.append("");
        sb6.append((int) (this.f316076b * 1000000.0d));
        Object obj = this.f316080f;
        if (obj != null) {
            if ((obj instanceof Integer) || (obj instanceof Long) || (obj instanceof Double) || (obj instanceof Float) || (obj instanceof String)) {
                string = this.f316080f + "";
            } else if (obj instanceof i8) {
                string = ((i8) this.f316080f).getMsgId() + "_" + ((i8) this.f316080f).V0();
            } else {
                string = obj.toString();
            }
        }
        sb6.append(string);
        return sb6.toString();
    }

    public h(double d16, double d17, boolean z16) {
        this.f316080f = "";
        this.f316075a = d16;
        this.f316076b = d17;
        this.f316081g = z16;
    }

    public h(double d16, double d17, int i16, Object obj, boolean z16) {
        this.f316075a = d16;
        this.f316076b = d17;
        this.f316080f = obj;
        this.f316077c = i16;
        this.f316081g = z16;
    }
}
