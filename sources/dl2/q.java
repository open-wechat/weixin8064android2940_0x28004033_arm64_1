package dl2;

import android.content.Context;
import com.tencent.mm.R;
import com.tencent.mm.ui.widget.dialog.r3;
import tw4.u7;

/* loaded from: classes.dex */
public final class q extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ r3 f214864d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ di5.l f214865e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Context f214866f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q(r3 r3Var, di5.l lVar, Context context) {
        super(1);
        this.f214864d = r3Var;
        this.f214865e = lVar;
        this.f214866f = context;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        r3 r3Var = this.f214864d;
        if (r3Var != null) {
            r3Var.dismiss();
        }
        di5.l lVar = this.f214865e;
        if (lVar != null) {
            lVar.invoke(Boolean.FALSE);
        }
        u7.makeText(this.f214866f, R.string.eyh, 0).show();
        return oh5.f0.f319900a;
    }
}
