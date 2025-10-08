package ba1;

import android.view.View;
import com.tencent.mm.ui.widget.dialog.i1;

/* loaded from: classes6.dex */
public class e implements f {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ i1 f13718a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ f f13719b;

    public e(i1 i1Var, f fVar) {
        this.f13718a = i1Var;
        this.f13719b = fVar;
    }

    @Override // ba1.f
    public void a(View view, int i16) {
        i1 i1Var = this.f13718a;
        if (i1Var.i()) {
            i1Var.t();
        }
        this.f13719b.a(view, i16);
    }
}
