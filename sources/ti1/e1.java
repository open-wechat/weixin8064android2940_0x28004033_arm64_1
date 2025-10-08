package ti1;

/* loaded from: classes7.dex */
public class e1 implements un.b {
    public e1(l1 l1Var) {
    }

    @Override // un.b
    public void a(int i16, Object... objArr) {
        com.tencent.mm.plugin.report.service.g0.INSTANCE.c(i16, objArr);
    }

    @Override // un.b
    public void reportIDKey(long j16, long j17, long j18, boolean z16) {
        com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(j16, j17, j18, z16);
    }
}
