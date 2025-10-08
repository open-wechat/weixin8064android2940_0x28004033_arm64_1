package sz1;

import com.tencent.mm.plugin.facedetectaction.ui.FaceActionUI;

/* loaded from: classes13.dex */
public class d implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f359794d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f359795e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ j f359796f;

    public d(j jVar, int i16, String str) {
        this.f359796f = jVar;
        this.f359794d = i16;
        this.f359795e = str;
    }

    @Override // java.lang.Runnable
    public void run() {
        j jVar = this.f359796f;
        FaceActionUI faceActionUI = jVar.f359807a;
        faceActionUI.f94655y = this.f359794d;
        faceActionUI.f94656z = this.f359795e;
        uz1.q qVar = new uz1.q(faceActionUI, faceActionUI.B);
        faceActionUI.A = qVar;
        qVar.f377057y = faceActionUI.f94646p;
        qVar.f377058z = faceActionUI.f94643m;
        qVar.A = faceActionUI.f94642i;
        qVar.f377051s = faceActionUI.f94655y;
        qVar.f377052t = faceActionUI.f94656z;
        qVar.D = faceActionUI.f94648r;
        qVar.C = faceActionUI.f94645o;
        qVar.f(faceActionUI.f94644n);
        faceActionUI.A.g();
        jVar.f359807a.N6();
        jVar.f359807a.E++;
    }
}
