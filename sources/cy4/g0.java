package cy4;

import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.ui.chatting.component.tb;
import com.tencent.mm.ui.chatting.ia;
import com.tencent.mm.ui.ub;

/* loaded from: classes7.dex */
public class g0 extends ia {
    public final oh5.g A;

    /* renamed from: z, reason: collision with root package name */
    public final oh5.g f206865z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g0(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
        this.f206865z = oh5.h.a(new f0(this));
        this.A = oh5.h.a(new e0(activity, this));
    }

    @Override // com.tencent.mm.ui.chatting.ia
    public int M3() {
        return (int) (((Number) ((oh5.n) this.f206865z).getValue()).intValue() * 0.8f);
    }

    @Override // com.tencent.mm.ui.chatting.ia
    public int T3(int i16) {
        return i16;
    }

    @Override // com.tencent.mm.ui.chatting.ia
    public boolean W3(tb headerComponent, ub optionListener, nx4.c chattingContext) {
        kotlin.jvm.internal.o.g(headerComponent, "headerComponent");
        kotlin.jvm.internal.o.g(optionListener, "optionListener");
        kotlin.jvm.internal.o.g(chattingContext, "chattingContext");
        return true;
    }

    @Override // com.tencent.mm.ui.chatting.ia, com.tencent.mm.ui.component.UIComponent, d05.g
    public void onResume() {
        super.onResume();
    }
}
