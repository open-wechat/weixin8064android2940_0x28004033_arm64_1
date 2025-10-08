package fg2;

import android.view.MotionEvent;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.c2;
import androidx.recyclerview.widget.h3;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes9.dex */
public final class n0 implements c75.z {

    /* renamed from: d, reason: collision with root package name */
    public final RecyclerView f229126d;

    /* renamed from: e, reason: collision with root package name */
    public final boolean f229127e;

    /* renamed from: f, reason: collision with root package name */
    public final di5.l f229128f;

    /* renamed from: g, reason: collision with root package name */
    public final di5.l f229129g;

    /* renamed from: h, reason: collision with root package name */
    public int f229130h;

    /* renamed from: i, reason: collision with root package name */
    public int f229131i;

    /* renamed from: m, reason: collision with root package name */
    public boolean f229132m;

    /* renamed from: n, reason: collision with root package name */
    public boolean f229133n;

    /* renamed from: o, reason: collision with root package name */
    public boolean f229134o;

    /* renamed from: p, reason: collision with root package name */
    public MotionEvent f229135p;

    /* renamed from: q, reason: collision with root package name */
    public final oh5.g f229136q;

    public n0(RecyclerView recyclerView, boolean z16, di5.l invokeOnTouchMoveCallback, di5.l invokeAutoPlayCallback) {
        kotlin.jvm.internal.o.g(recyclerView, "recyclerView");
        kotlin.jvm.internal.o.g(invokeOnTouchMoveCallback, "invokeOnTouchMoveCallback");
        kotlin.jvm.internal.o.g(invokeAutoPlayCallback, "invokeAutoPlayCallback");
        this.f229126d = recyclerView;
        this.f229127e = z16;
        this.f229128f = invokeOnTouchMoveCallback;
        this.f229129g = invokeAutoPlayCallback;
        this.f229130h = -1;
        this.f229136q = oh5.h.a(new k0(this));
    }

    @Override // c75.z
    public boolean f(c2 adapter, View view, int i16, h3 h3Var, MotionEvent event) {
        c75.s0 holder = (c75.s0) h3Var;
        kotlin.jvm.internal.o.g(adapter, "adapter");
        kotlin.jvm.internal.o.g(view, "view");
        kotlin.jvm.internal.o.g(holder, "holder");
        kotlin.jvm.internal.o.g(event, "event");
        m2.j("NearbyLiveItemOnTouchEventAdapter", "ACTION pos:" + i16 + " (" + event.getAction() + ", " + event.getX() + ", " + event.getY() + ')', null);
        this.f229130h = i16;
        int action = event.getAction();
        if (action == 0) {
            m2.j("NearbyLiveItemOnTouchEventAdapter", "ACTION_DOWN pos:" + i16 + " (" + event.getX() + ", " + event.getY() + ')', null);
            this.f229132m = false;
            this.f229131i = 0;
        } else if (action == 1 || action == 3) {
            m2.j("NearbyLiveItemOnTouchEventAdapter", "ACTION_UP pos:" + i16 + " (" + event.getX() + ", " + event.getY() + ')', null);
        }
        return false;
    }
}
