package com.tencent.mm.plugin.game.chatroom.view;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.game.autogen.chatroom.MyChatroomInfo;

/* loaded from: classes9.dex */
public class b0 extends androidx.recyclerview.widget.h3 {

    /* renamed from: d */
    public final TextView f130627d;

    /* renamed from: e */
    public final ImageView f130628e;

    /* renamed from: f */
    public final View f130629f;

    /* renamed from: g */
    public final TextView f130630g;

    /* renamed from: h */
    public int f130631h;

    /* renamed from: i */
    public MyChatroomInfo f130632i;

    /* renamed from: m */
    public final /* synthetic */ ChatRoomListCard f130633m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b0(ChatRoomListCard chatRoomListCard, View view) {
        super(view);
        this.f130633m = chatRoomListCard;
        this.f130627d = (TextView) view.findViewById(R.id.bg3);
        this.f130628e = (ImageView) view.findViewById(R.id.bg0);
        this.f130629f = view.findViewById(R.id.osw);
        this.f130630g = (TextView) view.findViewById(R.id.bfx);
        view.setOnClickListener(new a0(this, chatRoomListCard));
    }
}
