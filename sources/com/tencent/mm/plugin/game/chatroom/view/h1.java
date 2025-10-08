package com.tencent.mm.plugin.game.chatroom.view;

import android.view.View;
import com.tencent.mm.plugin.game.autogen.chatroom.ContentBlock;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes9.dex */
public class h1 extends p53.a {

    /* renamed from: e */
    public final /* synthetic */ ContentBlock f130736e;

    /* renamed from: f */
    public final /* synthetic */ i1 f130737f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h1(i1 i1Var, int i16, xp4.l3 l3Var, ContentBlock contentBlock) {
        super(i16, l3Var);
        this.f130737f = i1Var;
        this.f130736e = contentBlock;
    }

    @Override // p53.a
    public void a(View view) {
        i1 i1Var = this.f130737f;
        bu2.y.h(i1Var.f130892d, this.f130736e.jump_info);
        View view2 = i1Var.f130748i;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(8);
        Collections.reverse(arrayList);
        ie0.a.d(view2, arrayList.toArray(), "com/tencent/mm/plugin/game/chatroom/view/ChatRoomVH$RoomGroupVH$3", "onClickImp", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view2.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view2, "com/tencent/mm/plugin/game/chatroom/view/ChatRoomVH$RoomGroupVH$3", "onClickImp", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }
}
