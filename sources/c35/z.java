package c35;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import nt0.s1;
import nt0.w1;

/* loaded from: classes.dex */
public final class z extends rb3.a {

    /* renamed from: d */
    public String f19457d;

    /* renamed from: e */
    public final oh5.g f19458e;

    /* renamed from: f */
    public final oh5.g f19459f;

    /* renamed from: g */
    public final oh5.g f19460g;

    /* renamed from: h */
    public final oh5.g f19461h;

    /* renamed from: i */
    public final oh5.g f19462i;

    /* renamed from: m */
    public final oh5.g f19463m;

    /* renamed from: n */
    public final List f19464n;

    /* renamed from: o */
    public final oh5.g f19465o;

    /* renamed from: p */
    public final oh5.g f19466p;

    /* renamed from: q */
    public final oh5.g f19467q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
        this.f19457d = "";
        this.f19458e = oh5.h.a(new y(this));
        this.f19459f = oh5.h.a(new x(this));
        this.f19460g = oh5.h.a(new w(activity));
        this.f19461h = oh5.h.a(new p(activity));
        this.f19462i = oh5.h.a(q.f19426d);
        this.f19463m = oh5.h.a(new v(this, activity));
        this.f19464n = new ArrayList();
        this.f19465o = oh5.h.a(new r(this, activity));
        this.f19466p = oh5.h.a(new o(this, activity));
        this.f19467q = oh5.h.a(new s(this));
    }

    @Override // rb3.a
    public qb3.f I3() {
        return (qb3.f) ((oh5.n) this.f19467q).getValue();
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public void onCreate(Bundle bundle) {
        String stringExtra = getIntent().getStringExtra("msgQuoteName");
        if (stringExtra == null) {
            stringExtra = "";
        }
        this.f19457d = stringExtra;
        String stringExtra2 = getIntent().getStringExtra("chatroomName");
        if (stringExtra2 == null) {
            stringExtra2 = "";
        }
        List listM = s1.m(stringExtra2);
        String strS = w1.s();
        if (!((LinkedList) listM).contains(this.f19457d) || kotlin.jvm.internal.o.b(this.f19457d, strS)) {
            this.f19457d = "";
        }
        ft4.f fVarD3 = D3();
        if (fVarD3 != null) {
            fVarD3.r(getActivity(), new u(this, stringExtra2));
        }
    }
}
