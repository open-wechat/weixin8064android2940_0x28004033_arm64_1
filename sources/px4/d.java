package px4;

import android.app.Activity;
import android.content.Context;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.ui.widget.dialog.r1;
import di5.l;
import kotlin.jvm.internal.o;
import kotlin.jvm.internal.q;
import oh5.f0;

/* loaded from: classes.dex */
public final class d extends q implements l {

    /* renamed from: d */
    public final /* synthetic */ nx4.c f331798d;

    /* renamed from: e */
    public final /* synthetic */ Activity f331799e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(nx4.c cVar, Activity activity) {
        super(1);
        this.f331798d = cVar;
        this.f331799e = activity;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        di5.a doAction = (di5.a) obj;
        o.g(doAction, "doAction");
        Context contextG = this.f331798d.g();
        if (contextG == null) {
            contextG = a3.f181960a;
        }
        r1 r1Var = new r1(contextG);
        r1Var.g(this.f331799e.getString(R.string.nah));
        r1Var.a(true);
        r1Var.m(R.string.o7t);
        r1Var.b(new c(doAction));
        r1Var.o();
        return f0.f319900a;
    }
}
