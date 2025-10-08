package g10;

import android.content.Intent;
import com.tencent.mm.sdk.platformtools.f2;
import java.util.List;
import ph5.p0;
import x25.l0;

/* loaded from: classes7.dex */
public final class a0 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ b0 f234916d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a0(b0 b0Var) {
        super(1);
        this.f234916d = b0Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        int i16;
        l0 state = (l0) obj;
        kotlin.jvm.internal.o.g(state, "state");
        y25.d dVar = (y25.d) state.a(y25.d.class);
        if (dVar != null && (i16 = dVar.f428834d) == -1) {
            List<String> list = dVar.f428832b;
            b0 b0Var = this.f234916d;
            if (list != null) {
                for (String str : list) {
                    ft4.f fVarD3 = b0Var.D3();
                    if (fVarD3 != null) {
                        fVarD3.v(new y25.a(str));
                    }
                }
            }
            ft4.f fVarD32 = b0Var.D3();
            if (fVarD32 != null) {
                fVarD32.v(new y25.b(null, null, null, Boolean.valueOf((list != null ? list.size() : 0) > 1), null, false, 55, null));
            }
            Intent intent = new Intent();
            Intent intent2 = b0Var.getActivity().getIntent();
            boolean z16 = intent2 != null && intent2.getBooleanExtra("Select_Send_Card", false);
            p0 p0Var = p0.f327427d;
            if (z16) {
                Intent intentPutExtra = intent.putExtra("received_card_name", f2.a(list == null ? p0Var : list, ","));
                Intent intent3 = b0Var.getActivity().getIntent();
                intentPutExtra.putExtra("be_send_card_name", intent3 != null ? intent3.getStringExtra("Select_Talker_Name") : null);
            }
            if (list == null) {
                list = p0Var;
            }
            intent.putExtra("Select_Conv_User", f2.a(list, ","));
            Intent intent4 = dVar.f428833c;
            if (intent4 != null) {
                intent.putExtras(intent4);
            }
            b0Var.getActivity().setResult(i16, intent);
            b0Var.getActivity().finish();
        }
        return oh5.f0.f319900a;
    }
}
