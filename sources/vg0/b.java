package vg0;

import android.app.Application;
import com.tencent.mm.sdk.platformtools.a3;

/* loaded from: classes6.dex */
public abstract class b {

    /* renamed from: a, reason: collision with root package name */
    public final String f381488a;

    /* renamed from: c, reason: collision with root package name */
    public Application f381490c;

    /* renamed from: d, reason: collision with root package name */
    public Boolean f381491d;

    /* renamed from: e, reason: collision with root package name */
    public final a f381492e = new a();

    /* renamed from: b, reason: collision with root package name */
    public final tg0.a f381489b = new tg0.a();

    public b(String str, Application application) {
        this.f381488a = str;
        this.f381490c = application;
    }

    public boolean a() {
        if (this.f381491d == null) {
            this.f381491d = Boolean.valueOf(b(""));
        }
        return this.f381491d.booleanValue();
    }

    public boolean b(String str) {
        String str2 = this.f381488a;
        if (str2 != null) {
            if (str2.equals(a3.f181961b + str)) {
                return true;
            }
        }
        return false;
    }

    public String toString() {
        String str = this.f381488a;
        return str != null ? str : super.toString();
    }
}
