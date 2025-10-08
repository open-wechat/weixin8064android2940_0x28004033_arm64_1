package nz4;

import android.content.Intent;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.mvvmbase.BaseMvvmActivity;
import com.tencent.mm.ui.chatting.ChattingUI;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes3.dex */
public final class q0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ s0 f315737d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q0(s0 s0Var) {
        super(0);
        this.f315737d = s0Var;
    }

    @Override // di5.a
    public Object invoke() {
        AppCompatActivity activity = this.f315737d.getActivity();
        kotlin.jvm.internal.o.g(activity, "activity");
        j1 j1Var = (j1) d05.z.f207384a.a(activity).a(j1.class);
        jy4.e eVarI3 = j1Var.I3();
        Long lValueOf = eVarI3 != null ? Long.valueOf(eVarI3.f284735g) : null;
        jy4.e eVarI32 = j1Var.I3();
        String str = eVarI32 != null ? eVarI32.f284736h : null;
        BaseMvvmActivity baseMvvmActivityC3 = j1Var.C3();
        if (baseMvvmActivityC3 != null) {
            Intent intent = new Intent(baseMvvmActivityC3, (Class<?>) ChattingUI.class);
            intent.putExtra("msg_local_id", lValueOf);
            intent.putExtra("finish_direct", true);
            intent.putExtra("show_search_chat_content_result", true);
            intent.putExtra("need_hight_item", true);
            intent.putExtra("Chat_User", str);
            ArrayList arrayList = new ArrayList();
            arrayList.add(intent);
            Collections.reverse(arrayList);
            ie0.a.d(baseMvvmActivityC3, arrayList.toArray(), "com/tencent/mm/ui/chatting/uic/file/FilePageLogicUIC", "doGotoChatting", "()V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            baseMvvmActivityC3.startActivity((Intent) arrayList.get(0));
            ie0.a.f(baseMvvmActivityC3, "com/tencent/mm/ui/chatting/uic/file/FilePageLogicUIC", "doGotoChatting", "()V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        }
        return oh5.f0.f319900a;
    }
}
