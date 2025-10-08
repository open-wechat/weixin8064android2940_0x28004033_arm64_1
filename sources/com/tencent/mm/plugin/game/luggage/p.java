package com.tencent.mm.plugin.game.luggage;

import android.content.Context;
import android.os.Parcelable;
import com.tencent.mm.pluginsdk.model.t3;
import com.tencent.mm.sdk.platformtools.z9;

/* loaded from: classes6.dex */
public abstract class p {
    public static boolean a(Parcelable parcelable, Class cls, com.tencent.mm.ipcinvoker.r rVar) {
        return com.tencent.mm.ipcinvoker.d0.e(t3.a() ? z9.f182649a : z9.f182651c, parcelable, cls, rVar, null);
    }

    public static boolean b(Context context) {
        return t3.a() ? com.tencent.mm.plugin.game.commlib.util.i.d(context, "com.tencent.mm.plugin.game.ui.chat_tab.GameChatTabUI") || com.tencent.mm.plugin.game.commlib.util.i.d(context, "com.tencent.mm.plugin.game.ui.chat_tab.MMGameWebTabUI") || com.tencent.mm.plugin.game.commlib.util.i.d(context, "com.tencent.mm.plugin.game.ui.chat_tab.ChatRoomTabUI") : com.tencent.mm.plugin.game.commlib.util.i.d(context, "com.tencent.mm.plugin.game.ui.chat_tab.GameChatTabUI") || com.tencent.mm.plugin.game.commlib.util.i.d(context, "com.tencent.mm.plugin.game.ui.chat_tab.GameWebTabUI") || com.tencent.mm.plugin.game.commlib.util.i.d(context, "com.tencent.mm.plugin.game.ui.chat_tab.ChatRoomTabUI");
    }
}
