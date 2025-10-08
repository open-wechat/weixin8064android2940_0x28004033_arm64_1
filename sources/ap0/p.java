package ap0;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes12.dex */
public final class p extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public static final p f8463d = new p();

    public p() {
        super(2);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        g timbreManager = (g) obj;
        op0.c timbreInfo = (op0.c) obj2;
        kotlin.jvm.internal.o.g(timbreManager, "timbreManager");
        kotlin.jvm.internal.o.g(timbreInfo, "timbreInfo");
        m2.j("TimbrePanelUIC", "applyTimbre: timbreInfo " + timbreInfo, null);
        n nVar = (n) timbreManager.f8441a;
        nVar.getClass();
        return Boolean.valueOf(nVar.f8459a.f(timbreInfo));
    }
}
