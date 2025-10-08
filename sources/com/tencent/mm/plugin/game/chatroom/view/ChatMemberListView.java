package com.tencent.mm.plugin.game.chatroom.view;

import android.app.Activity;
import android.content.Context;
import android.util.AttributeSet;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.matrix.battery.accumulate.persist.FlattProperty;
import com.tencent.mm.plugin.appbrand.widget.recyclerview.MRecyclerView;
import com.tencent.mm.plugin.game.autogen.chatroom.ChatroomUserData;
import com.tencent.mm.plugin.game.autogen.chatroom.JumpInfo;
import com.tencent.mm.plugin.game.autogen.chatroom.OnlineUser;
import com.tencent.mm.plugin.game.autogen.chatroom.Slot;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.Map;
import java.util.Set;

/* loaded from: classes9.dex */
public class ChatMemberListView extends MRecyclerView {
    public Context Y1;
    public long Z1;

    /* renamed from: a2, reason: collision with root package name */
    public long f130470a2;

    /* renamed from: b2, reason: collision with root package name */
    public u f130471b2;

    /* renamed from: c2, reason: collision with root package name */
    public m1 f130472c2;

    /* renamed from: d2, reason: collision with root package name */
    public final Set f130473d2;

    /* renamed from: e2, reason: collision with root package name */
    public final Map f130474e2;

    /* renamed from: f2, reason: collision with root package name */
    public JumpInfo f130475f2;

    /* renamed from: g2, reason: collision with root package name */
    public String f130476g2;

    /* renamed from: h2, reason: collision with root package name */
    public JumpInfo f130477h2;

    /* renamed from: i2, reason: collision with root package name */
    public Slot f130478i2;

    /* renamed from: j2, reason: collision with root package name */
    public du2.l f130479j2;

    public ChatMemberListView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f130473d2 = new HashSet();
        this.f130474e2 = new HashMap();
        this.f130478i2 = new Slot();
        j1(context);
    }

    public final void j1(Context context) {
        this.Y1 = context;
        Activity activity = (Activity) context;
        this.Z1 = activity.getIntent().getLongExtra("game_report_sourceid", 0L);
        this.f130470a2 = activity.getIntent().getLongExtra("game_report_ssid", 0L);
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(context);
        linearLayoutManager.Q(0);
        setLayoutManager(linearLayoutManager);
        m1 m1Var = new m1(1);
        this.f130472c2 = m1Var;
        m1Var.f130814d = this.Y1;
        m1Var.f130815e = this;
        m1Var.f130821n = 5;
        U0(m1Var);
        m1Var.f130815e.f(m1Var);
        m1Var.f130825r = (LinearLayoutManager) m1Var.f130815e.getLayoutManager();
        m1Var.f130818h = new k1(m1Var, m1Var.f130815e.getContext());
        m1Var.f130819i = new l1(m1Var, m1Var.f130815e.getContext());
        setItemViewCacheSize(15);
        u uVar = new u(this, null);
        this.f130471b2 = uVar;
        setAdapter(uVar);
    }

    @Override // androidx.recyclerview.widget.RecyclerView
    public boolean q0(int i16, int i17) {
        m1 m1Var = this.f130472c2;
        int iA = m1Var.a(m1Var.f130816f + i16);
        RecyclerView recyclerView = m1Var.f130815e;
        if (recyclerView != null && m1Var.f130830w) {
            m1Var.f130819i.f7684a = iA;
            m1Var.f130831x = true;
            recyclerView.getLayoutManager().startSmoothScroll(m1Var.f130819i);
        }
        return super.q0(i16, i17);
    }

    public void setChatRoomName(String str) {
        if (this.f130478i2 == null) {
            this.f130478i2 = new Slot();
        }
        this.f130478i2.slot_type = 1;
        OnlineUser onlineUser = new OnlineUser();
        onlineUser.status = 1L;
        LinkedList linkedList = new LinkedList();
        ChatroomUserData chatroomUserData = new ChatroomUserData();
        chatroomUserData.username = FlattProperty.PROC_ALL;
        chatroomUserData.chatroom_name = str;
        linkedList.add(chatroomUserData);
        onlineUser.chat_user_data.addAll(linkedList);
        this.f130478i2.online_user_status = onlineUser;
    }

    public void setPremadeCardInfo(String str) {
        this.f130476g2 = str;
    }

    public void setStateChangeListener(du2.l lVar) {
        this.f130479j2 = lVar;
    }

    public ChatMemberListView(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        this.f130473d2 = new HashSet();
        this.f130474e2 = new HashMap();
        this.f130478i2 = new Slot();
        j1(context);
    }
}
