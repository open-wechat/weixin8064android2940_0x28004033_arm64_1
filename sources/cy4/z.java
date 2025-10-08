package cy4;

import android.content.Intent;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.feature.forward.ui.PreviewProfileUI;
import com.tencent.mm.storage.d3;
import com.tencent.mm.ui.chatting.component.tb;
import com.tencent.mm.ui.chatting.ia;
import com.tencent.mm.ui.halfscreen.custom.RightInHalfScreen;
import com.tencent.mm.ui.ub;

/* loaded from: classes7.dex */
public final class z extends ia {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
    }

    @Override // com.tencent.mm.ui.chatting.ia
    public void Q3() {
        getActivity().overridePendingTransition(R.anim.f34733ea, R.anim.f34729e6);
    }

    @Override // com.tencent.mm.ui.chatting.ia
    public void R3() {
        getActivity().overridePendingTransition(R.anim.f34727e4, R.anim.f34736ed);
    }

    @Override // com.tencent.mm.ui.chatting.ia
    public boolean V3(tb headerComponent, nx4.c chattingContext) {
        kotlin.jvm.internal.o.g(headerComponent, "headerComponent");
        kotlin.jvm.internal.o.g(chattingContext, "chattingContext");
        String strV = chattingContext.v();
        if (d3.E4(strV)) {
            Intent intent = new Intent();
            intent.putExtra("Chat_User", strV);
            intent.putExtra("RoomInfo_Id", strV);
            intent.putExtra("Is_Chatroom", true);
            intent.putExtra("fromChatting", true);
            j15.c cVar = new j15.c();
            cVar.d(intent);
            cVar.b(RightInHalfScreen.class);
            cVar.f276078a.f276079a = chattingContext.g();
            cVar.e(true);
            cVar.c(false);
            cVar.a(PreviewProfileUI.class.getName());
            cVar.f();
        }
        return true;
    }

    @Override // com.tencent.mm.ui.chatting.ia
    public boolean W3(tb headerComponent, ub optionListener, nx4.c chattingContext) {
        kotlin.jvm.internal.o.g(headerComponent, "headerComponent");
        kotlin.jvm.internal.o.g(optionListener, "optionListener");
        kotlin.jvm.internal.o.g(chattingContext, "chattingContext");
        if (d3.E4(chattingContext.v())) {
            headerComponent.G0(0, R.string.b59, R.raw.actionbar_icon_dark_more, optionListener);
        }
        return true;
    }
}
