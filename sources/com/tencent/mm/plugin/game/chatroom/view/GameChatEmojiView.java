package com.tencent.mm.plugin.game.chatroom.view;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.FrameLayout;
import com.tencent.mm.pluginsdk.ui.emoji.RTChattingEmojiView;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\u0018\u00002\u00020\u0001B#\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u00a2\u0006\u0004\b\b\u0010\tB\u001d\b\u0016\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u00a2\u0006\u0004\b\b\u0010\n\u00a8\u0006\u000b"}, d2 = {"Lcom/tencent/mm/plugin/game/chatroom/view/GameChatEmojiView;", "Lcom/tencent/mm/pluginsdk/ui/emoji/RTChattingEmojiView;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "game-chatroom_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes7.dex */
public final class GameChatEmojiView extends RTChattingEmojiView {
    public GameChatEmojiView(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        a();
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
        layoutParams.gravity = 3;
        addView(this.f180397m, layoutParams);
    }

    public GameChatEmojiView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }
}
