package od2;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;
import com.tencent.mm.ui.ad;
import java.util.LinkedList;

/* loaded from: classes.dex */
public final class t0 extends androidx.recyclerview.widget.c2 {

    /* renamed from: d, reason: collision with root package name */
    public final Context f318558d;

    /* renamed from: e, reason: collision with root package name */
    public final String f318559e;

    /* renamed from: f, reason: collision with root package name */
    public LinkedList f318560f;

    /* renamed from: g, reason: collision with root package name */
    public final oh5.g f318561g;

    /* renamed from: h, reason: collision with root package name */
    public final oh5.g f318562h;

    /* renamed from: i, reason: collision with root package name */
    public final oh5.g f318563i;

    /* renamed from: m, reason: collision with root package name */
    public final oh5.g f318564m;

    /* renamed from: n, reason: collision with root package name */
    public final oh5.g f318565n;

    /* renamed from: o, reason: collision with root package name */
    public yk2.a f318566o;

    /* renamed from: p, reason: collision with root package name */
    public View.OnClickListener f318567p;

    /* renamed from: q, reason: collision with root package name */
    public di5.q f318568q;

    public t0(Context context) {
        kotlin.jvm.internal.o.g(context, "context");
        this.f318558d = context;
        this.f318559e = "FinderLiveAnchorPromoteInfoAdapter";
        this.f318561g = oh5.h.a(q0.f318473d);
        oh5.h.a(r0.f318512d);
        this.f318562h = oh5.h.a(p0.f318453d);
        this.f318563i = oh5.h.a(o0.f318417d);
        this.f318564m = oh5.h.a(n0.f318393d);
        this.f318565n = oh5.h.a(s0.f318524d);
    }

    @Override // androidx.recyclerview.widget.c2
    public int getItemCount() {
        LinkedList linkedList = this.f318560f;
        if (linkedList != null) {
            return linkedList.size();
        }
        return 0;
    }

    @Override // androidx.recyclerview.widget.c2
    public void onAttachedToRecyclerView(RecyclerView recyclerView) {
        kotlin.jvm.internal.o.g(recyclerView, "recyclerView");
        super.onAttachedToRecyclerView(recyclerView);
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x0350  */
    /* JADX WARN: Removed duplicated region for block: B:101:0x0352  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x03cc  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x03e5  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x03eb  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x03fb  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x0401  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x0418  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x0424  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x0431  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x0480  */
    /* JADX WARN: Removed duplicated region for block: B:160:0x0487  */
    /* JADX WARN: Removed duplicated region for block: B:163:0x0490  */
    /* JADX WARN: Removed duplicated region for block: B:164:0x0495  */
    /* JADX WARN: Removed duplicated region for block: B:167:0x04a6  */
    /* JADX WARN: Removed duplicated region for block: B:168:0x04ab  */
    /* JADX WARN: Removed duplicated region for block: B:171:0x04c0  */
    /* JADX WARN: Removed duplicated region for block: B:172:0x04c3  */
    /* JADX WARN: Removed duplicated region for block: B:175:0x04db  */
    /* JADX WARN: Removed duplicated region for block: B:177:0x04f6 A[FALL_THROUGH] */
    /* JADX WARN: Removed duplicated region for block: B:199:0x0554  */
    /* JADX WARN: Removed duplicated region for block: B:201:0x0558  */
    /* JADX WARN: Removed duplicated region for block: B:204:0x058c  */
    /* JADX WARN: Removed duplicated region for block: B:241:0x0610  */
    /* JADX WARN: Removed duplicated region for block: B:243:0x0614  */
    /* JADX WARN: Removed duplicated region for block: B:246:0x0662  */
    /* JADX WARN: Removed duplicated region for block: B:309:0x079f  */
    /* JADX WARN: Removed duplicated region for block: B:311:0x07a2  */
    /* JADX WARN: Removed duplicated region for block: B:314:0x07f1  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0343  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x034d  */
    @Override // androidx.recyclerview.widget.c2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onBindViewHolder(androidx.recyclerview.widget.h3 r38, int r39) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 3110
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: od2.t0.onBindViewHolder(androidx.recyclerview.widget.h3, int):void");
    }

    @Override // androidx.recyclerview.widget.c2
    public androidx.recyclerview.widget.h3 onCreateViewHolder(ViewGroup parent, int i16) {
        kotlin.jvm.internal.o.g(parent, "parent");
        View viewInflate = ad.b(parent.getContext()).inflate(R.layout.amt, parent, false);
        kotlin.jvm.internal.o.d(viewInflate);
        return new z(this, viewInflate);
    }

    public final int v() {
        return ((Number) ((oh5.n) this.f318564m).getValue()).intValue();
    }

    public final int w() {
        return ((Number) ((oh5.n) this.f318563i).getValue()).intValue();
    }

    public final int x() {
        return ((Number) ((oh5.n) this.f318562h).getValue()).intValue();
    }

    public final int y() {
        return ((Number) ((oh5.n) this.f318561g).getValue()).intValue();
    }
}
