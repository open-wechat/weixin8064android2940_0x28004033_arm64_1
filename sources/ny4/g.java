package ny4;

import android.view.LayoutInflater;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import c75.r;
import c75.s0;
import com.tencent.mm.R;
import com.tencent.mm.ui.chatting.adapter.k;
import com.tencent.mm.ui.chatting.viewitems.a0;
import com.tencent.mm.ui.chatting.viewitems.g0;
import com.tencent.mm.ui.chatting.viewitems.nt;
import com.tencent.mm.ui.chatting.viewitems.ot;
import com.tencent.mm.view.recyclerview.WxRecyclerAdapter;
import kotlin.jvm.internal.o;
import oh5.n;

/* loaded from: classes7.dex */
public final class g extends r {

    /* renamed from: e, reason: collision with root package name */
    public final int f315506e;

    /* renamed from: f, reason: collision with root package name */
    public final nx4.c f315507f;

    /* renamed from: g, reason: collision with root package name */
    public final oh5.g f315508g;

    /* renamed from: h, reason: collision with root package name */
    public k f315509h;

    /* renamed from: i, reason: collision with root package name */
    public final int f315510i;

    /* renamed from: m, reason: collision with root package name */
    public final int f315511m;

    /* renamed from: n, reason: collision with root package name */
    public final View.OnLayoutChangeListener f315512n;

    public g(int i16, nx4.c context) {
        o.g(context, "context");
        this.f315506e = i16;
        this.f315507f = context;
        this.f315508g = oh5.h.a(new e(this));
        this.f315510i = context.q().getDimensionPixelSize(R.dimen.j_);
        this.f315511m = context.q().getDimensionPixelSize(R.dimen.f36688hq);
        this.f315512n = new f(this);
    }

    @Override // c75.r
    public View c(RecyclerView recyclerView) throws IllegalAccessException, InstantiationException {
        o.g(recyclerView, "recyclerView");
        a0 a0VarA = ((nt) ot.a(this.f315507f)).a(this.f315506e);
        View viewB = a0VarA.B((LayoutInflater) ((n) this.f315508g).getValue(), null);
        viewB.setTag(R.id.ecm, a0VarA);
        return viewB;
    }

    @Override // c75.r
    public s0 d(RecyclerView recyclerView, View convertView) {
        o.g(recyclerView, "recyclerView");
        o.g(convertView, "convertView");
        Object tag = convertView.getTag(R.id.ecm);
        o.e(tag, "null cannot be cast to non-null type com.tencent.mm.ui.chatting.viewitems.ChattingItem");
        Object tag2 = convertView.getTag();
        o.e(tag2, "null cannot be cast to non-null type com.tencent.mm.ui.chatting.viewitems.ChattingItem.BaseViewHolder");
        ((g0) tag2).setChattingItem((a0) tag);
        return new s0(convertView);
    }

    @Override // c75.r
    public boolean f() {
        return this.f20429d;
    }

    @Override // c75.r
    public void g(RecyclerView recyclerView, WxRecyclerAdapter adapter) {
        o.g(recyclerView, "recyclerView");
        o.g(adapter, "adapter");
        super.g(recyclerView, adapter);
        this.f315509h = adapter instanceof k ? (k) adapter : null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:250:0x08b4, code lost:
    
        r0 = r50.f315509h;
     */
    /* JADX WARN: Code restructure failed: missing block: B:251:0x08b6, code lost:
    
        if (r0 == null) goto L255;
     */
    /* JADX WARN: Code restructure failed: missing block: B:252:0x08b8, code lost:
    
        r0 = r0.N;
     */
    /* JADX WARN: Code restructure failed: missing block: B:253:0x08ba, code lost:
    
        if (r0 == null) goto L255;
     */
    /* JADX WARN: Code restructure failed: missing block: B:254:0x08bc, code lost:
    
        r0 = (java.lang.ref.WeakReference) ((java.util.HashMap) r0).remove(java.lang.Long.valueOf(r5));
     */
    /* JADX WARN: Code restructure failed: missing block: B:255:0x08c8, code lost:
    
        r0 = r50.f315509h;
     */
    /* JADX WARN: Code restructure failed: missing block: B:256:0x08ca, code lost:
    
        if (r0 == null) goto L263;
     */
    /* JADX WARN: Code restructure failed: missing block: B:257:0x08cc, code lost:
    
        r0 = r0.P;
     */
    /* JADX WARN: Code restructure failed: missing block: B:258:0x08ce, code lost:
    
        if (r0 == null) goto L263;
     */
    /* JADX WARN: Code restructure failed: missing block: B:259:0x08d0, code lost:
    
        r0 = (java.lang.Integer) ((java.util.HashMap) r0).remove(java.lang.Long.valueOf(r5));
     */
    /* JADX WARN: Removed duplicated region for block: B:208:0x07eb  */
    /* JADX WARN: Removed duplicated region for block: B:246:0x0892 A[Catch: all -> 0x0888, RuntimeException -> 0x088a, TryCatch #2 {RuntimeException -> 0x088a, all -> 0x0888, blocks: (B:236:0x087e, B:246:0x0892, B:248:0x08aa, B:250:0x08b4, B:252:0x08b8, B:254:0x08bc, B:255:0x08c8, B:257:0x08cc, B:259:0x08d0), top: B:282:0x087e }] */
    /* JADX WARN: Removed duplicated region for block: B:287:0x08e9 A[EDGE_INSN: B:287:0x08e9->B:263:0x08e9 BREAK  A[LOOP:3: B:234:0x087a->B:290:0x087a], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0395  */
    @Override // c75.r
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void h(c75.s0 r51, c75.c r52, int r53, int r54, boolean r55, java.util.List r56) throws java.lang.Exception {
        /*
            Method dump skipped, instructions count: 2529
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: ny4.g.h(c75.s0, c75.c, int, int, boolean, java.util.List):void");
    }

    @Override // c75.r
    public void j(RecyclerView recyclerView) {
        o.g(recyclerView, "recyclerView");
        super.j(recyclerView);
        this.f315509h = null;
    }

    @Override // c75.r
    public void k(s0 holder) {
        o.g(holder, "holder");
    }

    @Override // c75.r
    public void l(s0 holder) {
        o.g(holder, "holder");
    }

    @Override // c75.r
    public void m(boolean z16) {
    }
}
