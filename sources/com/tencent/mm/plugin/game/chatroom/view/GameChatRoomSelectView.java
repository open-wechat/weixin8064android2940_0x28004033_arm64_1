package com.tencent.mm.plugin.game.chatroom.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.widget.ImageView;
import android.widget.LinearLayout;
import com.tencent.mm.R;
import com.tencent.mm.plugin.game.autogen.chatroom.MyChatroomInfo;
import java.util.List;

/* loaded from: classes9.dex */
public class GameChatRoomSelectView extends LinearLayout {

    /* renamed from: d */
    public ChatRoomListCard f130582d;

    /* renamed from: e */
    public m3 f130583e;

    public GameChatRoomSelectView(Context context) {
        super(context);
        a();
    }

    public final void a() {
        LayoutInflater.from(getContext()).inflate(R.layout.s1, this);
        ((ImageView) findViewById(R.id.i3b)).setOnClickListener(new l3(this));
        this.f130582d = (ChatRoomListCard) findViewById(R.id.bg1);
    }

    public void setData(List<MyChatroomInfo> list) {
        ChatRoomListCard chatRoomListCard = this.f130582d;
        if (chatRoomListCard != null) {
            chatRoomListCard.setData(list);
        }
    }

    public void setOnCloseListener(m3 m3Var) {
        this.f130583e = m3Var;
    }

    public GameChatRoomSelectView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        a();
    }

    public GameChatRoomSelectView(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        a();
    }
}
