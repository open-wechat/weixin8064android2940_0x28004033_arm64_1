package vl3;

import android.widget.CompoundButton;
import c75.s0;

/* loaded from: classes.dex */
public final class q implements CompoundButton.OnCheckedChangeListener {

    /* renamed from: a */
    public final /* synthetic */ g f384342a;

    /* renamed from: b */
    public final /* synthetic */ s f384343b;

    /* renamed from: c */
    public final /* synthetic */ s0 f384344c;

    /* renamed from: d */
    public final /* synthetic */ int f384345d;

    public q(g gVar, s sVar, s0 s0Var, int i16) {
        this.f384342a = gVar;
        this.f384343b = sVar;
        this.f384344c = s0Var;
        this.f384345d = i16;
    }

    @Override // android.widget.CompoundButton.OnCheckedChangeListener
    public final void onCheckedChanged(CompoundButton compoundButton, boolean z16) {
        kotlin.jvm.internal.o.g(compoundButton, "<anonymous parameter 0>");
        g gVar = this.f384342a;
        gVar.f384329h = z16;
        s sVar = this.f384343b;
        sVar.n(this.f384344c);
        sVar.f384350e.invoke(Integer.valueOf(this.f384345d), gVar);
    }
}
