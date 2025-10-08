package com.tencent.mm.plugin.game.chatroom.view;

import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.view.MotionEvent;
import android.view.View;
import android.widget.ImageView;
import com.tencent.mm.R;
import com.tencent.mm.ui.gk;
import java.util.ArrayList;

/* loaded from: classes9.dex */
public class z1 implements View.OnTouchListener {

    /* renamed from: d */
    public final /* synthetic */ GameChatCommentFooter f130963d;

    public z1(GameChatCommentFooter gameChatCommentFooter) {
        this.f130963d = gameChatCommentFooter;
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) throws Resources.NotFoundException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        arrayList.add(motionEvent);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/game/chatroom/view/GameChatCommentFooter$16", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z", this, array);
        int i16 = GameChatCommentFooter.N;
        GameChatCommentFooter gameChatCommentFooter = this.f130963d;
        gameChatCommentFooter.h(false);
        gameChatCommentFooter.f130548y = true;
        ImageView imageView = gameChatCommentFooter.f130538o;
        Drawable drawable = gameChatCommentFooter.getResources().getDrawable(R.raw.icons_filled_sticker);
        gk.f(drawable, -1);
        imageView.setImageDrawable(drawable);
        gameChatCommentFooter.f130543t = 0;
        ie0.a.i(false, this, "com/tencent/mm/plugin/game/chatroom/view/GameChatCommentFooter$16", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z");
        return false;
    }
}
