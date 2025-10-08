package rg2;

import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.view.recyclerview.WxRecyclerAdapter;
import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class r2 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f345804d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ t2 f345805e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f345806f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f345807g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ RecyclerView f345808h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ WxRecyclerAdapter f345809i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r2(t2 t2Var, int i16, int i17, RecyclerView recyclerView, WxRecyclerAdapter wxRecyclerAdapter, Continuation continuation) {
        super(2, continuation);
        this.f345805e = t2Var;
        this.f345806f = i16;
        this.f345807g = i17;
        this.f345808h = recyclerView;
        this.f345809i = wxRecyclerAdapter;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new r2(this.f345805e, this.f345806f, this.f345807g, this.f345808h, this.f345809i, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((r2) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x0101  */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r19) {
        /*
            Method dump skipped, instructions count: 288
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: rg2.r2.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
