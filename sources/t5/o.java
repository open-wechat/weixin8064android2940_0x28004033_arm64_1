package t5;

import android.app.Notification;

/* loaded from: classes11.dex */
public final class o {

    /* renamed from: a, reason: collision with root package name */
    public final int f361507a;

    /* renamed from: b, reason: collision with root package name */
    public final int f361508b;

    /* renamed from: c, reason: collision with root package name */
    public final Notification f361509c;

    public o(int i16, Notification notification, int i17) {
        this.f361507a = i16;
        this.f361509c = notification;
        this.f361508b = i17;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || o.class != obj.getClass()) {
            return false;
        }
        o oVar = (o) obj;
        if (this.f361507a == oVar.f361507a && this.f361508b == oVar.f361508b) {
            return this.f361509c.equals(oVar.f361509c);
        }
        return false;
    }

    public int hashCode() {
        return (((this.f361507a * 31) + this.f361508b) * 31) + this.f361509c.hashCode();
    }

    public String toString() {
        return "ForegroundInfo{mNotificationId=" + this.f361507a + ", mForegroundServiceType=" + this.f361508b + ", mNotification=" + this.f361509c + '}';
    }
}
