package androidx.recyclerview.widget;

import java.util.ArrayList;

/* loaded from: classes14.dex */
public class x0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ c1 f7969d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f7970e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ f1 f7971f;

    public x0(f1 f1Var, c1 c1Var, int i16) {
        this.f7971f = f1Var;
        this.f7969d = c1Var;
        this.f7970e = i16;
    }

    @Override // java.lang.Runnable
    public void run() {
        f1 f1Var = this.f7971f;
        RecyclerView recyclerView = f1Var.f7734x;
        if (recyclerView == null || !recyclerView.isAttachedToWindow()) {
            return;
        }
        c1 c1Var = this.f7969d;
        if (c1Var.f7678q || c1Var.f7672h.getAdapterPosition() == -1) {
            return;
        }
        k2 itemAnimator = f1Var.f7734x.getItemAnimator();
        if (itemAnimator == null || !itemAnimator.p(null)) {
            ArrayList arrayList = (ArrayList) f1Var.f7732v;
            int size = arrayList.size();
            boolean z16 = false;
            int i16 = 0;
            while (true) {
                if (i16 >= size) {
                    break;
                }
                if (!((c1) arrayList.get(i16)).f7679r) {
                    z16 = true;
                    break;
                }
                i16++;
            }
            if (!z16) {
                f1Var.f7729s.l(c1Var.f7672h, this.f7970e);
                return;
            }
        }
        f1Var.f7734x.post(this);
    }
}
