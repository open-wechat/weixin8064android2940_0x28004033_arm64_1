package fg;

import com.tencent.magicbrush.MagicBrush;

/* loaded from: classes8.dex */
public final /* synthetic */ class x$$a implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ di5.a f228891d;

    /* renamed from: e */
    public final /* synthetic */ MagicBrush f228892e;

    public /* synthetic */ x$$a(di5.a aVar, MagicBrush magicBrush) {
        this.f228891d = aVar;
        this.f228892e = magicBrush;
    }

    @Override // java.lang.Runnable
    public final void run() {
        di5.a fn6 = this.f228891d;
        MagicBrush this$0 = this.f228892e;
        int i16 = MagicBrush.f30025p;
        kotlin.jvm.internal.o.g(fn6, "$fn");
        kotlin.jvm.internal.o.g(this$0, "this$0");
        g0 g0Var = (g0) fn6.invoke();
        this$0.nativeBindTo(this$0.f30017a, g0Var.f228811a, g0Var.f228812b, g0Var.f228813c);
    }
}
