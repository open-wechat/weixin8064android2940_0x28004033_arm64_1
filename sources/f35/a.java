package f35;

import android.content.Intent;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import di5.l;
import ft4.d;
import kotlin.jvm.internal.o;
import kotlin.jvm.internal.q;
import oh5.f0;
import x25.a0;
import x25.l0;

/* loaded from: classes.dex */
public final class a extends q implements l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ b f225777d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(b bVar) {
        super(1);
        this.f225777d = bVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        l0 state = (l0) obj;
        o.g(state, "state");
        d dVar = state.f233567d;
        b bVar = this.f225777d;
        if (dVar != null && (dVar instanceof x25.b)) {
            m2.j("BackUpProcessResultUIC", "onCreate: ClickCancelMenuAction", null);
            bVar.getActivity().setResult(0, bVar.getIntent());
            bVar.getActivity().finish();
        }
        d dVar2 = state.f233567d;
        if (dVar2 != null && (dVar2 instanceof a0)) {
            a0 a0Var = (a0) dVar2;
            m2.j("BackUpProcessResultUIC", "onCreate: SelectConfirmAction  usernameList.size:" + a0Var.f419579b.size(), null);
            Intent intent = new Intent();
            intent.putExtra("Select_Contact", x8.c1(a0Var.f419579b, ","));
            bVar.getActivity().setResult(-1, intent);
            bVar.getActivity().finish();
        }
        return f0.f319900a;
    }
}
