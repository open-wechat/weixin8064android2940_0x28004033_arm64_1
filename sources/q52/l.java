package q52;

import android.app.Activity;
import com.tencent.mm.ui.widget.dialog.l3;
import wq4.wy0;

/* loaded from: classes2.dex */
public final class l implements l3 {

    /* renamed from: a */
    public final /* synthetic */ o f333228a;

    /* renamed from: b */
    public final /* synthetic */ Activity f333229b;

    /* renamed from: c */
    public final /* synthetic */ wy0 f333230c;

    /* renamed from: d */
    public final /* synthetic */ int f333231d;

    public l(o oVar, Activity activity, wy0 wy0Var, int i16) {
        this.f333228a = oVar;
        this.f333229b = activity;
        this.f333230c = wy0Var;
        this.f333231d = i16;
    }

    @Override // com.tencent.mm.ui.widget.dialog.l3
    public final void a() {
        wy0 firstBtn = this.f333230c;
        kotlin.jvm.internal.o.f(firstBtn, "$firstBtn");
        o.a(this.f333228a, this.f333229b, 4, firstBtn, this.f333231d);
    }
}
