package jt;

import android.content.res.Resources;
import android.os.SystemClock;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes12.dex */
public final class r0 {

    /* renamed from: a, reason: collision with root package name */
    public final int f284104a;

    /* renamed from: b, reason: collision with root package name */
    public String f284105b;

    /* renamed from: c, reason: collision with root package name */
    public int f284106c;

    /* renamed from: d, reason: collision with root package name */
    public String f284107d;

    public r0(int i16, String str, int i17) {
        this.f284104a = i16;
        this.f284105b = str;
        this.f284106c = i17;
        this.f284107d = "";
        if (str == null) {
            this.f284105b = b(i16);
        }
    }

    public final String a() {
        String str = this.f284105b;
        int i16 = this.f284104a;
        if (str == null) {
            this.f284105b = b(i16);
        }
        String str2 = this.f284105b;
        return str2 == null ? b(i16) : str2;
    }

    public final String b(int i16) throws Resources.NotFoundException {
        if (i16 == 1) {
            String string = a3.f181960a.getResources().getString(R.string.a6p);
            kotlin.jvm.internal.o.f(string, "getString(...)");
            return string;
        }
        if (i16 == 2) {
            String string2 = a3.f181960a.getResources().getString(R.string.a6n);
            kotlin.jvm.internal.o.f(string2, "getString(...)");
            return string2;
        }
        if (i16 == 3) {
            String string3 = a3.f181960a.getResources().getString(R.string.a6o);
            kotlin.jvm.internal.o.f(string3, "getString(...)");
            return string3;
        }
        if (i16 != 4) {
            String string4 = a3.f181960a.getResources().getString(R.string.a6n);
            kotlin.jvm.internal.o.f(string4, "getString(...)");
            return string4;
        }
        String string5 = a3.f181960a.getResources().getString(R.string.a6m);
        kotlin.jvm.internal.o.f(string5, "getString(...)");
        return string5;
    }

    public final String c() {
        int i16 = this.f284104a;
        return i16 != 1 ? i16 != 2 ? i16 != 3 ? i16 != 4 ? "" : "BluetoothAndroid" : "Headphones" : "Receiver" : "Speaker";
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof r0)) {
            return false;
        }
        r0 r0Var = (r0) obj;
        return this.f284104a == r0Var.f284104a && kotlin.jvm.internal.o.b(this.f284105b, r0Var.f284105b);
    }

    public int hashCode() {
        long j16 = this.f284104a;
        boolean z16 = x8.f182599a;
        return (int) (j16 + SystemClock.elapsedRealtime());
    }

    public String toString() {
        return "AudioRouteInfo(deviceType=" + this.f284104a + ", deviceName=" + this.f284105b + ", state=" + this.f284106c + ')';
    }

    public /* synthetic */ r0(int i16, String str, int i17, int i18, kotlin.jvm.internal.i iVar) {
        this((i18 & 1) != 0 ? 1 : i16, (i18 & 2) != 0 ? null : str, (i18 & 4) != 0 ? 3 : i17);
    }
}
