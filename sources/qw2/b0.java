package qw2;

import android.content.Context;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes8.dex */
public final class b0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f340572d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f340573e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Context f340574f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ v0 f340575g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f340576h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ l1 f340577i;

    public b0(String str, int i16, Context context, v0 v0Var, int i17, l1 l1Var) {
        this.f340572d = str;
        this.f340573e = i16;
        this.f340574f = context;
        this.f340575g = v0Var;
        this.f340576h = i17;
        this.f340577i = l1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        m2.j("MicroMsg.GameLiveAppbrandProcessService", "zbql:exitGameLive from js or menu", null);
        if (((j20.u) bv4.n0.c(j20.u.class)).fa(this.f340572d, this.f340573e).booleanValue()) {
            com.tencent.mm.ui.widget.dialog.i1 i1Var = new com.tencent.mm.ui.widget.dialog.i1(this.f340574f, 1, false);
            Context context = this.f340574f;
            v0 v0Var = this.f340575g;
            String str = this.f340572d;
            int i16 = this.f340576h;
            l1 l1Var = this.f340577i;
            i1Var.O1 = true;
            i1Var.f198461i = new y(context);
            i1Var.f198469q = new z(v0Var, str, context, i16, l1Var);
            i1Var.A = new a0(l1Var);
            i1Var.u();
        }
    }
}
