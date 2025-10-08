package t15;

import android.view.View;
import android.widget.TextView;
import androidx.recyclerview.widget.h3;

/* loaded from: classes3.dex */
public final class c0 extends h3 {

    /* renamed from: d, reason: collision with root package name */
    public final oh5.g f360246d;

    /* renamed from: e, reason: collision with root package name */
    public final oh5.g f360247e;

    /* renamed from: f, reason: collision with root package name */
    public final oh5.g f360248f;

    /* renamed from: g, reason: collision with root package name */
    public final oh5.g f360249g;

    /* renamed from: h, reason: collision with root package name */
    public final oh5.g f360250h;

    /* renamed from: i, reason: collision with root package name */
    public final oh5.g f360251i;

    /* renamed from: m, reason: collision with root package name */
    public final oh5.g f360252m;

    /* renamed from: n, reason: collision with root package name */
    public boolean f360253n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c0(View itemView) {
        super(itemView);
        kotlin.jvm.internal.o.g(itemView, "itemView");
        this.f360246d = oh5.h.a(new b0(itemView));
        this.f360247e = oh5.h.a(new a0(itemView));
        this.f360248f = oh5.h.a(new w(itemView));
        this.f360249g = oh5.h.a(new v(itemView));
        this.f360250h = oh5.h.a(new z(itemView));
        this.f360251i = oh5.h.a(new x(itemView));
        this.f360252m = oh5.h.a(new y(itemView));
        h().setVisibility(8);
        k().setVisibility(8);
        i().setVisibility(8);
        j().setVisibility(8);
        itemView.setOnClickListener(new t(this));
        itemView.setOnLongClickListener(new u(this));
    }

    public final TextView h() {
        Object value = this.f360249g.getValue();
        kotlin.jvm.internal.o.f(value, "getValue(...)");
        return (TextView) value;
    }

    public final TextView i() {
        Object value = this.f360251i.getValue();
        kotlin.jvm.internal.o.f(value, "getValue(...)");
        return (TextView) value;
    }

    public final TextView j() {
        Object value = this.f360252m.getValue();
        kotlin.jvm.internal.o.f(value, "getValue(...)");
        return (TextView) value;
    }

    public final TextView k() {
        Object value = this.f360250h.getValue();
        kotlin.jvm.internal.o.f(value, "getValue(...)");
        return (TextView) value;
    }
}
