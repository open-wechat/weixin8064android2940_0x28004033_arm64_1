package s3;

import android.app.Notification;

/* loaded from: classes9.dex */
public class g1 implements k1 {

    /* renamed from: a, reason: collision with root package name */
    public final String f351577a;

    /* renamed from: b, reason: collision with root package name */
    public final int f351578b;

    /* renamed from: c, reason: collision with root package name */
    public final String f351579c;

    /* renamed from: d, reason: collision with root package name */
    public final Notification f351580d;

    public g1(String str, int i16, String str2, Notification notification) {
        this.f351577a = str;
        this.f351578b = i16;
        this.f351579c = str2;
        this.f351580d = notification;
    }

    public String toString() {
        return "NotifyTask[packageName:" + this.f351577a + ", id:" + this.f351578b + ", tag:" + this.f351579c + "]";
    }
}
