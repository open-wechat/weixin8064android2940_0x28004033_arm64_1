package f94;

import com.tencent.mm.R;
import com.tencent.mm.plugin.ting.widget.TingChatRoomView;
import kotlin.jvm.internal.q;

/* loaded from: classes6.dex */
public final class m extends q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ TingChatRoomView f227554d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m(TingChatRoomView tingChatRoomView) {
        super(0);
        this.f227554d = tingChatRoomView;
    }

    @Override // di5.a
    public Object invoke() {
        return Integer.valueOf(this.f227554d.getContext().getResources().getDimensionPixelSize(R.dimen.c7));
    }
}
