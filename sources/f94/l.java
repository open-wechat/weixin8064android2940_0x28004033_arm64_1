package f94;

import com.tencent.mm.R;
import com.tencent.mm.plugin.ting.widget.TingChatRoomView;
import kotlin.jvm.internal.q;

/* loaded from: classes6.dex */
public final class l extends q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ TingChatRoomView f227553d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(TingChatRoomView tingChatRoomView) {
        super(0);
        this.f227553d = tingChatRoomView;
    }

    @Override // di5.a
    public Object invoke() {
        return Integer.valueOf(this.f227553d.getContext().getResources().getDimensionPixelSize(R.dimen.bl));
    }
}
