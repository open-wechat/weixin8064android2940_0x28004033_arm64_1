package p003if;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes8.dex */
public class n implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f269707d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ f f269708e;

    public n(f fVar, int i16) {
        this.f269708e = fVar;
        this.f269707d = i16;
    }

    @Override // java.lang.Runnable
    public void run() {
        f fVar = this.f269708e;
        String strB = fVar.B();
        String strQ = fVar.q();
        int i16 = this.f269707d;
        m2.j(strB, "*** handler(%s) handleWebViewBackground, type:%d", strQ, Integer.valueOf(i16));
        fVar.S = true;
        o oVar = new o(fVar, i16);
        m2.j(fVar.B(), "handleWebViewBackground, abandonFocus", null);
        fVar.f269671x1.a();
        oVar.run();
    }
}
