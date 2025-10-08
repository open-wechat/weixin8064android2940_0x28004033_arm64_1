package th4;

import android.view.View;
import android.widget.TextView;
import com.tencent.mm.R;
import kotlin.jvm.internal.q;
import oh5.f0;
import wq4.ef0;

/* loaded from: classes9.dex */
public final class j extends q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ k f364596d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ef0 f364597e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(k kVar, ef0 ef0Var) {
        super(0);
        this.f364596d = kVar;
        this.f364597e = ef0Var;
    }

    @Override // di5.a
    public Object invoke() {
        k kVar = this.f364596d;
        View view = kVar.f364601i;
        if (view != null) {
            ((TextView) view.findViewById(R.id.odf)).setText(kVar.getContext().getString(R.string.bxu));
            view.findViewById(R.id.f40426bz2).animate().rotation(90.0f).setDuration(200L).start();
            o oVar = kVar.f364604o;
            ef0 ef0Var = this.f364597e;
            if (oVar == null) {
                kVar.f364604o = new o(kVar, ef0Var, kVar.f364599g, view);
            } else {
                kotlin.jvm.internal.o.g(ef0Var, "<set-?>");
                oVar.f364624e = ef0Var;
            }
            kVar.f364602m = true;
            o oVar2 = kVar.f364604o;
            if (oVar2 != null) {
                oVar2.D5(ef0Var);
            }
        }
        return f0.f319900a;
    }
}
