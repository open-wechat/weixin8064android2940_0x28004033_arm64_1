package com.tencent.mm.plugin.game.chatroom.view;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import com.tencent.mm.R;
import java.util.LinkedList;
import java.util.List;

/* loaded from: classes9.dex */
public class u extends androidx.recyclerview.widget.c2 {

    /* renamed from: d */
    public final List f130896d = new LinkedList();

    /* renamed from: e */
    public final /* synthetic */ ChatMemberListView f130897e;

    public u(ChatMemberListView chatMemberListView, n nVar) {
        this.f130897e = chatMemberListView;
    }

    @Override // androidx.recyclerview.widget.c2
    public int getItemCount() {
        return ((LinkedList) this.f130896d).size();
    }

    /* JADX WARN: Removed duplicated region for block: B:154:0x02e3  */
    /* JADX WARN: Removed duplicated region for block: B:163:0x031c  */
    /* JADX WARN: Removed duplicated region for block: B:170:0x0342  */
    /* JADX WARN: Removed duplicated region for block: B:177:0x0373  */
    /* JADX WARN: Removed duplicated region for block: B:178:0x0379  */
    @Override // androidx.recyclerview.widget.c2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onBindViewHolder(androidx.recyclerview.widget.h3 r24, int r25) {
        /*
            Method dump skipped, instructions count: 906
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.game.chatroom.view.u.onBindViewHolder(androidx.recyclerview.widget.h3, int):void");
    }

    @Override // androidx.recyclerview.widget.c2
    public androidx.recyclerview.widget.h3 onCreateViewHolder(ViewGroup viewGroup, int i16) {
        return new t(this, LayoutInflater.from(this.f130897e.Y1).inflate(R.layout.bg_, viewGroup, false));
    }
}
