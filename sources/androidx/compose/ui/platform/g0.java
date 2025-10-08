package androidx.compose.ui.platform;

/* loaded from: classes12.dex */
public final class g0 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ x f6245d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g0(x xVar) {
        super(1);
        this.f6245d = xVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        y3 it = (y3) obj;
        kotlin.jvm.internal.o.g(it, "it");
        x xVar = this.f6245d;
        xVar.getClass();
        if (it.isValid()) {
            xVar.f6480e.getSnapshotObserver().a(it, xVar.C, new f0(it, xVar));
        }
        return oh5.f0.f319900a;
    }
}
