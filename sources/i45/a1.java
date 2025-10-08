package i45;

import android.content.Intent;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.ui.chatting.ChattingUI;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes.dex */
public final class a1 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ b1 f266873d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a1(b1 b1Var) {
        super(1);
        this.f266873d = b1Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        String str;
        x25.l0 state = (x25.l0) obj;
        kotlin.jvm.internal.o.g(state, "state");
        x25.a0 a0Var = (x25.a0) state.a(x25.a0.class);
        if (a0Var != null && (str = (String) ph5.n0.Y(a0Var.f419579b, 0)) != null) {
            b1 b1Var = this.f266873d;
            Intent intent = new Intent(b1Var.getActivity(), (Class<?>) ChattingUI.class);
            intent.addFlags(67108864);
            intent.putExtra("Chat_User", str);
            intent.putExtra("finish_direct", false);
            AppCompatActivity activity = b1Var.getActivity();
            ArrayList arrayList = new ArrayList();
            arrayList.add(intent);
            Collections.reverse(arrayList);
            ie0.a.d(activity, arrayList.toArray(), "com/tencent/mm/ui/uic/SelectDirectChatUIC$onCreate$1", "invoke", "(Lcom/tencent/mm/ui/mvvm/state/SelectContactState;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            activity.startActivity((Intent) arrayList.get(0));
            ie0.a.f(activity, "com/tencent/mm/ui/uic/SelectDirectChatUIC$onCreate$1", "invoke", "(Lcom/tencent/mm/ui/mvvm/state/SelectContactState;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            b1Var.getActivity().finish();
        }
        return oh5.f0.f319900a;
    }
}
