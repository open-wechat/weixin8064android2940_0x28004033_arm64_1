package rg;

/* loaded from: classes3.dex */
public final class e0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ f0 f345265d;

    /* renamed from: e */
    public final /* synthetic */ String f345266e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e0(f0 f0Var, String str) {
        super(0);
        this.f345265d = f0Var;
        this.f345266e = str;
    }

    @Override // di5.a
    public Object invoke() throws Exception {
        try {
            this.f345265d.f345274d.run();
            return oh5.f0.f319900a;
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.n("Matrix.battery.ChoreographerTracker", e16, "run err: " + e16.getMessage(), new Object[0]);
            zn.a.a(1, "errTrackChoreographer", e16, null, "errAction", "run", this.f345266e, e16.getMessage());
            throw e16;
        }
    }
}
