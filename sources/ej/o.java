package ej;

import android.content.Context;
import android.content.Intent;

/* loaded from: classes6.dex */
public final class o {

    /* renamed from: a, reason: collision with root package name */
    public final n f221738a;

    /* renamed from: b, reason: collision with root package name */
    public final Intent f221739b;

    /* renamed from: c, reason: collision with root package name */
    public final Context f221740c;

    public o(n launchAppShowType, Intent intent, Context context) {
        kotlin.jvm.internal.o.g(launchAppShowType, "launchAppShowType");
        this.f221738a = launchAppShowType;
        this.f221739b = intent;
        this.f221740c = context;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof o)) {
            return false;
        }
        o oVar = (o) obj;
        return this.f221738a == oVar.f221738a && kotlin.jvm.internal.o.b(this.f221739b, oVar.f221739b) && kotlin.jvm.internal.o.b(this.f221740c, oVar.f221740c);
    }

    public int hashCode() {
        int iHashCode = this.f221738a.hashCode() * 31;
        Intent intent = this.f221739b;
        int iHashCode2 = (iHashCode + (intent == null ? 0 : intent.hashCode())) * 31;
        Context context = this.f221740c;
        return iHashCode2 + (context != null ? context.hashCode() : 0);
    }

    public String toString() {
        return "MagicAdOpenArgs(launchAppShowType=" + this.f221738a + ", extIntent=" + this.f221739b + ", context=" + this.f221740c + ')';
    }
}
