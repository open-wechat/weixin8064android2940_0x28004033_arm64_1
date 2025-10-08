package com.tencent.mm.plugin.game.chatroom.view;

import android.app.Activity;
import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.game.autogen.chatroom.ChatroomJumpDetail;
import com.tencent.mm.plugin.game.autogen.chatroom.Lbs;
import com.tencent.mm.ui.oj;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes9.dex */
public class ChatRoomFooterView extends LinearLayout {

    /* renamed from: d */
    public Context f130480d;

    /* renamed from: e */
    public View f130481e;

    /* renamed from: f */
    public ImageView f130482f;

    /* renamed from: g */
    public TextView f130483g;

    /* renamed from: h */
    public View f130484h;

    /* renamed from: i */
    public ImageView f130485i;

    /* renamed from: m */
    public TextView f130486m;

    /* renamed from: n */
    public View f130487n;

    /* renamed from: o */
    public ImageView f130488o;

    /* renamed from: p */
    public long f130489p;

    /* renamed from: q */
    public long f130490q;

    public ChatRoomFooterView(Context context) {
        super(context);
        b();
    }

    public void a() {
        View view = this.f130487n;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(8);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/game/chatroom/view/ChatRoomFooterView", "hideEmptyView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/game/chatroom/view/ChatRoomFooterView", "hideEmptyView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }

    public final void b() {
        Context context = getContext();
        this.f130480d = context;
        this.f130489p = ((Activity) context).getIntent().getLongExtra("game_report_sourceid", 0L);
        this.f130490q = ((Activity) this.f130480d).getIntent().getLongExtra("game_report_ssid", 0L);
        LayoutInflater.from(this.f130480d).inflate(R.layout.rx, (ViewGroup) this, true);
        this.f130481e = findViewById(R.id.e59);
        this.f130482f = (ImageView) findViewById(R.id.e58);
        this.f130483g = (TextView) findViewById(R.id.e5_);
        this.f130484h = findViewById(R.id.bha);
        this.f130485i = (ImageView) findViewById(R.id.bh_);
        this.f130486m = (TextView) findViewById(R.id.bhb);
        this.f130487n = findViewById(R.id.gbr);
        this.f130488o = (ImageView) findViewById(R.id.dfj);
        if (oj.C()) {
            this.f130488o.setImageResource(R.drawable.bhz);
        } else {
            this.f130488o.setImageResource(R.drawable.bi0);
        }
    }

    public void c(ChatroomJumpDetail chatroomJumpDetail, ChatroomJumpDetail chatroomJumpDetail2) {
        Integer num;
        com.tencent.mm.game.report.f fVar = com.tencent.mm.game.report.g.f64197a;
        if (chatroomJumpDetail != null) {
            View view = this.f130481e;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(0);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/game/chatroom/view/ChatRoomFooterView", "setFooterInfo", "(Lcom/tencent/mm/plugin/game/autogen/chatroom/ChatroomJumpDetail;Lcom/tencent/mm/plugin/game/autogen/chatroom/ChatroomJumpDetail;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/game/chatroom/view/ChatRoomFooterView", "setFooterInfo", "(Lcom/tencent/mm/plugin/game/autogen/chatroom/ChatroomJumpDetail;Lcom/tencent/mm/plugin/game/autogen/chatroom/ChatroomJumpDetail;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            if (chatroomJumpDetail.show_icon != null) {
                this.f130482f.setVisibility(0);
                aw2.y.a().e(this.f130482f, oj.C() ? chatroomJumpDetail.show_icon.dark_icon : chatroomJumpDetail.show_icon.light_icon, null, null);
            } else {
                this.f130482f.setVisibility(8);
            }
            this.f130483g.setText(chatroomJumpDetail.desc);
            this.f130481e.setOnClickListener(new x(this, chatroomJumpDetail));
            num = 0;
            fVar.k(1003L, 1L, 1L, 0L, this.f130490q, this.f130489p, "", "", "");
        } else {
            num = 0;
        }
        if (chatroomJumpDetail2 != null) {
            View view2 = this.f130484h;
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList2.add(num);
            Collections.reverse(arrayList2);
            ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/game/chatroom/view/ChatRoomFooterView", "setFooterInfo", "(Lcom/tencent/mm/plugin/game/autogen/chatroom/ChatroomJumpDetail;Lcom/tencent/mm/plugin/game/autogen/chatroom/ChatroomJumpDetail;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(view2, "com/tencent/mm/plugin/game/chatroom/view/ChatRoomFooterView", "setFooterInfo", "(Lcom/tencent/mm/plugin/game/autogen/chatroom/ChatroomJumpDetail;Lcom/tencent/mm/plugin/game/autogen/chatroom/ChatroomJumpDetail;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            if (chatroomJumpDetail2.show_icon != null) {
                this.f130485i.setVisibility(0);
                aw2.y.a().e(this.f130485i, oj.C() ? chatroomJumpDetail2.show_icon.dark_icon : chatroomJumpDetail2.show_icon.light_icon, null, null);
            } else {
                this.f130485i.setVisibility(8);
            }
            this.f130486m.setText(chatroomJumpDetail2.desc);
            this.f130484h.setOnClickListener(new y(this, chatroomJumpDetail2));
            fVar.k(1003L, 3L, 1L, 0L, this.f130490q, this.f130489p, "", "", "");
        }
    }

    public void setLbsInfo(Lbs lbs) {
    }

    public ChatRoomFooterView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        b();
    }

    public ChatRoomFooterView(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        b();
    }
}
