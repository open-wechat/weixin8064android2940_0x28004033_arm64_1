package com.tencent.mm.plugin.game.chatroom.view;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import com.tencent.mm.R;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;

/* loaded from: classes9.dex */
public class z extends androidx.recyclerview.widget.c2 {

    /* renamed from: d */
    public final List f130957d = new LinkedList();

    /* renamed from: e */
    public final List f130958e = new ArrayList();

    /* renamed from: f */
    public final /* synthetic */ ChatRoomListCard f130959f;

    public z(ChatRoomListCard chatRoomListCard) {
        this.f130959f = chatRoomListCard;
    }

    @Override // androidx.recyclerview.widget.c2
    public int getItemCount() {
        return ((LinkedList) this.f130957d).size();
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x0144  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x0199  */
    /* JADX WARN: Removed duplicated region for block: B:113:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0114  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x011c  */
    @Override // androidx.recyclerview.widget.c2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onBindViewHolder(androidx.recyclerview.widget.h3 r21, int r22) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 448
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.game.chatroom.view.z.onBindViewHolder(androidx.recyclerview.widget.h3, int):void");
    }

    @Override // androidx.recyclerview.widget.c2
    public androidx.recyclerview.widget.h3 onCreateViewHolder(ViewGroup viewGroup, int i16) {
        ChatRoomListCard chatRoomListCard = this.f130959f;
        return new b0(chatRoomListCard, LayoutInflater.from(chatRoomListCard.Y1).inflate(R.layout.rw, viewGroup, false));
    }
}
