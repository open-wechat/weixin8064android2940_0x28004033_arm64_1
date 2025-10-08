package ax4;

import android.content.Intent;
import com.tencent.mm.sdk.platformtools.x8;
import di5.l;
import java.util.List;
import kotlin.jvm.internal.o;
import kotlin.jvm.internal.q;
import oh5.f0;
import x25.a0;
import x25.l0;

/* loaded from: classes3.dex */
public final class a extends q implements l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ b f10278d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(b bVar) {
        super(1);
        this.f10278d = bVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        l0 state = (l0) obj;
        o.g(state, "state");
        a0 a0Var = (a0) state.a(a0.class);
        if (a0Var != null) {
            b bVar = this.f10278d;
            bVar.getClass();
            Intent intent = new Intent();
            List list = a0Var.f419579b;
            String strC1 = x8.c1(list, ",");
            intent.putExtra("Select_Conv_User", strC1);
            if (list.size() == 1) {
                intent.putExtra("KSelectUserChatType", vt0.d.a(strC1));
            }
            bVar.getActivity().setResult(-1, intent);
            bVar.getActivity().finish();
        }
        return f0.f319900a;
    }
}
