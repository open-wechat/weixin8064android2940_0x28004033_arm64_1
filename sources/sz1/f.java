package sz1;

import android.os.Bundle;
import com.tencent.mm.plugin.facedetectaction.ui.FaceActionUI;
import com.tencent.mm.sdk.platformtools.m2;
import wq4.j63;

/* loaded from: classes13.dex */
public class f implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ j63 f359798d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ j f359799e;

    public f(j jVar, j63 j63Var) {
        this.f359799e = jVar;
        this.f359798d = j63Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        j jVar = this.f359799e;
        jVar.f359807a.f94649s.clearAnimation();
        FaceActionUI faceActionUI = jVar.f359807a;
        faceActionUI.f94638e.setVisibility(8);
        faceActionUI.f94649s.clearAnimation();
        faceActionUI.f94639f.setVisibility(8);
        faceActionUI.f94645o.setVisibility(0);
        faceActionUI.f94640g.setVisibility(0);
        faceActionUI.f94650t.setScaleX(0.0f);
        faceActionUI.f94650t.setScaleY(0.0f);
        faceActionUI.f94650t.animate().scaleX(1.0f).scaleY(1.0f).setDuration(800L);
        FaceActionUI faceActionUI2 = jVar.f359807a;
        j63 j63Var = this.f359798d;
        String str = j63Var.f402119h;
        faceActionUI2.I = str;
        String str2 = j63Var.f402117f;
        faceActionUI2.getClass();
        m2.j("MicroMsg.FaceActionUI", "callbackDetectSuccess\uff08\uff09", null);
        Bundle bundle = new Bundle();
        bundle.putString("token", str2);
        bundle.putString("serial_id", str);
        faceActionUI2.H = 0;
        faceActionUI2.L6("ok", 0, bundle, Boolean.valueOf(faceActionUI2.f94654x));
    }
}
