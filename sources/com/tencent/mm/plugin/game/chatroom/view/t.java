package com.tencent.mm.plugin.game.chatroom.view;

import android.graphics.drawable.GradientDrawable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.tencent.matrix.battery.accumulate.persist.FlattProperty;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.ChatRoomAtFunctionEvent;
import com.tencent.mm.plugin.game.autogen.chatroom.ChatroomUserData;
import com.tencent.mm.plugin.game.autogen.chatroom.Color;
import com.tencent.mm.plugin.game.autogen.chatroom.JumpInfo;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.ArrayList;
import org.json.JSONException;

/* loaded from: classes9.dex */
public class t extends androidx.recyclerview.widget.h3 implements View.OnClickListener, View.OnLongClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final ImageView f130879d;

    /* renamed from: e, reason: collision with root package name */
    public final ImageView f130880e;

    /* renamed from: f, reason: collision with root package name */
    public final TextView f130881f;

    /* renamed from: g, reason: collision with root package name */
    public final ImageView f130882g;

    /* renamed from: h, reason: collision with root package name */
    public final ViewGroup f130883h;

    /* renamed from: i, reason: collision with root package name */
    public final View f130884i;

    /* renamed from: m, reason: collision with root package name */
    public final TextView f130885m;

    /* renamed from: n, reason: collision with root package name */
    public final ImageView f130886n;

    /* renamed from: o, reason: collision with root package name */
    public final ImageView f130887o;

    /* renamed from: p, reason: collision with root package name */
    public ChatroomUserData f130888p;

    /* renamed from: q, reason: collision with root package name */
    public JumpInfo f130889q;

    /* renamed from: r, reason: collision with root package name */
    public int f130890r;

    /* renamed from: s, reason: collision with root package name */
    public final /* synthetic */ u f130891s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t(u uVar, View view) {
        super(view);
        this.f130891s = uVar;
        this.f130879d = (ImageView) view.findViewById(R.id.f42241jc3);
        this.f130880e = (ImageView) view.findViewById(R.id.f42242jc4);
        TextView textView = (TextView) view.findViewById(R.id.f39681se);
        this.f130881f = textView;
        ImageView imageView = (ImageView) view.findViewById(R.id.h6y);
        this.f130882g = imageView;
        textView.setOnClickListener(this);
        imageView.setOnClickListener(this);
        imageView.setOnLongClickListener(this);
        this.f130883h = (ViewGroup) view.findViewById(R.id.ov5);
        this.f130884i = view.findViewById(R.id.ov7);
        this.f130885m = (TextView) view.findViewById(R.id.ov6);
        this.f130886n = (ImageView) view.findViewById(R.id.f43673ov4);
        this.f130887o = (ImageView) view.findViewById(R.id.i0u);
    }

    public final void h(int i16) {
        long j16;
        if (i16 == 1) {
            j16 = 6;
        } else if (i16 == 2) {
            j16 = 7;
        } else if (i16 != 3) {
            return;
        } else {
            j16 = 28;
        }
        long j17 = j16;
        ChatroomUserData chatroomUserData = this.f130888p;
        if (chatroomUserData != null) {
            com.tencent.mm.game.report.f fVar = com.tencent.mm.game.report.g.f64197a;
            long j18 = this.f130890r + 1;
            ChatMemberListView chatMemberListView = this.f130891s.f130897e;
            fVar.l(j18, j17, chatMemberListView.f130470a2, chatMemberListView.Z1, chatroomUserData.username);
        }
    }

    public final void i(Color color) {
        GradientDrawable gradientDrawable;
        if (color != null) {
            String str = color.dark_color;
            boolean z16 = x8.f182599a;
            if (str == null) {
                str = "";
            }
            Integer numL = bu2.y.l(str);
            if (numL == null || (gradientDrawable = (GradientDrawable) this.f130884i.getBackground()) == null) {
                return;
            }
            gradientDrawable.setColor(numL.intValue());
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x00a2 A[Catch: all -> 0x00d2, TryCatch #0 {, blocks: (B:3:0x0001, B:5:0x0021, B:7:0x002b, B:9:0x0037, B:12:0x0054, B:14:0x0058, B:16:0x0062, B:18:0x0067, B:20:0x006b, B:22:0x0073, B:24:0x007b, B:27:0x0087, B:29:0x0091, B:30:0x00a2, B:32:0x00b5, B:33:0x00c4), top: B:39:0x0001 }] */
    @Override // android.view.View.OnClickListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public synchronized void onClick(android.view.View r7) {
        /*
            r6 = this;
            monitor-enter(r6)
            java.lang.String r0 = "com/tencent/mm/plugin/game/chatroom/view/ChatMemberListView$ChatMemberAdapter$ViewHolder"
            java.lang.String r1 = "android/view/View$OnClickListener"
            java.lang.String r2 = "onClick"
            java.lang.String r3 = "(Landroid/view/View;)V"
            java.util.ArrayList r4 = new java.util.ArrayList     // Catch: java.lang.Throwable -> Ld2
            r4.<init>()     // Catch: java.lang.Throwable -> Ld2
            r4.add(r7)     // Catch: java.lang.Throwable -> Ld2
            java.lang.Object[] r5 = r4.toArray()     // Catch: java.lang.Throwable -> Ld2
            r4.clear()     // Catch: java.lang.Throwable -> Ld2
            r4 = r6
            ie0.a.b(r0, r1, r2, r3, r4, r5)     // Catch: java.lang.Throwable -> Ld2
            com.tencent.mm.plugin.game.autogen.chatroom.ChatroomUserData r7 = r6.f130888p     // Catch: java.lang.Throwable -> Ld2
            if (r7 == 0) goto L54
            java.lang.String r0 = "all"
            java.lang.String r7 = r7.username     // Catch: java.lang.Throwable -> Ld2
            boolean r7 = r0.equals(r7)     // Catch: java.lang.Throwable -> Ld2
            if (r7 == 0) goto L54
            com.tencent.mm.plugin.game.autogen.chatroom.ChatroomUserData r7 = r6.f130888p     // Catch: java.lang.Throwable -> Ld2
            java.lang.String r7 = r7.chatroom_name     // Catch: java.lang.Throwable -> Ld2
            bu2.g r7 = bu2.y.e(r7)     // Catch: java.lang.Throwable -> Ld2
            boolean r7 = r7.f18036a     // Catch: java.lang.Throwable -> Ld2
            if (r7 != 0) goto L54
            com.tencent.mm.plugin.game.chatroom.view.u r7 = r6.f130891s     // Catch: java.lang.Throwable -> Ld2
            com.tencent.mm.plugin.game.chatroom.view.ChatMemberListView r7 = r7.f130897e     // Catch: java.lang.Throwable -> Ld2
            android.content.Context r0 = r7.Y1     // Catch: java.lang.Throwable -> Ld2
            com.tencent.mm.plugin.game.autogen.chatroom.JumpInfo r7 = r7.f130477h2     // Catch: java.lang.Throwable -> Ld2
            int r7 = bu2.y.h(r0, r7)     // Catch: java.lang.Throwable -> Ld2
            r6.h(r7)     // Catch: java.lang.Throwable -> Ld2
            java.lang.String r7 = "com/tencent/mm/plugin/game/chatroom/view/ChatMemberListView$ChatMemberAdapter$ViewHolder"
            java.lang.String r0 = "android/view/View$OnClickListener"
            java.lang.String r1 = "onClick"
            java.lang.String r2 = "(Landroid/view/View;)V"
            ie0.a.h(r6, r7, r0, r1, r2)     // Catch: java.lang.Throwable -> Ld2
            monitor-exit(r6)
            return
        L54:
            com.tencent.mm.plugin.game.autogen.chatroom.ChatroomUserData r7 = r6.f130888p     // Catch: java.lang.Throwable -> Ld2
            if (r7 == 0) goto Lc4
            java.lang.String r7 = r7.chatroom_name     // Catch: java.lang.Throwable -> Ld2
            bu2.g r7 = bu2.y.e(r7)     // Catch: java.lang.Throwable -> Ld2
            boolean r7 = r7.f18036a     // Catch: java.lang.Throwable -> Ld2
            if (r7 != 0) goto Lc4
            com.tencent.mm.plugin.game.autogen.chatroom.JumpInfo r7 = r6.f130889q     // Catch: java.lang.Throwable -> Ld2
            r0 = 1
            if (r7 == 0) goto La2
            int r7 = r7.jump_type     // Catch: java.lang.Throwable -> Ld2
            if (r7 != r0) goto La2
            com.tencent.mm.plugin.game.chatroom.view.u r7 = r6.f130891s     // Catch: java.lang.Throwable -> Ld2
            com.tencent.mm.plugin.game.chatroom.view.ChatMemberListView r7 = r7.f130897e     // Catch: java.lang.Throwable -> Ld2
            com.tencent.mm.plugin.game.autogen.chatroom.JumpInfo r7 = r7.f130475f2     // Catch: java.lang.Throwable -> Ld2
            if (r7 == 0) goto La2
            java.lang.String r7 = r7.jump_url     // Catch: java.lang.Throwable -> Ld2
            boolean r7 = com.tencent.mm.sdk.platformtools.x8.K0(r7)     // Catch: java.lang.Throwable -> Ld2
            if (r7 != 0) goto La2
            com.tencent.mm.plugin.game.chatroom.view.u r7 = r6.f130891s     // Catch: java.lang.Throwable -> Ld2
            com.tencent.mm.plugin.game.chatroom.view.ChatMemberListView r7 = r7.f130897e     // Catch: java.lang.Throwable -> Ld2
            com.tencent.mm.plugin.game.autogen.chatroom.JumpInfo r7 = r7.f130475f2     // Catch: java.lang.Throwable -> Ld2
            java.lang.String r7 = r7.preload_id     // Catch: java.lang.Throwable -> Ld2
            if (r7 != 0) goto L87
            java.lang.String r7 = ""
        L87:
            com.tencent.mm.plugin.game.autogen.chatroom.JumpInfo r1 = r6.f130889q     // Catch: java.lang.Throwable -> Ld2
            java.lang.String r1 = r1.preload_id     // Catch: java.lang.Throwable -> Ld2
            boolean r7 = r7.equals(r1)     // Catch: java.lang.Throwable -> Ld2
            if (r7 == 0) goto La2
            com.tencent.mm.plugin.game.chatroom.view.u r7 = r6.f130891s     // Catch: java.lang.Throwable -> Ld2
            com.tencent.mm.plugin.game.chatroom.view.ChatMemberListView r7 = r7.f130897e     // Catch: java.lang.Throwable -> Ld2
            com.tencent.mm.plugin.game.autogen.chatroom.JumpInfo r7 = r7.f130475f2     // Catch: java.lang.Throwable -> Ld2
            java.lang.String r7 = r7.jump_url     // Catch: java.lang.Throwable -> Ld2
            com.tencent.mm.plugin.game.chatroom.view.s r0 = new com.tencent.mm.plugin.game.chatroom.view.s     // Catch: java.lang.Throwable -> Ld2
            r0.<init>(r6)     // Catch: java.lang.Throwable -> Ld2
            com.tencent.mm.plugin.game.luggage.p1.a(r7, r0)     // Catch: java.lang.Throwable -> Ld2
            goto Lc4
        La2:
            com.tencent.mm.plugin.game.chatroom.view.u r7 = r6.f130891s     // Catch: java.lang.Throwable -> Ld2
            com.tencent.mm.plugin.game.chatroom.view.ChatMemberListView r7 = r7.f130897e     // Catch: java.lang.Throwable -> Ld2
            android.content.Context r7 = r7.Y1     // Catch: java.lang.Throwable -> Ld2
            com.tencent.mm.plugin.game.autogen.chatroom.JumpInfo r1 = r6.f130889q     // Catch: java.lang.Throwable -> Ld2
            int r7 = bu2.y.h(r7, r1)     // Catch: java.lang.Throwable -> Ld2
            r6.h(r7)     // Catch: java.lang.Throwable -> Ld2
            com.tencent.mm.plugin.game.autogen.chatroom.JumpInfo r7 = r6.f130889q     // Catch: java.lang.Throwable -> Ld2
            if (r7 == 0) goto Lc4
            java.lang.String r1 = "GameChatRoom.ChatMemberListView"
            java.lang.String r2 = "slot jump url: %s"
            java.lang.Object[] r0 = new java.lang.Object[r0]     // Catch: java.lang.Throwable -> Ld2
            java.lang.String r7 = r7.jump_url     // Catch: java.lang.Throwable -> Ld2
            r3 = 0
            r0[r3] = r7     // Catch: java.lang.Throwable -> Ld2
            com.tencent.mm.sdk.platformtools.m2.j(r1, r2, r0)     // Catch: java.lang.Throwable -> Ld2
        Lc4:
            java.lang.String r7 = "com/tencent/mm/plugin/game/chatroom/view/ChatMemberListView$ChatMemberAdapter$ViewHolder"
            java.lang.String r0 = "android/view/View$OnClickListener"
            java.lang.String r1 = "onClick"
            java.lang.String r2 = "(Landroid/view/View;)V"
            ie0.a.h(r6, r7, r0, r1, r2)     // Catch: java.lang.Throwable -> Ld2
            monitor-exit(r6)
            return
        Ld2:
            r7 = move-exception
            monitor-exit(r6)
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.game.chatroom.view.t.onClick(android.view.View):void");
    }

    @Override // android.view.View.OnLongClickListener
    public boolean onLongClick(View view) throws JSONException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/game/chatroom/view/ChatMemberListView$ChatMemberAdapter$ViewHolder", "android/view/View$OnLongClickListener", "onLongClick", "(Landroid/view/View;)Z", this, array);
        ChatroomUserData chatroomUserData = this.f130888p;
        if (chatroomUserData != null && !FlattProperty.PROC_ALL.equals(chatroomUserData.username) && !bu2.y.e(this.f130888p.chatroom_name).f18036a && !bu2.y.e(this.f130888p.chatroom_name).f18037b) {
            ChatRoomAtFunctionEvent chatRoomAtFunctionEvent = new ChatRoomAtFunctionEvent();
            ChatroomUserData chatroomUserData2 = this.f130888p;
            String str = chatroomUserData2.username;
            dl.b2 b2Var = chatRoomAtFunctionEvent.f51383g;
            b2Var.f212361a = str;
            b2Var.f212362b = chatroomUserData2.nickname;
            chatRoomAtFunctionEvent.e();
            com.tencent.mm.game.report.f fVar = com.tencent.mm.game.report.g.f64197a;
            long j16 = this.f130890r + 1;
            ChatMemberListView chatMemberListView = this.f130891s.f130897e;
            fVar.l(j16, 27L, chatMemberListView.f130470a2, chatMemberListView.Z1, this.f130888p.username);
        }
        ie0.a.i(true, this, "com/tencent/mm/plugin/game/chatroom/view/ChatMemberListView$ChatMemberAdapter$ViewHolder", "android/view/View$OnLongClickListener", "onLongClick", "(Landroid/view/View;)Z");
        return true;
    }
}
