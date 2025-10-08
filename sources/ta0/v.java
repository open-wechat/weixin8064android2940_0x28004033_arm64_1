package ta0;

import android.view.View;
import oh5.f0;
import wq4.th4;

/* loaded from: classes4.dex */
public final class v extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ w f362796d;

    /* renamed from: e */
    public final /* synthetic */ View f362797e;

    /* renamed from: f */
    public final /* synthetic */ th4 f362798f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v(w wVar, View view, th4 th4Var) {
        super(1);
        this.f362796d = wVar;
        this.f362797e = view;
        this.f362798f = th4Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        if (!((Boolean) obj).booleanValue()) {
            w wVar = this.f362796d;
            wVar.getClass();
            ah0.v.V(new s(this.f362797e, this.f362798f, wVar));
        }
        return f0.f319900a;
    }
}
