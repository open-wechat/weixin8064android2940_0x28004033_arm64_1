package y62;

import android.graphics.Rect;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.tencent.mm.view.MMPAGView;

/* loaded from: classes3.dex */
public final class v4 {

    /* renamed from: a, reason: collision with root package name */
    public final FrameLayout f431959a;

    /* renamed from: b, reason: collision with root package name */
    public final FrameLayout f431960b;

    /* renamed from: c, reason: collision with root package name */
    public final MMPAGView f431961c;

    /* renamed from: d, reason: collision with root package name */
    public final TextView f431962d;

    /* renamed from: e, reason: collision with root package name */
    public Rect f431963e;

    /* renamed from: f, reason: collision with root package name */
    public kotlinx.coroutines.q2 f431964f;

    public v4(FrameLayout micLinkScaleLayout, FrameLayout pagAreaLayout, MMPAGView pagView, TextView nickNameTv, Rect rect, kotlinx.coroutines.q2 q2Var) {
        kotlin.jvm.internal.o.g(micLinkScaleLayout, "micLinkScaleLayout");
        kotlin.jvm.internal.o.g(pagAreaLayout, "pagAreaLayout");
        kotlin.jvm.internal.o.g(pagView, "pagView");
        kotlin.jvm.internal.o.g(nickNameTv, "nickNameTv");
        this.f431959a = micLinkScaleLayout;
        this.f431960b = pagAreaLayout;
        this.f431961c = pagView;
        this.f431962d = nickNameTv;
        this.f431963e = rect;
        this.f431964f = q2Var;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof v4)) {
            return false;
        }
        v4 v4Var = (v4) obj;
        return kotlin.jvm.internal.o.b(this.f431959a, v4Var.f431959a) && kotlin.jvm.internal.o.b(this.f431960b, v4Var.f431960b) && kotlin.jvm.internal.o.b(this.f431961c, v4Var.f431961c) && kotlin.jvm.internal.o.b(this.f431962d, v4Var.f431962d) && kotlin.jvm.internal.o.b(this.f431963e, v4Var.f431963e) && kotlin.jvm.internal.o.b(this.f431964f, v4Var.f431964f);
    }

    public int hashCode() {
        int iHashCode = ((((((this.f431959a.hashCode() * 31) + this.f431960b.hashCode()) * 31) + this.f431961c.hashCode()) * 31) + this.f431962d.hashCode()) * 31;
        Rect rect = this.f431963e;
        int iHashCode2 = (iHashCode + (rect == null ? 0 : rect.hashCode())) * 31;
        kotlinx.coroutines.q2 q2Var = this.f431964f;
        return iHashCode2 + (q2Var != null ? q2Var.hashCode() : 0);
    }

    public String toString() {
        return "AllWidget(micLinkScaleLayout=" + this.f431959a + ", pagAreaLayout=" + this.f431960b + ", pagView=" + this.f431961c + ", nickNameTv=" + this.f431962d + ", rect=" + this.f431963e + ", executeJob=" + this.f431964f + ')';
    }
}
