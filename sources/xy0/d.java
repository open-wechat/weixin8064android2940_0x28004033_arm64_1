package xy0;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.widget.FrameLayout;
import com.tencent.mm.R;

/* loaded from: classes6.dex */
public abstract class d {

    /* renamed from: d, reason: collision with root package name */
    public final Context f428306d;

    /* renamed from: e, reason: collision with root package name */
    public ViewGroup f428307e;

    /* renamed from: f, reason: collision with root package name */
    public ViewGroup f428308f;

    /* renamed from: g, reason: collision with root package name */
    public vy0.a f428309g;

    /* renamed from: h, reason: collision with root package name */
    public boolean f428310h;

    /* renamed from: i, reason: collision with root package name */
    public Animation f428311i;

    /* renamed from: m, reason: collision with root package name */
    public Animation f428312m;

    /* renamed from: n, reason: collision with root package name */
    public final View.OnKeyListener f428313n = new b(this);

    /* renamed from: o, reason: collision with root package name */
    public final View.OnTouchListener f428314o = new c(this);

    public d(Context context) {
        this.f428306d = context;
    }

    public void a() {
        if (c() || this.f428310h) {
            return;
        }
        this.f428311i.setAnimationListener(new a(this));
        this.f428307e.startAnimation(this.f428311i);
        this.f428310h = true;
    }

    public void b() {
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -2, 80);
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(this.f428306d);
        this.f428309g.getClass();
        ViewGroup viewGroup = (ViewGroup) layoutInflaterFrom.inflate(R.layout.bnt, (ViewGroup) null, false);
        this.f428308f = viewGroup;
        viewGroup.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        this.f428309g.getClass();
        ViewGroup viewGroup2 = (ViewGroup) this.f428308f.findViewById(R.id.cgz);
        this.f428307e = viewGroup2;
        viewGroup2.setLayoutParams(layoutParams);
        ViewGroup viewGroup3 = c() ? null : this.f428308f;
        viewGroup3.setFocusable(true);
        viewGroup3.setFocusableInTouchMode(true);
        viewGroup3.setOnKeyListener(this.f428313n);
    }

    public abstract boolean c();
}
