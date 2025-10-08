package ai4;

import android.view.View;
import android.widget.TextView;
import com.tencent.mm.R;
import kotlin.jvm.internal.q;
import oh5.f0;
import wq4.u66;

/* loaded from: classes9.dex */
public final class k extends q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ l f3677d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ u66 f3678e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(l lVar, u66 u66Var) {
        super(0);
        this.f3677d = lVar;
        this.f3678e = u66Var;
    }

    @Override // di5.a
    public Object invoke() {
        l lVar = this.f3677d;
        View view = lVar.f3682i;
        if (view != null) {
            TextView textView = (TextView) view.findViewById(R.id.odf);
            u66 u66Var = this.f3678e;
            textView.setText(u66Var.f411377i);
            view.findViewById(R.id.f40426bz2).animate().rotation(90.0f).setDuration(200L).start();
            o oVar = lVar.f3685o;
            if (oVar == null) {
                lVar.f3685o = new o(lVar, u66Var, lVar.f3680g, view);
            } else {
                oVar.f3698e = u66Var;
            }
            lVar.f3683m = true;
            o oVar2 = lVar.f3685o;
            if (oVar2 != null) {
                oVar2.Z0(u66Var);
            }
        }
        return f0.f319900a;
    }
}
