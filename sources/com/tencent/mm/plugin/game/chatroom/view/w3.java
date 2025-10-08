package com.tencent.mm.plugin.game.chatroom.view;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes9.dex */
public class w3 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ int f130929d;

    /* renamed from: e */
    public final /* synthetic */ androidx.recyclerview.widget.h3 f130930e;

    /* renamed from: f */
    public final /* synthetic */ fu2.d f130931f;

    /* renamed from: g */
    public final /* synthetic */ x3 f130932g;

    public w3(x3 x3Var, int i16, androidx.recyclerview.widget.h3 h3Var, fu2.d dVar) {
        this.f130932g = x3Var;
        this.f130929d = i16;
        this.f130930e = h3Var;
        this.f130931f = dVar;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/game/chatroom/view/MyChatRoomListView$MyChatroomAdapter$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        int i16 = this.f130929d;
        fu2.d dVar = this.f130931f;
        androidx.recyclerview.widget.h3 h3Var = this.f130930e;
        x3 x3Var = this.f130932g;
        if (i16 == 4) {
            x3Var.w(true);
            ((w0) h3Var).i(true, dVar.f233651b);
        } else {
            x3Var.w(false);
            ((w0) h3Var).i(false, dVar.f233651b);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/game/chatroom/view/MyChatRoomListView$MyChatroomAdapter$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
