package xu2;

import android.view.View;
import android.widget.FrameLayout;
import com.tencent.mm.plugin.game.chatroom.view.ChatRoomListView;

/* loaded from: classes9.dex */
public final class c implements q5.a {

    /* renamed from: a, reason: collision with root package name */
    public final FrameLayout f427682a;

    /* renamed from: b, reason: collision with root package name */
    public final ChatRoomListView f427683b;

    public c(FrameLayout frameLayout, ChatRoomListView chatRoomListView) {
        this.f427682a = frameLayout;
        this.f427683b = chatRoomListView;
    }

    @Override // q5.a
    public View h() {
        return this.f427682a;
    }
}
