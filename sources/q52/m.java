package q52;

import android.app.Activity;
import com.tencent.mm.ui.widget.dialog.l3;
import wq4.wy0;

/* loaded from: classes2.dex */
public final class m implements l3 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ o f333233a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Activity f333234b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ wy0 f333235c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f333236d;

    public m(o oVar, Activity activity, wy0 wy0Var, int i16) {
        this.f333233a = oVar;
        this.f333234b = activity;
        this.f333235c = wy0Var;
        this.f333236d = i16;
    }

    @Override // com.tencent.mm.ui.widget.dialog.l3
    public final void a() {
        wy0 secondBtn = this.f333235c;
        kotlin.jvm.internal.o.f(secondBtn, "$secondBtn");
        o.a(this.f333233a, this.f333234b, 5, secondBtn, this.f333236d);
    }
}
