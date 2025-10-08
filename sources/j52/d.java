package j52;

import android.content.Intent;
import android.content.res.Resources;
import android.widget.Button;
import com.tencent.mm.ui.rc;
import com.tencent.neattextview.textview.view.NeatTextView;
import zd2.q6;

/* loaded from: classes.dex */
public final class d implements rc {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ l f276944a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ q6 f276945b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ NeatTextView f276946c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Button f276947d;

    public d(l lVar, q6 q6Var, NeatTextView neatTextView, Button button) {
        this.f276944a = lVar;
        this.f276945b = q6Var;
        this.f276946c = neatTextView;
        this.f276947d = button;
    }

    @Override // com.tencent.mm.ui.rc
    public final void a(int i16, Intent intent) throws Resources.NotFoundException {
        if (i16 == -1) {
            l lVar = this.f276944a;
            lVar.f277079f = false;
            q6 q6Var = this.f276945b;
            q6Var.g(intent);
            Button okBtn = this.f276947d;
            kotlin.jvm.internal.o.f(okBtn, "$okBtn");
            l.B3(lVar, q6Var, this.f276946c, okBtn);
        }
    }
}
