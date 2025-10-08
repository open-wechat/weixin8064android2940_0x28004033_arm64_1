package q52;

import android.app.Activity;
import com.tencent.mm.ui.widget.dialog.l3;
import wq4.wy0;

/* loaded from: classes2.dex */
public final class n implements l3 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ o f333239a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Activity f333240b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ wy0 f333241c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f333242d;

    public n(o oVar, Activity activity, wy0 wy0Var, int i16) {
        this.f333239a = oVar;
        this.f333240b = activity;
        this.f333241c = wy0Var;
        this.f333242d = i16;
    }

    @Override // com.tencent.mm.ui.widget.dialog.l3
    public final void a() {
        wy0 firstBtn = this.f333241c;
        kotlin.jvm.internal.o.f(firstBtn, "$firstBtn");
        o.a(this.f333239a, this.f333240b, 6, firstBtn, this.f333242d);
    }
}
