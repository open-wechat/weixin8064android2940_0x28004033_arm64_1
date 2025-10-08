package com.tencent.mm.plugin.game.chatroom.ui;

import android.app.ActivityManager;
import android.graphics.Bitmap;
import android.os.Bundle;
import com.tencent.mm.R;
import kotlin.Metadata;
import org.json.JSONException;
import vv2.f4;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/plugin/game/chatroom/ui/GameChatRoomAffinityUI;", "Lcom/tencent/mm/plugin/game/chatroom/ui/GameChatRoomUI;", "<init>", "()V", "game-chatroom_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes8.dex */
public final class GameChatRoomAffinityUI extends GameChatRoomUI {
    @Override // com.tencent.mm.plugin.game.chatroom.ui.GameChatRoomUI, com.tencent.mm.plugin.game.chatroom.ui.GameChatRoomBaseUI, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) throws JSONException {
        f4 f4Var;
        super.onCreate(bundle);
        Bitmap bitmapA = fv4.a.a(getContext().getResources(), R.raw.game_chat_room_logo, 3.0f);
        vv2.t tVarB = com.tencent.mm.plugin.game.commlib.i.b();
        String string = (tVarB == null || (f4Var = tVarB.f386777e) == null) ? null : f4Var.f386392d;
        if (string == null) {
            string = getContext().getString(R.string.f48048fl4);
            kotlin.jvm.internal.o.f(string, "getString(...)");
        }
        setTaskDescription(new ActivityManager.TaskDescription(string, bitmapA, 0));
    }
}
