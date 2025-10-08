package m72;

import android.graphics.Rect;
import android.widget.FrameLayout;
import com.tencent.mm.view.MMPAGView;
import kotlin.jvm.internal.i;
import kotlin.jvm.internal.o;

/* loaded from: classes3.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public final FrameLayout f303000a;

    /* renamed from: b, reason: collision with root package name */
    public final MMPAGView f303001b;

    /* renamed from: c, reason: collision with root package name */
    public Rect f303002c;

    /* renamed from: d, reason: collision with root package name */
    public String f303003d;

    public a(FrameLayout pagAreaLayout, MMPAGView pagView, Rect rect, String runningPagUrl, int i16, i iVar) {
        runningPagUrl = (i16 & 8) != 0 ? "" : runningPagUrl;
        o.g(pagAreaLayout, "pagAreaLayout");
        o.g(pagView, "pagView");
        o.g(runningPagUrl, "runningPagUrl");
        this.f303000a = pagAreaLayout;
        this.f303001b = pagView;
        this.f303002c = rect;
        this.f303003d = runningPagUrl;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return o.b(this.f303000a, aVar.f303000a) && o.b(this.f303001b, aVar.f303001b) && o.b(this.f303002c, aVar.f303002c) && o.b(this.f303003d, aVar.f303003d);
    }

    public int hashCode() {
        int iHashCode = ((this.f303000a.hashCode() * 31) + this.f303001b.hashCode()) * 31;
        Rect rect = this.f303002c;
        return ((iHashCode + (rect == null ? 0 : rect.hashCode())) * 31) + this.f303003d.hashCode();
    }

    public String toString() {
        return "AllWidget(pagAreaLayout=" + this.f303000a + ", pagView=" + this.f303001b + ", rect=" + this.f303002c + ", runningPagUrl=" + this.f303003d + ')';
    }
}
