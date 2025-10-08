package com.tencent.mm.plugin.game.chatroom.view;

import android.app.Activity;
import android.text.SpannableStringBuilder;
import android.text.style.ForegroundColorSpan;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.game.autogen.chatroom.Color;
import com.tencent.mm.plugin.game.autogen.chatroom.ContentBlock;
import com.tencent.mm.plugin.game.autogen.chatroom.GetFirstEnterInfoResponse;
import com.tencent.mm.plugin.game.autogen.chatroom.JumpInfo;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.oj;
import java.util.Iterator;

/* loaded from: classes4.dex */
public class f0 implements com.tencent.mm.modelbase.h3 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ChatRoomListView f130699d;

    public f0(ChatRoomListView chatRoomListView) {
        this.f130699d = chatRoomListView;
    }

    @Override // com.tencent.mm.modelbase.h3
    public int callback(int i16, int i17, String str, com.tencent.mm.modelbase.o oVar, com.tencent.mm.modelbase.n1 n1Var) {
        GetFirstEnterInfoResponse getFirstEnterInfoResponse;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChatRoomListView", "showFirstGuidance, errType = %d, errCode = %d", Integer.valueOf(i16), Integer.valueOf(i17));
        ChatRoomListView chatRoomListView = this.f130699d;
        if (!((Activity) chatRoomListView.Y1).isFinishing() && !((Activity) chatRoomListView.Y1).isDestroyed() && i16 == 0 && i17 == 0 && (getFirstEnterInfoResponse = (GetFirstEnterInfoResponse) oVar.f66621b.f66604a) != null) {
            JumpInfo jumpInfo = getFirstEnterInfoResponse.enter_jump_info;
            if (jumpInfo != null) {
                bu2.y.h(chatRoomListView.Y1, jumpInfo);
                chatRoomListView.m1(2);
            } else if (!x8.L0(getFirstEnterInfoResponse.content_list)) {
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                Iterator<ContentBlock> it = getFirstEnterInfoResponse.content_list.iterator();
                int length = 0;
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    ContentBlock next = it.next();
                    if (!x8.K0(next.content)) {
                        Color color = next.color;
                        String str2 = color != null ? oj.C() ? color.dark_color : color.light_color : null;
                        if (str2 == null) {
                            str2 = "";
                        }
                        Integer numL = bu2.y.l(str2);
                        if (numL == null) {
                            numL = Integer.valueOf(chatRoomListView.Y1.getResources().getColor(R.color.FG_2));
                        }
                        spannableStringBuilder.append((CharSequence) next.content);
                        spannableStringBuilder.setSpan(new ForegroundColorSpan(numL.intValue()), length, next.content.length() + length, 33);
                        length = spannableStringBuilder.length();
                    }
                }
                if (spannableStringBuilder.length() == 0) {
                    return 0;
                }
                com.tencent.mm.ui.widget.dialog.o3 o3Var = new com.tencent.mm.ui.widget.dialog.o3(chatRoomListView.getContext(), 2, 0, true);
                o3Var.w(chatRoomListView.getResources().getString(R.string.fkz));
                o3Var.v(1);
                o3Var.F = new g0(chatRoomListView, o3Var);
                View viewInflate = LayoutInflater.from(chatRoomListView.getContext()).inflate(R.layout.f45194bf3, (ViewGroup) null);
                TextView textView = (TextView) viewInflate.findViewById(R.id.bfy);
                ImageView imageView = (ImageView) viewInflate.findViewById(R.id.bfz);
                if (oj.C()) {
                    imageView.setImageResource(R.drawable.big);
                } else {
                    imageView.setImageResource(R.drawable.bii);
                }
                textView.setText(spannableStringBuilder);
                o3Var.j(viewInflate);
                o3Var.A();
                chatRoomListView.m1(1);
            }
        }
        return 0;
    }
}
