package e35;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;

/* loaded from: classes.dex */
public final class z extends rb3.a {

    /* renamed from: d, reason: collision with root package name */
    public final oh5.g f218355d;

    /* renamed from: e, reason: collision with root package name */
    public final oh5.g f218356e;

    /* renamed from: f, reason: collision with root package name */
    public final oh5.g f218357f;

    /* renamed from: g, reason: collision with root package name */
    public final oh5.g f218358g;

    /* renamed from: h, reason: collision with root package name */
    public final oh5.g f218359h;

    /* renamed from: i, reason: collision with root package name */
    public final oh5.g f218360i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
        this.f218355d = oh5.h.a(new q(this));
        this.f218356e = oh5.h.a(new y(this));
        this.f218357f = oh5.h.a(new x(activity));
        this.f218358g = oh5.h.a(new t(this, activity));
        this.f218359h = oh5.h.a(new r(this));
        this.f218360i = oh5.h.a(new s(this, activity));
    }

    @Override // rb3.a
    public qb3.f I3() {
        return ((Boolean) ((oh5.n) this.f218355d).getValue()).booleanValue() ? (qb3.f) ((oh5.n) this.f218359h).getValue() : (q25.v) ((oh5.n) this.f218360i).getValue();
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public void onCreate(Bundle bundle) {
        String stringExtra = getIntent().getStringExtra("chatroomName");
        if (stringExtra == null) {
            stringExtra = "";
        }
        ft4.f fVarD3 = D3();
        if (fVarD3 != null) {
            fVarD3.l3(getActivity(), new u(this));
        }
        ft4.f fVarD32 = D3();
        if (fVarD32 != null) {
            fVarD32.r(getActivity(), new w(this, stringExtra));
        }
    }
}
