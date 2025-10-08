package b92;

import android.widget.TextView;
import wq4.pz3;

/* loaded from: classes14.dex */
public final class c extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ d f13227d;

    /* renamed from: e */
    public final /* synthetic */ pz3 f13228e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(d dVar, pz3 pz3Var) {
        super(0);
        this.f13227d = dVar;
        this.f13228e = pz3Var;
    }

    @Override // di5.a
    public Object invoke() {
        d dVar = this.f13227d;
        TextView textView = dVar.f13260h;
        pz3 pz3Var = this.f13228e;
        textView.setText(String.valueOf(pz3Var.f407823m));
        dVar.f13262j.setText(pz3Var.f407824n);
        return oh5.f0.f319900a;
    }
}
