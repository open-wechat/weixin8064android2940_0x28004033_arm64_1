package androidx.recyclerview.widget;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;

/* loaded from: classes14.dex */
public class j1 {

    /* renamed from: b, reason: collision with root package name */
    public int f7783b;

    /* renamed from: c, reason: collision with root package name */
    public int f7784c;

    /* renamed from: d, reason: collision with root package name */
    public int f7785d;

    /* renamed from: e, reason: collision with root package name */
    public int f7786e;

    /* renamed from: f, reason: collision with root package name */
    public int f7787f;

    /* renamed from: g, reason: collision with root package name */
    public int f7788g;

    /* renamed from: i, reason: collision with root package name */
    public int f7790i;

    /* renamed from: k, reason: collision with root package name */
    public boolean f7792k;

    /* renamed from: a, reason: collision with root package name */
    public boolean f7782a = true;

    /* renamed from: h, reason: collision with root package name */
    public int f7789h = 0;

    /* renamed from: j, reason: collision with root package name */
    public List f7791j = null;

    public void a(View view) {
        int iB;
        int size = this.f7791j.size();
        View view2 = null;
        int i16 = Integer.MAX_VALUE;
        for (int i17 = 0; i17 < size; i17++) {
            View view3 = ((h3) this.f7791j.get(i17)).itemView;
            RecyclerView.LayoutParams layoutParams = (RecyclerView.LayoutParams) view3.getLayoutParams();
            if (view3 != view && !layoutParams.d() && (iB = (layoutParams.b() - this.f7785d) * this.f7786e) >= 0 && iB < i16) {
                view2 = view3;
                if (iB == 0) {
                    break;
                } else {
                    i16 = iB;
                }
            }
        }
        if (view2 == null) {
            this.f7785d = -1;
        } else {
            this.f7785d = ((RecyclerView.LayoutParams) view2.getLayoutParams()).b();
        }
    }

    public View b(w2 w2Var) {
        List list = this.f7791j;
        if (list == null) {
            View viewF = w2Var.f(this.f7785d);
            this.f7785d += this.f7786e;
            return viewF;
        }
        int size = list.size();
        for (int i16 = 0; i16 < size; i16++) {
            View view = ((h3) this.f7791j.get(i16)).itemView;
            RecyclerView.LayoutParams layoutParams = (RecyclerView.LayoutParams) view.getLayoutParams();
            if (!layoutParams.d() && this.f7785d == layoutParams.b()) {
                a(view);
                return view;
            }
        }
        return null;
    }
}
