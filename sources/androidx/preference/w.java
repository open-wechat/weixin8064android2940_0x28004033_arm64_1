package androidx.preference;

import android.text.TextUtils;
import com.tencent.mm.plugin.appbrand.jsapi.u5;

/* loaded from: classes12.dex */
public class w {

    /* renamed from: a, reason: collision with root package name */
    public int f7519a;

    /* renamed from: b, reason: collision with root package name */
    public int f7520b;

    /* renamed from: c, reason: collision with root package name */
    public String f7521c;

    public w(w wVar) {
        this.f7519a = wVar.f7519a;
        this.f7520b = wVar.f7520b;
        this.f7521c = wVar.f7521c;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof w)) {
            return false;
        }
        w wVar = (w) obj;
        return this.f7519a == wVar.f7519a && this.f7520b == wVar.f7520b && TextUtils.equals(this.f7521c, wVar.f7521c);
    }

    public int hashCode() {
        return ((((u5.CTRL_INDEX + this.f7519a) * 31) + this.f7520b) * 31) + this.f7521c.hashCode();
    }
}
