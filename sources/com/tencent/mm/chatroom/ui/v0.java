package com.tencent.mm.chatroom.ui;

import android.content.Intent;
import android.view.MenuItem;
import com.tencent.mm.R;
import com.tencent.mm.ui.MMFragment;

/* loaded from: classes.dex */
public class v0 implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ChatroomInfoUI f61569d;

    public v0(ChatroomInfoUI chatroomInfoUI) {
        this.f61569d = chatroomInfoUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) throws ClassNotFoundException {
        ChatroomInfoUI chatroomInfoUI = this.f61569d;
        Intent intent = new Intent(chatroomInfoUI, (Class<?>) ChatroomMemberSearchUI.class);
        intent.putExtra("chatroomName", chatroomInfoUI.B);
        intent.putExtra("KEY_NEED_SEAR_HEADER", true);
        intent.putExtra(MMFragment.FLAG_OVERRIDE_ENTER_ANIMATION, R.anim.f34651bx);
        intent.putExtra("MMActivity.OverrideExitAnimation", R.anim.by);
        d05.j0.a(intent, d35.s.class);
        d05.j0.a(intent, d35.j4.class);
        d05.j0.a(intent, d35.l3.class);
        d05.j0.a(intent, e35.k.class);
        d05.j0.a(intent, d35.w2.class);
        d05.j0.a(intent, d35.l2.class);
        d05.j0.a(intent, d35.f3.class);
        d05.j0.a(intent, um.a0.class);
        chatroomInfoUI.startActivityForResult(intent, 5);
        chatroomInfoUI.getClass();
        return false;
    }
}
