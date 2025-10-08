package tb4;

import android.content.Context;
import android.view.ViewGroup;
import com.tencent.mm.R;
import com.tencent.mm.ui.gk;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes13.dex */
public final class q2 extends ki3.a {

    /* renamed from: f, reason: collision with root package name */
    public final ViewGroup f363282f;

    /* renamed from: g, reason: collision with root package name */
    public final oh5.g f363283g;

    /* renamed from: h, reason: collision with root package name */
    public final oh5.g f363284h;

    /* renamed from: i, reason: collision with root package name */
    public boolean f363285i;

    /* renamed from: m, reason: collision with root package name */
    public boolean f363286m;

    /* renamed from: n, reason: collision with root package name */
    public final List f363287n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q2(ViewGroup parent, ui3.z status) {
        super(status, null);
        kotlin.jvm.internal.o.g(parent, "parent");
        kotlin.jvm.internal.o.g(status, "status");
        this.f363282f = parent;
        this.f363283g = oh5.h.a(new o2(this));
        oh5.g gVarA = oh5.h.a(new p2(this));
        this.f363284h = gVarA;
        this.f363285i = true;
        this.f363286m = true;
        this.f363287n = new ArrayList();
        ((WeImageView) ((oh5.n) gVarA).getValue()).setOnClickListener(new m2(this, status));
    }

    public final void A() {
        ((WeImageView) ((oh5.n) this.f363284h).getValue()).setImageDrawable(gk.e((Context) ((oh5.n) this.f363283g).getValue(), R.raw.icons_filled_play, -1));
        this.f363285i = false;
        Iterator it = ((ArrayList) this.f363287n).iterator();
        while (it.hasNext()) {
            ((n2) it.next()).onVideoPause();
        }
    }

    public final void B() {
        ((WeImageView) ((oh5.n) this.f363284h).getValue()).setImageDrawable(gk.e((Context) ((oh5.n) this.f363283g).getValue(), R.raw.icons_filled_pause, -1));
        this.f363285i = true;
        Iterator it = ((ArrayList) this.f363287n).iterator();
        while (it.hasNext()) {
            ((n2) it.next()).onVideoPlay();
        }
    }

    @Override // ki3.r2
    public void onPause() {
        A();
        ui3.z.p(this.f289929d, ui3.y.f373233p1, null, 2, null);
    }

    @Override // ki3.r2
    public void onResume() {
        if (this.f363286m) {
            B();
            ui3.z.p(this.f289929d, ui3.y.f373236q1, null, 2, null);
        }
    }

    @Override // ki3.r2
    public void reset() {
        B();
    }

    public final void z(n2 listener) {
        kotlin.jvm.internal.o.g(listener, "listener");
        ((ArrayList) this.f363287n).add(listener);
    }
}
