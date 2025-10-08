package gw;

import android.view.View;
import com.tencent.mm.R;
import kotlin.jvm.internal.o;

/* loaded from: classes3.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public final String f256426a;

    /* renamed from: b, reason: collision with root package name */
    public final View.OnClickListener f256427b;

    /* renamed from: c, reason: collision with root package name */
    public final int f256428c;

    /* renamed from: d, reason: collision with root package name */
    public final int f256429d;

    public a(String name, View.OnClickListener action, int i16, int i17, int i18, kotlin.jvm.internal.i iVar) {
        i16 = (i18 & 4) != 0 ? R.color.f36137vo : i16;
        i17 = (i18 & 8) != 0 ? 33 : i17;
        o.g(name, "name");
        o.g(action, "action");
        this.f256426a = name;
        this.f256427b = action;
        this.f256428c = i16;
        this.f256429d = i17;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return o.b(this.f256426a, aVar.f256426a) && o.b(this.f256427b, aVar.f256427b) && this.f256428c == aVar.f256428c && this.f256429d == aVar.f256429d;
    }

    public int hashCode() {
        return (((((this.f256426a.hashCode() * 31) + this.f256427b.hashCode()) * 31) + Integer.hashCode(this.f256428c)) * 31) + Integer.hashCode(this.f256429d);
    }

    public String toString() {
        return "SpanInfo(name=" + this.f256426a + ", action=" + this.f256427b + ", textColorRes=" + this.f256428c + ", flags=" + this.f256429d + ')';
    }
}
