package da3;

import android.content.Context;
import com.tencent.mm.pluginsdk.model.app.t4;
import wq4.i72;

/* loaded from: classes9.dex */
public final class y1 implements com.tencent.mm.ui.widget.dialog.t1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Context f209548a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ iv0.r f209549b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ i72 f209550c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ t4 f209551d;

    public y1(Context context, iv0.r rVar, i72 i72Var, t4 t4Var) {
        this.f209548a = context;
        this.f209549b = rVar;
        this.f209550c = i72Var;
        this.f209551d = t4Var;
    }

    @Override // com.tencent.mm.ui.widget.dialog.t1
    public final void a(boolean z16, String str) {
        t4 t4Var = this.f209551d;
        try {
            h2.f209469a.c(this.f209548a, this.f209549b, this.f209550c);
            if (t4Var != null) {
                t4Var.a(true, false);
            }
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.n("MusicUIUtil", e16, "launchQQMusic exception", new Object[0]);
            if (t4Var != null) {
                t4Var.a(false, false);
            }
        }
    }
}
