package pl;

import java.io.Serializable;

/* loaded from: classes9.dex */
public class a implements Serializable {

    /* renamed from: d, reason: collision with root package name */
    public int f328097d;

    /* renamed from: e, reason: collision with root package name */
    public long f328098e;

    /* renamed from: f, reason: collision with root package name */
    public String f328099f;

    /* renamed from: g, reason: collision with root package name */
    public int f328100g;

    /* renamed from: h, reason: collision with root package name */
    public boolean f328101h;

    /* renamed from: i, reason: collision with root package name */
    public int f328102i;

    public a(int i16, long j16, String str, int i17, boolean z16, int i18) {
        this.f328097d = i16;
        this.f328098e = j16;
        this.f328099f = str;
        this.f328100g = i17;
        this.f328101h = z16;
        this.f328102i = i18;
    }

    public String toString() {
        return this.f328099f + " id:" + this.f328098e + " unReadCount:" + this.f328100g + "\u3000notificationId:" + this.f328097d;
    }

    public a(int i16, boolean z16) {
        this.f328098e = -1L;
        this.f328099f = "";
        this.f328102i = 0;
        this.f328097d = i16;
        this.f328101h = z16;
    }
}
