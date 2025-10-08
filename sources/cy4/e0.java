package cy4;

import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.ui.chatting.ChattingUI;
import com.tencent.mm.ui.chatting.ChattingUIFragment;
import com.tencent.mm.ui.y9;

/* loaded from: classes7.dex */
public final class e0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ AppCompatActivity f206859d;

    /* renamed from: e */
    public final /* synthetic */ g0 f206860e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e0(AppCompatActivity appCompatActivity, g0 g0Var) {
        super(0);
        this.f206859d = appCompatActivity;
        this.f206860e = g0Var;
    }

    @Override // di5.a
    public Object invoke() {
        ChattingUIFragment chattingUIFragment;
        y9 controller;
        AppCompatActivity appCompatActivity = this.f206859d;
        ChattingUI chattingUI = appCompatActivity instanceof ChattingUI ? (ChattingUI) appCompatActivity : null;
        if (chattingUI != null && (chattingUIFragment = chattingUI.f186631i) != null && (controller = chattingUIFragment.getController()) != null) {
            controller.s0(this.f206860e.getResources().getDimensionPixelSize(R.dimen.f5), true);
        }
        return null;
    }
}
