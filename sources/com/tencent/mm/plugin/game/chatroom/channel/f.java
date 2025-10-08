package com.tencent.mm.plugin.game.chatroom.channel;

import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import tw4.t7;

/* loaded from: classes9.dex */
public class f implements t7 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ChatChannelPage f130342a;

    public f(ChatChannelPage chatChannelPage) {
        this.f130342a = chatChannelPage;
    }

    @Override // tw4.t7
    public void a(View view) {
        WeImageView weImageView = (WeImageView) view.findViewById(R.id.f43532oe2);
        if (weImageView != null) {
            weImageView.setIconColor(this.f130342a.f130317d.getResources().getColor(R.color.a9e));
            weImageView.setImageResource(R.raw.icons_filled_game_favour);
        }
    }
}
