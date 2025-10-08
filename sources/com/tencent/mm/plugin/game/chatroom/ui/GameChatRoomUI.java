package com.tencent.mm.plugin.game.chatroom.ui;

import android.app.Activity;
import android.app.ActivityOptions;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.os.Bundle;
import android.os.SystemClock;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.style.ForegroundColorSpan;
import android.view.KeyEvent;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.lifecycle.d1;
import androidx.lifecycle.j0;
import androidx.lifecycle.k0;
import androidx.lifecycle.k1;
import bu2.c0;
import bu2.d0;
import bu2.y;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.api.IEmojiInfo;
import com.tencent.mm.app.b0;
import com.tencent.mm.autogen.events.ChatRoomAtFunctionEvent;
import com.tencent.mm.autogen.events.ChatRoomJoinOrQuitEvent;
import com.tencent.mm.autogen.events.ChatRoomLocateInfoEvent;
import com.tencent.mm.autogen.events.JumpTargetEvent;
import com.tencent.mm.autogen.events.NewUserNoticeEvent;
import com.tencent.mm.autogen.events.PreSendImgDataEvent;
import com.tencent.mm.autogen.events.UploadImgResultEvent;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.plugin.game.autogen.chatroom.AdminInfo;
import com.tencent.mm.plugin.game.autogen.chatroom.Background;
import com.tencent.mm.plugin.game.autogen.chatroom.BackgroundInfo;
import com.tencent.mm.plugin.game.autogen.chatroom.BanAction;
import com.tencent.mm.plugin.game.autogen.chatroom.BgImgInfo;
import com.tencent.mm.plugin.game.autogen.chatroom.BgPagInfo;
import com.tencent.mm.plugin.game.autogen.chatroom.Channel;
import com.tencent.mm.plugin.game.autogen.chatroom.ChatroomBanAction;
import com.tencent.mm.plugin.game.autogen.chatroom.ChatroomButton;
import com.tencent.mm.plugin.game.autogen.chatroom.ChatroomData;
import com.tencent.mm.plugin.game.autogen.chatroom.ChatroomEnterInfo;
import com.tencent.mm.plugin.game.autogen.chatroom.ChatroomExternInfo;
import com.tencent.mm.plugin.game.autogen.chatroom.ChatroomMsgEmoji;
import com.tencent.mm.plugin.game.autogen.chatroom.ChatroomMsgImage;
import com.tencent.mm.plugin.game.autogen.chatroom.ChatroomMsgPack;
import com.tencent.mm.plugin.game.autogen.chatroom.ChatroomMsgText;
import com.tencent.mm.plugin.game.autogen.chatroom.ChatroomPanel;
import com.tencent.mm.plugin.game.autogen.chatroom.ChatroomPreloadInfo;
import com.tencent.mm.plugin.game.autogen.chatroom.ChatroomUserData;
import com.tencent.mm.plugin.game.autogen.chatroom.Color;
import com.tencent.mm.plugin.game.autogen.chatroom.ContentBlock;
import com.tencent.mm.plugin.game.autogen.chatroom.EnterLeadSpeakInfo;
import com.tencent.mm.plugin.game.autogen.chatroom.ExportExternInfo;
import com.tencent.mm.plugin.game.autogen.chatroom.FirstEnterNotify;
import com.tencent.mm.plugin.game.autogen.chatroom.GetChatroomBaseInfoResponse;
import com.tencent.mm.plugin.game.autogen.chatroom.GetChatroomPanelResponse;
import com.tencent.mm.plugin.game.autogen.chatroom.JoinChatroomResponse;
import com.tencent.mm.plugin.game.autogen.chatroom.JumpInfo;
import com.tencent.mm.plugin.game.autogen.chatroom.KickOutCardInfo;
import com.tencent.mm.plugin.game.autogen.chatroom.Lbs;
import com.tencent.mm.plugin.game.autogen.chatroom.MsgBaseInfo;
import com.tencent.mm.plugin.game.autogen.chatroom.MsgContent;
import com.tencent.mm.plugin.game.autogen.chatroom.MsgOptions;
import com.tencent.mm.plugin.game.autogen.chatroom.PremadeCardInfo;
import com.tencent.mm.plugin.game.autogen.chatroom.RealtimeControlInfo;
import com.tencent.mm.plugin.game.autogen.chatroom.RestrictRule;
import com.tencent.mm.plugin.game.autogen.chatroom.RobotInfo;
import com.tencent.mm.plugin.game.autogen.chatroom.SendChatroomMsgRequest;
import com.tencent.mm.plugin.game.autogen.chatroom.SendChatroomMsgResponse;
import com.tencent.mm.plugin.game.autogen.chatroom.UserBanAction;
import com.tencent.mm.plugin.game.autogen.chatroom.UserEnterOption;
import com.tencent.mm.plugin.game.chatroom.channel.ChatChannelFragment;
import com.tencent.mm.plugin.game.chatroom.channel.ChatChannelPage;
import com.tencent.mm.plugin.game.chatroom.view.ChatMemberListView;
import com.tencent.mm.plugin.game.chatroom.view.ChatRoomPanelController;
import com.tencent.mm.plugin.game.chatroom.view.ChatRoomStateView;
import com.tencent.mm.plugin.game.chatroom.view.GameChatCommentFooter;
import com.tencent.mm.plugin.game.chatroom.view.GameChatListView;
import com.tencent.mm.plugin.game.chatroom.view.JoinChatRoomConfirmView;
import com.tencent.mm.plugin.game.chatroom.view.JoinConfirmView;
import com.tencent.mm.plugin.game.chatroom.view.JoinRoomExternalConfirmView;
import com.tencent.mm.plugin.game.chatroom.view.i3;
import com.tencent.mm.plugin.game.chatroom.view.n3;
import com.tencent.mm.plugin.game.chatroom.view.o3;
import com.tencent.mm.plugin.game.chatroom.view.p2;
import com.tencent.mm.plugin.game.chatroom.view.p3;
import com.tencent.mm.plugin.game.chatroom.view.q2;
import com.tencent.mm.plugin.game.chatroom.view.s3;
import com.tencent.mm.plugin.game.luggage.m1;
import com.tencent.mm.plugin.game.luggage.p1;
import com.tencent.mm.plugin.game.luggage.s1;
import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.pluginsdk.ui.ChatFooterPanel;
import com.tencent.mm.pluginsdk.ui.chat.c9;
import com.tencent.mm.pluginsdk.ui.chat.r7;
import com.tencent.mm.pluginsdk.ui.span.a0;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.sdk.platformtools.z2;
import com.tencent.mm.ui.nc;
import com.tencent.mm.ui.widget.MMEditText;
import com.tencent.mm.ui.widget.dialog.r1;
import com.tencent.mm.ui.widget.dialog.t1;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import com.tencent.mm.vfs.w6;
import com.tencent.mm.view.MMPAGView;
import dl.b2;
import dl.c2;
import dl.d2;
import dl.gl;
import dl.j00;
import dl.to;
import java.io.IOException;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlinx.coroutines.y0;
import org.json.JSONException;
import org.json.JSONObject;
import pu2.x;
import rd5.t0;
import rg0.j1;
import tw4.u7;
import wk5.i0;
import xv.z;
import y45.e1;

@p55.d(0)
/* loaded from: classes9.dex */
public class GameChatRoomUI extends GameChatRoomBaseUI implements u0, du2.e {
    public static final /* synthetic */ int H1 = 0;
    public TextView A;
    public View A1;
    public ChatRoomStateView B;
    public final IListener B1;
    public ChatChannelPage C;
    public final IListener C1;
    public TextView D;
    public final BroadcastReceiver D1;
    public WeImageView E;
    public final IListener E1;
    public View F;
    public final IListener F1;
    public View G;
    public final IListener G1;
    public GameChatCommentFooter H;
    public JoinConfirmView I;

    /* renamed from: J */
    public View f130346J;
    public TextView K;
    public View L;
    public ImageView M;
    public TextView N;
    public ku2.f P;
    public ku2.b Q;
    public JumpInfo S;
    public JumpInfo T;
    public JumpInfo U;
    public ChatroomExternInfo V;
    public String W;
    public JumpInfo X;
    public String Y;
    public ChatroomButton Z;

    /* renamed from: h */
    public Context f130347h;

    /* renamed from: i */
    public String f130348i;

    /* renamed from: m */
    public String f130350m;
    private s35.k mStatusBarHeightCallback;

    /* renamed from: n */
    public boolean f130351n;

    /* renamed from: o */
    public ChatroomData f130352o;

    /* renamed from: p */
    public ChatroomUserData f130353p;

    /* renamed from: p1 */
    public String f130355p1;

    /* renamed from: q */
    public String f130356q;

    /* renamed from: r */
    public Lbs f130358r;

    /* renamed from: r1 */
    public ExportExternInfo f130359r1;

    /* renamed from: s */
    public long f130360s;

    /* renamed from: s1 */
    public ChatroomEnterInfo f130361s1;

    /* renamed from: t */
    public long f130362t;

    /* renamed from: t1 */
    public ChatroomPanel f130363t1;

    /* renamed from: w */
    public View f130368w;

    /* renamed from: w1 */
    public MMPAGView f130369w1;

    /* renamed from: x */
    public ImageView f130370x;

    /* renamed from: x1 */
    public x f130372x1;

    /* renamed from: y */
    public ImageView f130373y;

    /* renamed from: y1 */
    public c f130375y1;

    /* renamed from: z */
    public TextView f130376z;

    /* renamed from: u */
    public int f130364u = -1;

    /* renamed from: v */
    public long f130366v = -1;
    public boolean R = false;

    /* renamed from: p0 */
    public boolean f130354p0 = false;

    /* renamed from: x0 */
    public int f130371x0 = 0;

    /* renamed from: y0 */
    public boolean f130374y0 = false;

    /* renamed from: l1 */
    public boolean f130349l1 = true;

    /* renamed from: q1 */
    public boolean f130357q1 = false;

    /* renamed from: u1 */
    public boolean f130365u1 = false;

    /* renamed from: v1 */
    public boolean f130367v1 = false;

    /* renamed from: z1 */
    public boolean f130377z1 = false;

    /* renamed from: com.tencent.mm.plugin.game.chatroom.ui.GameChatRoomUI$1 */
    class AnonymousClass1 implements Runnable {

        /* renamed from: d */
        public final /* synthetic */ GetChatroomBaseInfoResponse f130380d;

        public AnonymousClass1(GameChatRoomUI gameChatRoomUI, GetChatroomBaseInfoResponse getChatroomBaseInfoResponse) {
            getChatroomBaseInfoResponse = getChatroomBaseInfoResponse;
        }

        @Override // java.lang.Runnable
        public void run() {
            GetChatroomBaseInfoResponse getChatroomBaseInfoResponse = getChatroomBaseInfoResponse;
            if (getChatroomBaseInfoResponse.msg_base_info.enter_lead_speak_info != null) {
                NewUserNoticeEvent newUserNoticeEvent = new NewUserNoticeEvent();
                gl glVar = newUserNoticeEvent.f51881g;
                glVar.f212937a = 1;
                EnterLeadSpeakInfo enterLeadSpeakInfo = getChatroomBaseInfoResponse.msg_base_info.enter_lead_speak_info;
                glVar.f212938b = enterLeadSpeakInfo.jump_wording;
                glVar.f212939c = enterLeadSpeakInfo.lead_speak_wording;
                glVar.f212940d = enterLeadSpeakInfo.disappear_second;
                newUserNoticeEvent.e();
            }
        }
    }

    /* renamed from: com.tencent.mm.plugin.game.chatroom.ui.GameChatRoomUI$10 */
    class AnonymousClass10 implements View.OnClickListener {
        public AnonymousClass10() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            ArrayList arrayList = new ArrayList();
            arrayList.add(view);
            Object[] array = arrayList.toArray();
            arrayList.clear();
            ie0.a.b("com/tencent/mm/plugin/game/chatroom/ui/GameChatRoomUI$10", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
            int i16 = GameChatRoomUI.H1;
            GameChatRoomUI gameChatRoomUI = GameChatRoomUI.this;
            GameChatCommentFooter gameChatCommentFooter = gameChatRoomUI.H;
            if (gameChatCommentFooter != null && gameChatCommentFooter.getVisibility() != 8) {
                gameChatRoomUI.H.setVisibility(8);
            }
            ie0.a.h(this, "com/tencent/mm/plugin/game/chatroom/ui/GameChatRoomUI$10", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
        }
    }

    /* renamed from: com.tencent.mm.plugin.game.chatroom.ui.GameChatRoomUI$11 */
    class AnonymousClass11 implements View.OnClickListener {
        public AnonymousClass11() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) throws JSONException {
            ArrayList arrayList = new ArrayList();
            arrayList.add(view);
            Object[] array = arrayList.toArray();
            arrayList.clear();
            ie0.a.b("com/tencent/mm/plugin/game/chatroom/ui/GameChatRoomUI$11", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
            GameChatRoomUI gameChatRoomUI = GameChatRoomUI.this;
            gameChatRoomUI.H.setVisibility(0);
            com.tencent.mm.game.report.g.f64197a.b(1L, 2L, gameChatRoomUI.f130362t, gameChatRoomUI.f130360s);
            ie0.a.h(this, "com/tencent/mm/plugin/game/chatroom/ui/GameChatRoomUI$11", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
        }
    }

    /* renamed from: com.tencent.mm.plugin.game.chatroom.ui.GameChatRoomUI$12 */
    class AnonymousClass12 implements View.OnClickListener {
        public AnonymousClass12() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) throws JSONException {
            ArrayList arrayList = new ArrayList();
            arrayList.add(view);
            Object[] array = arrayList.toArray();
            arrayList.clear();
            ie0.a.b("com/tencent/mm/plugin/game/chatroom/ui/GameChatRoomUI$12", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
            GameChatRoomUI gameChatRoomUI = GameChatRoomUI.this;
            gameChatRoomUI.H.j(0, 0);
            com.tencent.mm.game.report.g.f64197a.b(1L, 2L, gameChatRoomUI.f130362t, gameChatRoomUI.f130360s);
            ie0.a.h(this, "com/tencent/mm/plugin/game/chatroom/ui/GameChatRoomUI$12", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
        }
    }

    /* renamed from: com.tencent.mm.plugin.game.chatroom.ui.GameChatRoomUI$13 */
    class AnonymousClass13 implements t1 {

        /* renamed from: a */
        public final /* synthetic */ boolean f130384a;

        /* renamed from: b */
        public final /* synthetic */ RealtimeControlInfo f130385b;

        public AnonymousClass13(boolean z16, RealtimeControlInfo realtimeControlInfo) {
            z = z16;
            realtimeControlInfo = realtimeControlInfo;
        }

        @Override // com.tencent.mm.ui.widget.dialog.t1
        public void a(boolean z16, String str) {
            KickOutCardInfo kickOutCardInfo;
            GameChatRoomUI gameChatRoomUI = GameChatRoomUI.this;
            gameChatRoomUI.hideVKB();
            int i16 = GameChatRoomUI.H1;
            gameChatRoomUI.T6(true);
            gameChatRoomUI.R = false;
            if (z || (kickOutCardInfo = realtimeControlInfo.kick_out_card_info) == null) {
                return;
            }
            y.h(gameChatRoomUI.f130347h, kickOutCardInfo.right_button_jump_info);
        }
    }

    /* renamed from: com.tencent.mm.plugin.game.chatroom.ui.GameChatRoomUI$14 */
    class AnonymousClass14 implements t1 {
        public AnonymousClass14() {
        }

        @Override // com.tencent.mm.ui.widget.dialog.t1
        public void a(boolean z16, String str) {
            GameChatRoomUI gameChatRoomUI = GameChatRoomUI.this;
            gameChatRoomUI.hideVKB();
            int i16 = GameChatRoomUI.H1;
            gameChatRoomUI.T6(true);
            gameChatRoomUI.R = false;
        }
    }

    /* renamed from: com.tencent.mm.plugin.game.chatroom.ui.GameChatRoomUI$15 */
    class AnonymousClass15 implements q2 {

        /* renamed from: com.tencent.mm.plugin.game.chatroom.ui.GameChatRoomUI$15$1 */
        class AnonymousClass1 implements Runnable {
            public AnonymousClass1() {
            }

            @Override // java.lang.Runnable
            public void run() {
                com.tencent.mm.plugin.game.chatroom.channel.a aVar = GameChatRoomUI.this.C.f130323m;
                if (aVar != null) {
                    Iterator it = ((ArrayList) aVar.f130337m).iterator();
                    while (it.hasNext()) {
                        GameChatListView gameChatListView = ((ChatChannelFragment) it.next()).f130301e;
                        if (gameChatListView != null) {
                            View view = gameChatListView.f130567o2;
                            ArrayList arrayList = new ArrayList();
                            ThreadLocal threadLocal = je0.c.f279565a;
                            arrayList.add(8);
                            Collections.reverse(arrayList);
                            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/game/chatroom/view/GameChatListView", "adjustKeyboard", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                            view.setVisibility(((Integer) arrayList.get(0)).intValue());
                            ie0.a.f(view, "com/tencent/mm/plugin/game/chatroom/view/GameChatListView", "adjustKeyboard", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                            gameChatListView.f130567o2.setTag(null);
                            m2.j("GameChatRoom.GameChatListView", "adjustKeyboard, cache list size:%d", Integer.valueOf(gameChatListView.f130577y2.size()));
                            if (gameChatListView.f130577y2.size() > 0) {
                                gameChatListView.m1(gameChatListView.f130577y2, 7, null);
                            }
                            gameChatListView.q1();
                        }
                    }
                }
            }
        }

        public AnonymousClass15() {
        }

        @Override // com.tencent.mm.plugin.game.chatroom.view.q2
        public void a(String str, List list, int i16) {
            MsgOptions msgOptions;
            int i17 = GameChatRoomUI.H1;
            GameChatRoomUI gameChatRoomUI = GameChatRoomUI.this;
            gameChatRoomUI.getClass();
            MsgContent msgContent = new MsgContent();
            ChatroomMsgText chatroomMsgText = new ChatroomMsgText();
            chatroomMsgText.content = str;
            msgContent.chatroom_text = chatroomMsgText;
            if (x8.L0(list)) {
                msgOptions = null;
            } else {
                msgOptions = new MsgOptions();
                msgOptions.at_list.addAll(list);
                m2.j("GameChatRoom.GameChatRoomUI", "at member list:%s", msgOptions.at_list.toString());
            }
            gameChatRoomUI.a7(1, i16, msgOptions, msgContent, true, true, null);
            GameChatCommentFooter gameChatCommentFooter = gameChatRoomUI.H;
            ((HashMap) gameChatCommentFooter.D).clear();
            gameChatCommentFooter.f130536m.setText("");
        }

        @Override // com.tencent.mm.plugin.game.chatroom.view.q2
        public void b() {
            GameChatRoomUI.this.C.f();
        }

        @Override // com.tencent.mm.plugin.game.chatroom.view.q2
        public void c(boolean z16) {
            if (!z16) {
                View view = GameChatRoomUI.this.G;
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(8);
                Collections.reverse(arrayList);
                ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/game/chatroom/ui/GameChatRoomUI$15", "onVisible", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view.setVisibility(((Integer) arrayList.get(0)).intValue());
                ie0.a.f(view, "com/tencent/mm/plugin/game/chatroom/ui/GameChatRoomUI$15", "onVisible", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                GameChatRoomUI.this.C.f();
                return;
            }
            View view2 = GameChatRoomUI.this.G;
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList2.add(0);
            Collections.reverse(arrayList2);
            ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/game/chatroom/ui/GameChatRoomUI$15", "onVisible", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(view2, "com/tencent/mm/plugin/game/chatroom/ui/GameChatRoomUI$15", "onVisible", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            rd5.u0 u0Var = t0.f344539d;
            AnonymousClass1 anonymousClass1 = new Runnable() { // from class: com.tencent.mm.plugin.game.chatroom.ui.GameChatRoomUI.15.1
                public AnonymousClass1() {
                }

                @Override // java.lang.Runnable
                public void run() {
                    com.tencent.mm.plugin.game.chatroom.channel.a aVar = GameChatRoomUI.this.C.f130323m;
                    if (aVar != null) {
                        Iterator it = ((ArrayList) aVar.f130337m).iterator();
                        while (it.hasNext()) {
                            GameChatListView gameChatListView = ((ChatChannelFragment) it.next()).f130301e;
                            if (gameChatListView != null) {
                                View view3 = gameChatListView.f130567o2;
                                ArrayList arrayList3 = new ArrayList();
                                ThreadLocal threadLocal3 = je0.c.f279565a;
                                arrayList3.add(8);
                                Collections.reverse(arrayList3);
                                ie0.a.d(view3, arrayList3.toArray(), "com/tencent/mm/plugin/game/chatroom/view/GameChatListView", "adjustKeyboard", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                                view3.setVisibility(((Integer) arrayList3.get(0)).intValue());
                                ie0.a.f(view3, "com/tencent/mm/plugin/game/chatroom/view/GameChatListView", "adjustKeyboard", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                                gameChatListView.f130567o2.setTag(null);
                                m2.j("GameChatRoom.GameChatListView", "adjustKeyboard, cache list size:%d", Integer.valueOf(gameChatListView.f130577y2.size()));
                                if (gameChatListView.f130577y2.size() > 0) {
                                    gameChatListView.m1(gameChatListView.f130577y2, 7, null);
                                }
                                gameChatListView.q1();
                            }
                        }
                    }
                }
            };
            t0 t0Var = (t0) u0Var;
            t0Var.getClass();
            t0Var.z(anonymousClass1, 250L, false);
        }

        @Override // com.tencent.mm.plugin.game.chatroom.view.q2
        public void d(IEmojiInfo iEmojiInfo) {
            if (iEmojiInfo == null) {
                return;
            }
            GameChatRoomUI gameChatRoomUI = GameChatRoomUI.this;
            if (gameChatRoomUI.f130354p0) {
                Context context = gameChatRoomUI.f130347h;
                u7.g(context, context.getString(R.string.bpy));
                return;
            }
            gameChatRoomUI.getClass();
            ChatroomMsgEmoji chatroomMsgEmoji = new ChatroomMsgEmoji();
            chatroomMsgEmoji.f130292md5 = iEmojiInfo.getMd5();
            chatroomMsgEmoji.type = iEmojiInfo.getType();
            chatroomMsgEmoji.len = iEmojiInfo.getSize();
            chatroomMsgEmoji.extxml = iEmojiInfo.j();
            chatroomMsgEmoji.newxmlflag = 0;
            MsgContent msgContent = new MsgContent();
            msgContent.chatroom_emoji = chatroomMsgEmoji;
            gameChatRoomUI.a7(47, 0, null, msgContent, true, true, null);
        }
    }

    /* renamed from: com.tencent.mm.plugin.game.chatroom.ui.GameChatRoomUI$16 */
    class AnonymousClass16 implements e1 {
        public AnonymousClass16() {
        }

        @Override // y45.e1
        public void a() {
            GameChatRoomUI gameChatRoomUI = GameChatRoomUI.this;
            if (gameChatRoomUI.H.getVisibility() == 0) {
                gameChatRoomUI.H.setVisibility(8);
            } else {
                gameChatRoomUI.T6(true);
            }
        }
    }

    /* renamed from: com.tencent.mm.plugin.game.chatroom.ui.GameChatRoomUI$17 */
    class AnonymousClass17 implements View.OnClickListener {
        public AnonymousClass17() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) throws JSONException {
            ArrayList arrayList = new ArrayList();
            arrayList.add(view);
            Object[] array = arrayList.toArray();
            arrayList.clear();
            ie0.a.b("com/tencent/mm/plugin/game/chatroom/ui/GameChatRoomUI$17", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
            GameChatRoomUI gameChatRoomUI = GameChatRoomUI.this;
            new ChatRoomPanelController(gameChatRoomUI.f130347h, gameChatRoomUI.f130362t, gameChatRoomUI.f130360s).b(gameChatRoomUI.f130363t1);
            com.tencent.mm.game.report.f fVar = com.tencent.mm.game.report.g.f64197a;
            fVar.b(3L, 2L, gameChatRoomUI.f130362t, gameChatRoomUI.f130360s);
            com.tencent.mm.game.report.f.i(fVar, 1324L, 0L, 1L, 0L, gameChatRoomUI.f130362t, gameChatRoomUI.f130360s, com.tencent.mm.game.report.g.f64199c, 0L, "", "", 0, 1024, null);
            ie0.a.h(this, "com/tencent/mm/plugin/game/chatroom/ui/GameChatRoomUI$17", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
        }
    }

    /* renamed from: com.tencent.mm.plugin.game.chatroom.ui.GameChatRoomUI$18 */
    public class AnonymousClass18 extends IListener<ChatRoomAtFunctionEvent> {

        /* renamed from: com.tencent.mm.plugin.game.chatroom.ui.GameChatRoomUI$18$1 */
        class AnonymousClass1 implements Runnable {

            /* renamed from: d */
            public final /* synthetic */ ChatRoomAtFunctionEvent f130393d;

            public AnonymousClass1(ChatRoomAtFunctionEvent chatRoomAtFunctionEvent) {
                chatRoomAtFunctionEvent = chatRoomAtFunctionEvent;
            }

            @Override // java.lang.Runnable
            public void run() {
                AnonymousClass18 anonymousClass18 = AnonymousClass18.this;
                GameChatRoomUI.this.H.setVisibility(0);
                GameChatCommentFooter gameChatCommentFooter = GameChatRoomUI.this.H;
                b2 b2Var = chatRoomAtFunctionEvent.f51383g;
                gameChatCommentFooter.d(b2Var.f212361a, b2Var.f212362b, true);
            }
        }

        public AnonymousClass18(androidx.lifecycle.y yVar) {
            super(yVar);
            this.__eventId = 1578674988;
        }

        @Override // com.tencent.mm.sdk.event.IListener
        public boolean callback(IEvent iEvent) {
            ChatRoomAtFunctionEvent chatRoomAtFunctionEvent = (ChatRoomAtFunctionEvent) iEvent;
            du2.h hVarFa = ((bu2.d) ((du2.g) n0.c(du2.g.class))).fa(chatRoomAtFunctionEvent.f51383g.f212361a);
            if (hVarFa == null || !((hu2.e) hVarFa).field_canBeAt) {
                m2.j("GameChatRoom.GameChatRoomUI", "canBeAt = false", null);
                return false;
            }
            GameChatRoomUI.this.H.postDelayed(new Runnable() { // from class: com.tencent.mm.plugin.game.chatroom.ui.GameChatRoomUI.18.1

                /* renamed from: d */
                public final /* synthetic */ ChatRoomAtFunctionEvent f130393d;

                public AnonymousClass1(ChatRoomAtFunctionEvent chatRoomAtFunctionEvent2) {
                    chatRoomAtFunctionEvent = chatRoomAtFunctionEvent2;
                }

                @Override // java.lang.Runnable
                public void run() {
                    AnonymousClass18 anonymousClass18 = AnonymousClass18.this;
                    GameChatRoomUI.this.H.setVisibility(0);
                    GameChatCommentFooter gameChatCommentFooter = GameChatRoomUI.this.H;
                    b2 b2Var = chatRoomAtFunctionEvent.f51383g;
                    gameChatCommentFooter.d(b2Var.f212361a, b2Var.f212362b, true);
                }
            }, 200L);
            return false;
        }
    }

    /* renamed from: com.tencent.mm.plugin.game.chatroom.ui.GameChatRoomUI$19 */
    public class AnonymousClass19 extends IListener<NewUserNoticeEvent> {
        public AnonymousClass19(androidx.lifecycle.y yVar) {
            super(yVar);
            this.__eventId = 86036039;
        }

        @Override // com.tencent.mm.sdk.event.IListener
        public boolean callback(IEvent iEvent) {
            NewUserNoticeEvent newUserNoticeEvent = (NewUserNoticeEvent) iEvent;
            if (newUserNoticeEvent.f51881g.f212937a == 3) {
                GameChatRoomUI gameChatRoomUI = GameChatRoomUI.this;
                if (!y.e(gameChatRoomUI.f130348i).f18037b) {
                    gameChatRoomUI.H.setVisibility(0);
                    gameChatRoomUI.H.e(newUserNoticeEvent.f51881g.f212939c, gameChatRoomUI.C.getRookieChannel());
                }
            }
            return false;
        }
    }

    /* renamed from: com.tencent.mm.plugin.game.chatroom.ui.GameChatRoomUI$2 */
    class AnonymousClass2 implements View.OnClickListener {

        /* renamed from: com.tencent.mm.plugin.game.chatroom.ui.GameChatRoomUI$2$1 */
        public class AnonymousClass1 implements m1 {
            public AnonymousClass1() {
            }

            @Override // com.tencent.mm.plugin.game.luggage.m1
            public void a(boolean z16, boolean z17) throws JSONException {
                int iH;
                m2.j("GameChatRoom.GameChatRoomUI", "right bottom, checkPreload,  hasPreload:[%b], result[%b]", Boolean.valueOf(z16), Boolean.valueOf(z17));
                AnonymousClass2 anonymousClass2 = AnonymousClass2.this;
                if (z16) {
                    JSONObject jSONObject = new JSONObject();
                    try {
                        jSONObject.put("premade_info", GameChatRoomUI.this.W);
                        jSONObject.put("raw_url", GameChatRoomUI.this.X.jump_url);
                        jSONObject.put("source_id", 1305L);
                    } catch (JSONException unused) {
                    }
                    String strEncode = URLEncoder.encode(jSONObject.toString());
                    GameChatRoomUI gameChatRoomUI = GameChatRoomUI.this;
                    iH = y.i(gameChatRoomUI.f130347h, gameChatRoomUI.U, 13, strEncode);
                    m2.j("GameChatRoom.GameChatRoomUI", "use preload premade url: %s", GameChatRoomUI.this.U.jump_url);
                } else {
                    GameChatRoomUI gameChatRoomUI2 = GameChatRoomUI.this;
                    iH = y.h(gameChatRoomUI2.f130347h, gameChatRoomUI2.X);
                }
                GameChatRoomUI.O6(GameChatRoomUI.this, iH);
            }
        }

        public AnonymousClass2() {
        }

        /* JADX WARN: Removed duplicated region for block: B:41:0x0066  */
        @Override // android.view.View.OnClickListener
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public void onClick(android.view.View r7) throws org.json.JSONException {
            /*
                r6 = this;
                java.lang.String r0 = "com/tencent/mm/plugin/game/chatroom/ui/GameChatRoomUI$2"
                java.lang.String r1 = "android/view/View$OnClickListener"
                java.lang.String r2 = "onClick"
                java.lang.String r3 = "(Landroid/view/View;)V"
                java.util.ArrayList r4 = new java.util.ArrayList
                r4.<init>()
                r4.add(r7)
                java.lang.Object[] r5 = r4.toArray()
                r4.clear()
                r4 = r6
                ie0.a.b(r0, r1, r2, r3, r4, r5)
                com.tencent.mm.plugin.game.chatroom.ui.GameChatRoomUI r7 = com.tencent.mm.plugin.game.chatroom.ui.GameChatRoomUI.this
                java.lang.String r0 = r7.f130348i
                bu2.g r0 = bu2.y.e(r0)
                boolean r0 = r0.f18036a
                if (r0 != 0) goto L71
                com.tencent.mm.plugin.game.autogen.chatroom.JumpInfo r0 = r7.X
                if (r0 == 0) goto L71
                int r1 = r0.jump_type
                r2 = 1
                if (r1 == r2) goto L3b
                android.content.Context r1 = r7.f130347h
                int r0 = bu2.y.h(r1, r0)
                com.tencent.mm.plugin.game.chatroom.ui.GameChatRoomUI.O6(r7, r0)
                goto L71
            L3b:
                com.tencent.mm.plugin.game.autogen.chatroom.JumpInfo r0 = r7.U
                if (r0 == 0) goto L66
                java.lang.String r0 = r0.jump_url
                boolean r0 = com.tencent.mm.sdk.platformtools.x8.K0(r0)
                if (r0 != 0) goto L66
                com.tencent.mm.plugin.game.autogen.chatroom.JumpInfo r0 = r7.U
                java.lang.String r0 = r0.preload_id
                if (r0 != 0) goto L4f
                java.lang.String r0 = ""
            L4f:
                com.tencent.mm.plugin.game.autogen.chatroom.JumpInfo r1 = r7.X
                java.lang.String r1 = r1.preload_id
                boolean r0 = r0.equals(r1)
                if (r0 == 0) goto L66
                com.tencent.mm.plugin.game.autogen.chatroom.JumpInfo r7 = r7.U
                java.lang.String r7 = r7.jump_url
                com.tencent.mm.plugin.game.chatroom.ui.GameChatRoomUI$2$1 r0 = new com.tencent.mm.plugin.game.chatroom.ui.GameChatRoomUI$2$1
                r0.<init>()
                com.tencent.mm.plugin.game.luggage.p1.a(r7, r0)
                goto L71
            L66:
                android.content.Context r0 = r7.f130347h
                com.tencent.mm.plugin.game.autogen.chatroom.JumpInfo r1 = r7.X
                int r0 = bu2.y.h(r0, r1)
                com.tencent.mm.plugin.game.chatroom.ui.GameChatRoomUI.O6(r7, r0)
            L71:
                java.lang.String r7 = "onClick"
                java.lang.String r0 = "(Landroid/view/View;)V"
                java.lang.String r1 = "com/tencent/mm/plugin/game/chatroom/ui/GameChatRoomUI$2"
                java.lang.String r2 = "android/view/View$OnClickListener"
                ie0.a.h(r6, r1, r2, r7, r0)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.game.chatroom.ui.GameChatRoomUI.AnonymousClass2.onClick(android.view.View):void");
        }
    }

    /* renamed from: com.tencent.mm.plugin.game.chatroom.ui.GameChatRoomUI$20 */
    public class AnonymousClass20 extends BroadcastReceiver {
        public AnonymousClass20() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            GameChatRoomUI gameChatRoomUI;
            if (intent == null || !"com.tencent.mm.game.ACTION_QUIT_CHAT_ROOM".equals(intent.getAction()) || (gameChatRoomUI = GameChatRoomUI.this) == null || gameChatRoomUI.isFinishing()) {
                return;
            }
            String stringExtra = intent.getStringExtra("chatroom_name");
            String str = gameChatRoomUI.f130348i;
            boolean z16 = x8.f182599a;
            if (str == null) {
                str = "";
            }
            if (str.equals(stringExtra)) {
                m2.j("GameChatRoom.GameChatRoomUI", "GameChatRoomUI exit!", null);
                gameChatRoomUI.T6(true);
            }
        }
    }

    /* renamed from: com.tencent.mm.plugin.game.chatroom.ui.GameChatRoomUI$21 */
    public class AnonymousClass21 extends IListener<JumpTargetEvent> {
        public AnonymousClass21(androidx.lifecycle.y yVar) {
            super(yVar);
            this.__eventId = 366754379;
        }

        @Override // com.tencent.mm.sdk.event.IListener
        public boolean callback(IEvent iEvent) {
            if (!((JumpTargetEvent) iEvent).f51797g.f212319a) {
                return false;
            }
            ChatRoomLocateInfoEvent chatRoomLocateInfoEvent = new ChatRoomLocateInfoEvent();
            GameChatRoomUI gameChatRoomUI = GameChatRoomUI.this;
            int i16 = gameChatRoomUI.f130364u;
            d2 d2Var = chatRoomLocateInfoEvent.f51385g;
            d2Var.f212546a = i16;
            d2Var.f212547b = gameChatRoomUI.f130366v;
            d2Var.f212548c = true;
            chatRoomLocateInfoEvent.e();
            return false;
        }
    }

    /* renamed from: com.tencent.mm.plugin.game.chatroom.ui.GameChatRoomUI$22 */
    public class AnonymousClass22 extends IListener<PreSendImgDataEvent> {

        /* renamed from: com.tencent.mm.plugin.game.chatroom.ui.GameChatRoomUI$22$1 */
        class AnonymousClass1 implements Runnable {

            /* renamed from: d */
            public final /* synthetic */ PreSendImgDataEvent f130401d;

            public AnonymousClass1(PreSendImgDataEvent preSendImgDataEvent) {
                preSendImgDataEvent = preSendImgDataEvent;
            }

            @Override // java.lang.Runnable
            public void run() {
                GameChatRoomUI gameChatRoomUI = GameChatRoomUI.this;
                to toVar = preSendImgDataEvent.f51972g;
                String str = toVar.f214168a;
                String str2 = toVar.f214169b;
                int i16 = toVar.f214171d;
                int i17 = toVar.f214172e;
                int i18 = GameChatRoomUI.H1;
                gameChatRoomUI.getClass();
                if (x8.K0(str)) {
                    return;
                }
                ChatroomMsgImage chatroomMsgImage = new ChatroomMsgImage();
                chatroomMsgImage.url = "ChatRoomImgPath://" + str + "/" + URLEncoder.encode(str2);
                chatroomMsgImage.thumb_width = i16;
                chatroomMsgImage.thumb_height = i17;
                MsgContent msgContent = new MsgContent();
                msgContent.chatroom_image = chatroomMsgImage;
                ((HashMap) nu2.g.f314755b).put(str, gameChatRoomUI.a7(3, 0, null, msgContent, false, true, str));
            }
        }

        public AnonymousClass22(androidx.lifecycle.y yVar) {
            super(yVar);
            this.__eventId = 322587848;
        }

        @Override // com.tencent.mm.sdk.event.IListener
        public boolean callback(IEvent iEvent) {
            ((t0) t0.f344539d).B(new Runnable() { // from class: com.tencent.mm.plugin.game.chatroom.ui.GameChatRoomUI.22.1

                /* renamed from: d */
                public final /* synthetic */ PreSendImgDataEvent f130401d;

                public AnonymousClass1(PreSendImgDataEvent preSendImgDataEvent) {
                    preSendImgDataEvent = preSendImgDataEvent;
                }

                @Override // java.lang.Runnable
                public void run() {
                    GameChatRoomUI gameChatRoomUI = GameChatRoomUI.this;
                    to toVar = preSendImgDataEvent.f51972g;
                    String str = toVar.f214168a;
                    String str2 = toVar.f214169b;
                    int i16 = toVar.f214171d;
                    int i17 = toVar.f214172e;
                    int i18 = GameChatRoomUI.H1;
                    gameChatRoomUI.getClass();
                    if (x8.K0(str)) {
                        return;
                    }
                    ChatroomMsgImage chatroomMsgImage = new ChatroomMsgImage();
                    chatroomMsgImage.url = "ChatRoomImgPath://" + str + "/" + URLEncoder.encode(str2);
                    chatroomMsgImage.thumb_width = i16;
                    chatroomMsgImage.thumb_height = i17;
                    MsgContent msgContent = new MsgContent();
                    msgContent.chatroom_image = chatroomMsgImage;
                    ((HashMap) nu2.g.f314755b).put(str, gameChatRoomUI.a7(3, 0, null, msgContent, false, true, str));
                }
            });
            return false;
        }
    }

    /* renamed from: com.tencent.mm.plugin.game.chatroom.ui.GameChatRoomUI$23 */
    public class AnonymousClass23 extends IListener<UploadImgResultEvent> {
        public AnonymousClass23(androidx.lifecycle.y yVar) {
            super(yVar);
            this.__eventId = -1588746421;
        }

        @Override // com.tencent.mm.sdk.event.IListener
        public boolean callback(IEvent iEvent) {
            UploadImgResultEvent uploadImgResultEvent = (UploadImgResultEvent) iEvent;
            if (!uploadImgResultEvent.f52272g.f213209b) {
                return false;
            }
            ChatroomMsgImage chatroomMsgImage = new ChatroomMsgImage();
            j00 j00Var = uploadImgResultEvent.f52272g;
            chatroomMsgImage.aeskey = j00Var.f213210c;
            chatroomMsgImage.url = j00Var.f213211d;
            chatroomMsgImage.thumb_width = j00Var.f213212e;
            chatroomMsgImage.thumb_height = j00Var.f213213f;
            String str = j00Var.f213208a;
            int i16 = GameChatRoomUI.H1;
            GameChatRoomUI gameChatRoomUI = GameChatRoomUI.this;
            gameChatRoomUI.getClass();
            MsgContent msgContent = new MsgContent();
            msgContent.chatroom_image = chatroomMsgImage;
            gameChatRoomUI.a7(3, 0, null, msgContent, true, false, str);
            return false;
        }
    }

    /* renamed from: com.tencent.mm.plugin.game.chatroom.ui.GameChatRoomUI$3 */
    class AnonymousClass3 implements t1 {
        public AnonymousClass3() {
        }

        @Override // com.tencent.mm.ui.widget.dialog.t1
        public void a(boolean z16, String str) {
            GameChatRoomUI.this.R = false;
        }
    }

    /* renamed from: com.tencent.mm.plugin.game.chatroom.ui.GameChatRoomUI$4 */
    /* loaded from: classes8.dex */
    class AnonymousClass4 implements s35.k {
        public AnonymousClass4() {
        }

        @Override // s35.k
        public void h6(int i16) {
            GameChatRoomUI gameChatRoomUI = GameChatRoomUI.this;
            gameChatRoomUI.A1.setPadding(0, i16, 0, 0);
            s35.n.e(gameChatRoomUI.getWindow());
        }
    }

    /* renamed from: com.tencent.mm.plugin.game.chatroom.ui.GameChatRoomUI$5 */
    class AnonymousClass5 implements aw2.x {

        /* renamed from: a */
        public final /* synthetic */ boolean f130406a;

        /* renamed from: com.tencent.mm.plugin.game.chatroom.ui.GameChatRoomUI$5$1 */
        class AnonymousClass1 implements Runnable {

            /* renamed from: d */
            public final /* synthetic */ Bitmap f130408d;

            /* renamed from: com.tencent.mm.plugin.game.chatroom.ui.GameChatRoomUI$5$1$1 */
            class RunnableC00611 implements Runnable {

                /* renamed from: d */
                public final /* synthetic */ Bitmap f130410d;

                public RunnableC00611(Bitmap bitmap) {
                    bitmap = bitmap;
                }

                @Override // java.lang.Runnable
                public void run() {
                    GameChatRoomUI.this.f130370x.setImageBitmap(bitmap);
                }
            }

            public AnonymousClass1(Bitmap bitmap) {
                bitmap = bitmap;
            }

            @Override // java.lang.Runnable
            public void run() {
                float f16;
                float f17;
                Bitmap bitmap = bitmap;
                int height = GameChatRoomUI.this.f130370x.getHeight();
                int width = GameChatRoomUI.this.f130370x.getWidth();
                boolean z16 = AnonymousClass5.this.f130406a;
                on0.l lVar = y.f18087a;
                Bitmap bitmap2 = null;
                if (bitmap != null && height != 0 && width != 0) {
                    boolean z17 = x8.f182599a;
                    long jElapsedRealtime = SystemClock.elapsedRealtime();
                    try {
                        int height2 = bitmap.getHeight();
                        int width2 = bitmap.getWidth();
                        float f18 = 0.0f;
                        if (width2 * height > width * height2) {
                            f16 = height / height2;
                            float f19 = (width - (width2 * f16)) * 0.5f;
                            f17 = 0.0f;
                            f18 = f19;
                        } else {
                            f16 = width / width2;
                            f17 = (height - (height2 * f16)) * 0.5f;
                        }
                        Bitmap.Config config = bitmap.getConfig();
                        ArrayList arrayList = new ArrayList();
                        arrayList.add(config);
                        ThreadLocal threadLocal = je0.c.f279565a;
                        arrayList.add(Integer.valueOf(height));
                        arrayList.add(Integer.valueOf(width));
                        Object obj = new Object();
                        Collections.reverse(arrayList);
                        ie0.a.d(obj, arrayList.toArray(), "com/tencent/mm/plugin/game/chatroom/GameChatUtils", "getGameChatRoomBg", "(Landroid/graphics/Bitmap;IIZ)Landroid/graphics/Bitmap;", "android/graphics/Bitmap_EXEC_", "createBitmap", "(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;");
                        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(((Integer) arrayList.get(0)).intValue(), ((Integer) arrayList.get(1)).intValue(), (Bitmap.Config) arrayList.get(2));
                        ie0.a.e(obj, bitmapCreateBitmap, "com/tencent/mm/plugin/game/chatroom/GameChatUtils", "getGameChatRoomBg", "(Landroid/graphics/Bitmap;IIZ)Landroid/graphics/Bitmap;", "android/graphics/Bitmap_EXEC_", "createBitmap", "(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;");
                        Matrix matrix = new Matrix();
                        matrix.setScale(f16, f16);
                        matrix.postTranslate(Math.round(f18), Math.round(f17));
                        Canvas canvas = new Canvas(bitmapCreateBitmap);
                        canvas.drawBitmap(bitmap, matrix, null);
                        canvas.setBitmap(null);
                        if (z16) {
                            Bitmap bitmapS = com.tencent.mm.sdk.platformtools.x.S(bitmapCreateBitmap, 150);
                            y.a(bitmapS);
                            m2.j("GameChatRoom.GameChatUtils", String.format("getGameChatRoomBg, cost:%d", Long.valueOf(SystemClock.elapsedRealtime() - jElapsedRealtime)), null);
                            bitmap2 = bitmapS;
                        } else {
                            y.a(bitmapCreateBitmap);
                            bitmap2 = bitmapCreateBitmap;
                        }
                    } catch (Exception e16) {
                        m2.n("GameChatRoom.GameChatUtils", e16, "getGameChatRoomBg", new Object[0]);
                    }
                }
                if (bitmap2 != null) {
                    m2.j("GameChatRoom.GameChatRoomUI", "resultBitmap height:%d, width:%d", Integer.valueOf(bitmap2.getHeight()), Integer.valueOf(bitmap2.getWidth()));
                    ((t0) t0.f344539d).B(new Runnable() { // from class: com.tencent.mm.plugin.game.chatroom.ui.GameChatRoomUI.5.1.1

                        /* renamed from: d */
                        public final /* synthetic */ Bitmap f130410d;

                        public RunnableC00611(Bitmap bitmap22) {
                            bitmap = bitmap22;
                        }

                        @Override // java.lang.Runnable
                        public void run() {
                            GameChatRoomUI.this.f130370x.setImageBitmap(bitmap);
                        }
                    });
                }
            }
        }

        public AnonymousClass5(boolean z16) {
            this.f130406a = z16;
        }

        @Override // aw2.x
        public void a(View view, Bitmap bitmap) {
            if (bitmap == null || bitmap.isRecycled()) {
                return;
            }
            ((t0) t0.f344539d).g(new Runnable() { // from class: com.tencent.mm.plugin.game.chatroom.ui.GameChatRoomUI.5.1

                /* renamed from: d */
                public final /* synthetic */ Bitmap f130408d;

                /* renamed from: com.tencent.mm.plugin.game.chatroom.ui.GameChatRoomUI$5$1$1 */
                class RunnableC00611 implements Runnable {

                    /* renamed from: d */
                    public final /* synthetic */ Bitmap f130410d;

                    public RunnableC00611(Bitmap bitmap22) {
                        bitmap = bitmap22;
                    }

                    @Override // java.lang.Runnable
                    public void run() {
                        GameChatRoomUI.this.f130370x.setImageBitmap(bitmap);
                    }
                }

                public AnonymousClass1(Bitmap bitmap2) {
                    bitmap = bitmap2;
                }

                @Override // java.lang.Runnable
                public void run() {
                    float f16;
                    float f17;
                    Bitmap bitmap2 = bitmap;
                    int height = GameChatRoomUI.this.f130370x.getHeight();
                    int width = GameChatRoomUI.this.f130370x.getWidth();
                    boolean z16 = AnonymousClass5.this.f130406a;
                    on0.l lVar = y.f18087a;
                    Bitmap bitmap22 = null;
                    if (bitmap2 != null && height != 0 && width != 0) {
                        boolean z17 = x8.f182599a;
                        long jElapsedRealtime = SystemClock.elapsedRealtime();
                        try {
                            int height2 = bitmap2.getHeight();
                            int width2 = bitmap2.getWidth();
                            float f18 = 0.0f;
                            if (width2 * height > width * height2) {
                                f16 = height / height2;
                                float f19 = (width - (width2 * f16)) * 0.5f;
                                f17 = 0.0f;
                                f18 = f19;
                            } else {
                                f16 = width / width2;
                                f17 = (height - (height2 * f16)) * 0.5f;
                            }
                            Bitmap.Config config = bitmap2.getConfig();
                            ArrayList arrayList = new ArrayList();
                            arrayList.add(config);
                            ThreadLocal threadLocal = je0.c.f279565a;
                            arrayList.add(Integer.valueOf(height));
                            arrayList.add(Integer.valueOf(width));
                            Object obj = new Object();
                            Collections.reverse(arrayList);
                            ie0.a.d(obj, arrayList.toArray(), "com/tencent/mm/plugin/game/chatroom/GameChatUtils", "getGameChatRoomBg", "(Landroid/graphics/Bitmap;IIZ)Landroid/graphics/Bitmap;", "android/graphics/Bitmap_EXEC_", "createBitmap", "(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;");
                            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(((Integer) arrayList.get(0)).intValue(), ((Integer) arrayList.get(1)).intValue(), (Bitmap.Config) arrayList.get(2));
                            ie0.a.e(obj, bitmapCreateBitmap, "com/tencent/mm/plugin/game/chatroom/GameChatUtils", "getGameChatRoomBg", "(Landroid/graphics/Bitmap;IIZ)Landroid/graphics/Bitmap;", "android/graphics/Bitmap_EXEC_", "createBitmap", "(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;");
                            Matrix matrix = new Matrix();
                            matrix.setScale(f16, f16);
                            matrix.postTranslate(Math.round(f18), Math.round(f17));
                            Canvas canvas = new Canvas(bitmapCreateBitmap);
                            canvas.drawBitmap(bitmap2, matrix, null);
                            canvas.setBitmap(null);
                            if (z16) {
                                Bitmap bitmapS = com.tencent.mm.sdk.platformtools.x.S(bitmapCreateBitmap, 150);
                                y.a(bitmapS);
                                m2.j("GameChatRoom.GameChatUtils", String.format("getGameChatRoomBg, cost:%d", Long.valueOf(SystemClock.elapsedRealtime() - jElapsedRealtime)), null);
                                bitmap22 = bitmapS;
                            } else {
                                y.a(bitmapCreateBitmap);
                                bitmap22 = bitmapCreateBitmap;
                            }
                        } catch (Exception e16) {
                            m2.n("GameChatRoom.GameChatUtils", e16, "getGameChatRoomBg", new Object[0]);
                        }
                    }
                    if (bitmap22 != null) {
                        m2.j("GameChatRoom.GameChatRoomUI", "resultBitmap height:%d, width:%d", Integer.valueOf(bitmap22.getHeight()), Integer.valueOf(bitmap22.getWidth()));
                        ((t0) t0.f344539d).B(new Runnable() { // from class: com.tencent.mm.plugin.game.chatroom.ui.GameChatRoomUI.5.1.1

                            /* renamed from: d */
                            public final /* synthetic */ Bitmap f130410d;

                            public RunnableC00611(Bitmap bitmap222) {
                                bitmap = bitmap222;
                            }

                            @Override // java.lang.Runnable
                            public void run() {
                                GameChatRoomUI.this.f130370x.setImageBitmap(bitmap);
                            }
                        });
                    }
                }
            });
        }

        @Override // aw2.x
        public void b(String str, View view) {
        }
    }

    /* renamed from: com.tencent.mm.plugin.game.chatroom.ui.GameChatRoomUI$6 */
    class AnonymousClass6 implements View.OnClickListener {
        public AnonymousClass6() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            ArrayList arrayList = new ArrayList();
            arrayList.add(view);
            Object[] array = arrayList.toArray();
            arrayList.clear();
            ie0.a.b("com/tencent/mm/plugin/game/chatroom/ui/GameChatRoomUI$6", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
            int i16 = GameChatRoomUI.H1;
            GameChatRoomUI.this.T6(true);
            ie0.a.h(this, "com/tencent/mm/plugin/game/chatroom/ui/GameChatRoomUI$6", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
        }
    }

    /* renamed from: com.tencent.mm.plugin.game.chatroom.ui.GameChatRoomUI$7 */
    class AnonymousClass7 implements View.OnClickListener {
        public AnonymousClass7() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            ArrayList arrayList = new ArrayList();
            arrayList.add(view);
            Object[] array = arrayList.toArray();
            arrayList.clear();
            ie0.a.b("com/tencent/mm/plugin/game/chatroom/ui/GameChatRoomUI$7", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
            GameChatRoomUI gameChatRoomUI = GameChatRoomUI.this;
            ChatroomData chatroomData = gameChatRoomUI.f130352o;
            if (chatroomData != null) {
                y.h(gameChatRoomUI.f130347h, chatroomData.chatroom_profile_jump_info);
            }
            ie0.a.h(this, "com/tencent/mm/plugin/game/chatroom/ui/GameChatRoomUI$7", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
        }
    }

    /* renamed from: com.tencent.mm.plugin.game.chatroom.ui.GameChatRoomUI$8 */
    class AnonymousClass8 implements du2.k {
        public AnonymousClass8() {
        }

        @Override // du2.k
        public void a(boolean z16, String str) {
            GameChatRoomUI gameChatRoomUI = GameChatRoomUI.this;
            gameChatRoomUI.f130349l1 = z16;
            if (!z16) {
                gameChatRoomUI.Q6(str);
            } else {
                gameChatRoomUI.f130355p1 = str;
                gameChatRoomUI.R6();
            }
        }

        @Override // du2.k
        public void b(boolean z16, Channel channel, boolean z17) {
            GameChatRoomUI gameChatRoomUI = GameChatRoomUI.this;
            GameChatCommentFooter gameChatCommentFooter = gameChatRoomUI.H;
            if (gameChatCommentFooter != null) {
                gameChatCommentFooter.setChannelInfo(channel);
                p2 p2Var = gameChatRoomUI.H.G;
                if (!z16) {
                    p2Var.f130851a = false;
                    p2Var.f130853c = null;
                    p2Var.f130852b = false;
                } else if (channel != null) {
                    p2Var.f130851a = true;
                    p2Var.f130853c = channel;
                    p2Var.f130852b = z17;
                }
            }
        }
    }

    /* renamed from: com.tencent.mm.plugin.game.chatroom.ui.GameChatRoomUI$9 */
    class AnonymousClass9 implements du2.l {
        public AnonymousClass9() {
        }

        @Override // du2.l
        public void I(int i16) {
            GameChatRoomUI gameChatRoomUI = GameChatRoomUI.this;
            gameChatRoomUI.f130371x0 = i16;
            gameChatRoomUI.C.I(i16);
        }

        @Override // du2.l
        public void z(Map map) {
            GameChatRoomUI.this.C.z(map);
        }
    }

    public GameChatRoomUI() {
        b0 b0Var = b0.f50648d;
        this.B1 = new IListener<ChatRoomAtFunctionEvent>(b0Var) { // from class: com.tencent.mm.plugin.game.chatroom.ui.GameChatRoomUI.18

            /* renamed from: com.tencent.mm.plugin.game.chatroom.ui.GameChatRoomUI$18$1 */
            class AnonymousClass1 implements Runnable {

                /* renamed from: d */
                public final /* synthetic */ ChatRoomAtFunctionEvent f130393d;

                public AnonymousClass1(ChatRoomAtFunctionEvent chatRoomAtFunctionEvent2) {
                    chatRoomAtFunctionEvent = chatRoomAtFunctionEvent2;
                }

                @Override // java.lang.Runnable
                public void run() {
                    AnonymousClass18 anonymousClass18 = AnonymousClass18.this;
                    GameChatRoomUI.this.H.setVisibility(0);
                    GameChatCommentFooter gameChatCommentFooter = GameChatRoomUI.this.H;
                    b2 b2Var = chatRoomAtFunctionEvent.f51383g;
                    gameChatCommentFooter.d(b2Var.f212361a, b2Var.f212362b, true);
                }
            }

            public AnonymousClass18(androidx.lifecycle.y b0Var2) {
                super(b0Var2);
                this.__eventId = 1578674988;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                ChatRoomAtFunctionEvent chatRoomAtFunctionEvent2 = (ChatRoomAtFunctionEvent) iEvent;
                du2.h hVarFa = ((bu2.d) ((du2.g) n0.c(du2.g.class))).fa(chatRoomAtFunctionEvent2.f51383g.f212361a);
                if (hVarFa == null || !((hu2.e) hVarFa).field_canBeAt) {
                    m2.j("GameChatRoom.GameChatRoomUI", "canBeAt = false", null);
                    return false;
                }
                GameChatRoomUI.this.H.postDelayed(new Runnable() { // from class: com.tencent.mm.plugin.game.chatroom.ui.GameChatRoomUI.18.1

                    /* renamed from: d */
                    public final /* synthetic */ ChatRoomAtFunctionEvent f130393d;

                    public AnonymousClass1(ChatRoomAtFunctionEvent chatRoomAtFunctionEvent22) {
                        chatRoomAtFunctionEvent = chatRoomAtFunctionEvent22;
                    }

                    @Override // java.lang.Runnable
                    public void run() {
                        AnonymousClass18 anonymousClass18 = AnonymousClass18.this;
                        GameChatRoomUI.this.H.setVisibility(0);
                        GameChatCommentFooter gameChatCommentFooter = GameChatRoomUI.this.H;
                        b2 b2Var = chatRoomAtFunctionEvent.f51383g;
                        gameChatCommentFooter.d(b2Var.f212361a, b2Var.f212362b, true);
                    }
                }, 200L);
                return false;
            }
        };
        this.C1 = new IListener<NewUserNoticeEvent>(b0Var2) { // from class: com.tencent.mm.plugin.game.chatroom.ui.GameChatRoomUI.19
            public AnonymousClass19(androidx.lifecycle.y b0Var2) {
                super(b0Var2);
                this.__eventId = 86036039;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                NewUserNoticeEvent newUserNoticeEvent = (NewUserNoticeEvent) iEvent;
                if (newUserNoticeEvent.f51881g.f212937a == 3) {
                    GameChatRoomUI gameChatRoomUI = GameChatRoomUI.this;
                    if (!y.e(gameChatRoomUI.f130348i).f18037b) {
                        gameChatRoomUI.H.setVisibility(0);
                        gameChatRoomUI.H.e(newUserNoticeEvent.f51881g.f212939c, gameChatRoomUI.C.getRookieChannel());
                    }
                }
                return false;
            }
        };
        this.D1 = new BroadcastReceiver() { // from class: com.tencent.mm.plugin.game.chatroom.ui.GameChatRoomUI.20
            public AnonymousClass20() {
            }

            @Override // android.content.BroadcastReceiver
            public void onReceive(Context context, Intent intent) {
                GameChatRoomUI gameChatRoomUI;
                if (intent == null || !"com.tencent.mm.game.ACTION_QUIT_CHAT_ROOM".equals(intent.getAction()) || (gameChatRoomUI = GameChatRoomUI.this) == null || gameChatRoomUI.isFinishing()) {
                    return;
                }
                String stringExtra = intent.getStringExtra("chatroom_name");
                String str = gameChatRoomUI.f130348i;
                boolean z16 = x8.f182599a;
                if (str == null) {
                    str = "";
                }
                if (str.equals(stringExtra)) {
                    m2.j("GameChatRoom.GameChatRoomUI", "GameChatRoomUI exit!", null);
                    gameChatRoomUI.T6(true);
                }
            }
        };
        this.E1 = new IListener<JumpTargetEvent>(b0Var2) { // from class: com.tencent.mm.plugin.game.chatroom.ui.GameChatRoomUI.21
            public AnonymousClass21(androidx.lifecycle.y b0Var2) {
                super(b0Var2);
                this.__eventId = 366754379;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                if (!((JumpTargetEvent) iEvent).f51797g.f212319a) {
                    return false;
                }
                ChatRoomLocateInfoEvent chatRoomLocateInfoEvent = new ChatRoomLocateInfoEvent();
                GameChatRoomUI gameChatRoomUI = GameChatRoomUI.this;
                int i16 = gameChatRoomUI.f130364u;
                d2 d2Var = chatRoomLocateInfoEvent.f51385g;
                d2Var.f212546a = i16;
                d2Var.f212547b = gameChatRoomUI.f130366v;
                d2Var.f212548c = true;
                chatRoomLocateInfoEvent.e();
                return false;
            }
        };
        this.F1 = new IListener<PreSendImgDataEvent>(b0Var2) { // from class: com.tencent.mm.plugin.game.chatroom.ui.GameChatRoomUI.22

            /* renamed from: com.tencent.mm.plugin.game.chatroom.ui.GameChatRoomUI$22$1 */
            class AnonymousClass1 implements Runnable {

                /* renamed from: d */
                public final /* synthetic */ PreSendImgDataEvent f130401d;

                public AnonymousClass1(PreSendImgDataEvent preSendImgDataEvent) {
                    preSendImgDataEvent = preSendImgDataEvent;
                }

                @Override // java.lang.Runnable
                public void run() {
                    GameChatRoomUI gameChatRoomUI = GameChatRoomUI.this;
                    to toVar = preSendImgDataEvent.f51972g;
                    String str = toVar.f214168a;
                    String str2 = toVar.f214169b;
                    int i16 = toVar.f214171d;
                    int i17 = toVar.f214172e;
                    int i18 = GameChatRoomUI.H1;
                    gameChatRoomUI.getClass();
                    if (x8.K0(str)) {
                        return;
                    }
                    ChatroomMsgImage chatroomMsgImage = new ChatroomMsgImage();
                    chatroomMsgImage.url = "ChatRoomImgPath://" + str + "/" + URLEncoder.encode(str2);
                    chatroomMsgImage.thumb_width = i16;
                    chatroomMsgImage.thumb_height = i17;
                    MsgContent msgContent = new MsgContent();
                    msgContent.chatroom_image = chatroomMsgImage;
                    ((HashMap) nu2.g.f314755b).put(str, gameChatRoomUI.a7(3, 0, null, msgContent, false, true, str));
                }
            }

            public AnonymousClass22(androidx.lifecycle.y b0Var2) {
                super(b0Var2);
                this.__eventId = 322587848;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                ((t0) t0.f344539d).B(new Runnable() { // from class: com.tencent.mm.plugin.game.chatroom.ui.GameChatRoomUI.22.1

                    /* renamed from: d */
                    public final /* synthetic */ PreSendImgDataEvent f130401d;

                    public AnonymousClass1(PreSendImgDataEvent preSendImgDataEvent) {
                        preSendImgDataEvent = preSendImgDataEvent;
                    }

                    @Override // java.lang.Runnable
                    public void run() {
                        GameChatRoomUI gameChatRoomUI = GameChatRoomUI.this;
                        to toVar = preSendImgDataEvent.f51972g;
                        String str = toVar.f214168a;
                        String str2 = toVar.f214169b;
                        int i16 = toVar.f214171d;
                        int i17 = toVar.f214172e;
                        int i18 = GameChatRoomUI.H1;
                        gameChatRoomUI.getClass();
                        if (x8.K0(str)) {
                            return;
                        }
                        ChatroomMsgImage chatroomMsgImage = new ChatroomMsgImage();
                        chatroomMsgImage.url = "ChatRoomImgPath://" + str + "/" + URLEncoder.encode(str2);
                        chatroomMsgImage.thumb_width = i16;
                        chatroomMsgImage.thumb_height = i17;
                        MsgContent msgContent = new MsgContent();
                        msgContent.chatroom_image = chatroomMsgImage;
                        ((HashMap) nu2.g.f314755b).put(str, gameChatRoomUI.a7(3, 0, null, msgContent, false, true, str));
                    }
                });
                return false;
            }
        };
        this.G1 = new IListener<UploadImgResultEvent>(b0Var2) { // from class: com.tencent.mm.plugin.game.chatroom.ui.GameChatRoomUI.23
            public AnonymousClass23(androidx.lifecycle.y b0Var2) {
                super(b0Var2);
                this.__eventId = -1588746421;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                UploadImgResultEvent uploadImgResultEvent = (UploadImgResultEvent) iEvent;
                if (!uploadImgResultEvent.f52272g.f213209b) {
                    return false;
                }
                ChatroomMsgImage chatroomMsgImage = new ChatroomMsgImage();
                j00 j00Var = uploadImgResultEvent.f52272g;
                chatroomMsgImage.aeskey = j00Var.f213210c;
                chatroomMsgImage.url = j00Var.f213211d;
                chatroomMsgImage.thumb_width = j00Var.f213212e;
                chatroomMsgImage.thumb_height = j00Var.f213213f;
                String str = j00Var.f213208a;
                int i16 = GameChatRoomUI.H1;
                GameChatRoomUI gameChatRoomUI = GameChatRoomUI.this;
                gameChatRoomUI.getClass();
                MsgContent msgContent = new MsgContent();
                msgContent.chatroom_image = chatroomMsgImage;
                gameChatRoomUI.a7(3, 0, null, msgContent, true, false, str);
                return false;
            }
        };
    }

    public static void O6(GameChatRoomUI gameChatRoomUI, int i16) throws JSONException {
        long j16;
        gameChatRoomUI.getClass();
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
        com.tencent.mm.game.report.f fVar = com.tencent.mm.game.report.g.f64197a;
        long j18 = gameChatRoomUI.f130362t;
        long j19 = gameChatRoomUI.f130360s;
        int i17 = gameChatRoomUI.f130371x0;
        String str = com.tencent.mm.game.report.g.f64199c;
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("teams", i17);
        com.tencent.mm.game.report.f.i(fVar, 1305L, 2L, j17, 0L, j18, j19, str, 0L, "", jSONObject.toString(), 0, 1024, null);
    }

    public static boolean S6(Context context, cu2.e eVar, Lbs lbs, ActivityOptions activityOptions, boolean z16) {
        if (!(context instanceof Activity)) {
            m2.j("GameChatRoom.GameChatRoomUI", "context is not activity", null);
            return false;
        }
        boolean zC = y.c(false);
        if (bu2.n.f18079e && !zC) {
            m2.j("GameChatRoom.GameChatRoomUI", "We are only allowed one chatroom at a time", null);
            return false;
        }
        Intent intent = new Intent();
        if (eVar.f206151k || !y.g() || (((Activity) context).isInMultiWindowMode() && !(context instanceof GameChatRoomAffinityUI))) {
            intent.setClass(context, GameChatRoomUI.class);
        } else {
            intent.setClass(context, GameChatRoomAffinityUI.class);
            intent.addFlags(268435456);
        }
        Bundle bundle = eVar.f206147g;
        if (bundle != null) {
            intent.putExtras(bundle);
        }
        intent.putExtra("chat_room_name", eVar.f206141a);
        intent.putExtra("chat_room_icon", eVar.f206142b);
        if (lbs != null) {
            try {
                intent.putExtra("chat_room_lbs", lbs.toByteArray());
            } catch (IOException unused) {
            }
        }
        intent.putExtra("chat_room_auto_join", eVar.f206143c);
        intent.putExtra("game_report_sourceid", eVar.f206145e);
        intent.putExtra("game_report_ssid", eVar.f206144d);
        intent.putExtra("back_to_room_list", eVar.f206146f);
        intent.putExtra("disable_game_page_swipe", z16);
        intent.putExtra("target_channel_id", eVar.f206148h);
        intent.putExtra("target_seq", eVar.f206149i);
        intent.putExtra("is_real_time_room", eVar.f206151k);
        intent.putExtra("chatroom_report_extinfo", eVar.f206152l);
        if (activityOptions != null) {
            intent.putExtra("need_exit_anim", true);
            ((Activity) context).startActivityForResult(intent, eVar.f206150j, activityOptions.toBundle());
        } else {
            Activity activity = (Activity) context;
            int i16 = eVar.f206150j;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(Integer.valueOf(i16));
            arrayList.add(intent);
            Collections.reverse(arrayList);
            ie0.a.k(activity, arrayList.toArray(), "com/tencent/mm/plugin/game/chatroom/ui/GameChatRoomUI", "enterGameChatRoom", "(Landroid/content/Context;Lcom/tencent/mm/plugin/game/chatroom/api/IPluginGameChatRoom$PluginGameRoomParam;Lcom/tencent/mm/plugin/game/autogen/chatroom/Lbs;Landroid/app/ActivityOptions;Z)Z", "android/app/Activity", "startActivityForResult", "(Landroid/content/Intent;I)V");
            activity.overridePendingTransition(nc.f196249e, nc.f196250f);
        }
        return true;
    }

    @Override // com.tencent.mm.plugin.game.chatroom.ui.GameChatRoomBaseUI
    public long K6() {
        return 13L;
    }

    @Override // com.tencent.mm.plugin.game.chatroom.ui.GameChatRoomBaseUI
    public long L6() {
        return this.f130360s;
    }

    @Override // com.tencent.mm.plugin.game.chatroom.ui.GameChatRoomBaseUI
    public long M6() {
        return this.f130362t;
    }

    @Override // com.tencent.mm.plugin.game.chatroom.ui.GameChatRoomBaseUI
    public long N6() {
        return 1399L;
    }

    public void P6() {
        if (this.f130357q1) {
            return;
        }
        m2.j("GameChatRoom.GameChatRoomUI", "destroy()", null);
        this.f130357q1 = true;
        c cVar = this.f130375y1;
        if (cVar != null) {
            de5.c cVar2 = cVar.f130434f;
            if (cVar2 != null) {
                cVar2.cancel(false);
            }
            cVar.f130434f = null;
        }
        bu2.n.f18076b = false;
        y.f18087a.clear();
        HashMap map = (HashMap) nu2.g.f314754a;
        Iterator it = map.keySet().iterator();
        while (it.hasNext()) {
            ((wv.l) ((z) n0.c(z.class))).ma((String) it.next());
        }
        map.clear();
        ((HashMap) nu2.g.f314755b).clear();
        j1.d().g(new eu2.p(this.f130348i));
        s35.m.b(this).f(this.mStatusBarHeightCallback);
        GameChatCommentFooter gameChatCommentFooter = this.H;
        if (gameChatCommentFooter != null) {
            if (gameChatCommentFooter.f130541r != null) {
                m2.j("GameChatRoom.GameChatCommentFooter", "commentfooter release", null);
                gameChatCommentFooter.f130541r.l();
                gameChatCommentFooter.f130541r.a();
            }
            MMEditText mMEditText = gameChatCommentFooter.f130536m;
            if (mMEditText != null) {
                mMEditText.destroy();
            }
            r7 r7Var = gameChatCommentFooter.f130542s;
            if (r7Var != null) {
                c9 c9Var = (c9) r7Var;
                c9Var.f179936h = null;
                c9Var.f179935g = null;
                c9Var.d();
            }
        }
        j1.d().s(4391, this);
        j1.d().s(4993, this);
        j1.d().s(4897, this);
        j1.d().s(4596, this);
        j1.d().s(5072, this);
        d0 d0Var = c0.f18028a;
        d0Var.getClass();
        j1.n().f345592b.s(697, d0Var.f18031b);
        ((HashMap) d0Var.f18030a).clear();
        this.B1.dead();
        this.C1.dead();
        this.E1.dead();
        this.F1.dead();
        this.G1.dead();
        unregisterReceiver(this.D1);
        ku2.f fVar = this.P;
        if (fVar != null) {
            synchronized (fVar) {
                m2.j("GameChatRoom.ReceiveChatRoomMsgKeepAliveService", "stopKeepAlive", null);
                fVar.f294167f = false;
                fVar.f294165d = null;
                j1.d().s(4302, fVar);
                if (fVar.f294166e != null) {
                    j1.d().d(fVar.f294166e);
                }
            }
        }
        ku2.b bVar = this.Q;
        if (bVar != null) {
            synchronized (bVar) {
                m2.j("GameChatRoom.GetChatRoomRealtimeInfoKeepAliveService", "stopKeepAlive", null);
                bVar.f294149f = false;
                bVar.f294147d = null;
                j1.d().s(4316, bVar);
                if (bVar.f294148e != null) {
                    j1.d().d(bVar.f294148e);
                }
            }
        }
        p1.b();
        ((HashMap) bu2.n.f18075a).remove(this.f130348i);
        bu2.n.f18079e = false;
        if (y.g()) {
            return;
        }
        y.c(true);
    }

    public final void Q6(String str) {
        this.D.setClickable(false);
        TextView textView = this.D;
        if (x8.K0(str)) {
            str = this.f130347h.getString(R.string.bnw);
        }
        textView.setHint(str);
        this.D.setHintTextColor(this.f130347h.getResources().getColor(R.color.BW_100_Alpha_0_5));
        this.E.setClickable(false);
        this.E.setIconColor(this.f130347h.getResources().getColor(R.color.BW_100_Alpha_0_2));
        V6();
        U6();
        String str2 = this.f130348i;
        bu2.g gVarE = y.e(str2);
        gVarE.f18037b = true;
        ((HashMap) bu2.n.f18075a).put(str2, gVarE);
    }

    public final void R6() {
        if (this.f130374y0 && this.f130349l1) {
            this.D.setClickable(true);
            this.D.setHint(x8.K0(this.f130355p1) ? this.f130347h.getString(R.string.flk) : this.f130355p1);
            this.D.setHintTextColor(this.f130347h.getResources().getColor(R.color.BW_100_Alpha_0_8));
            this.E.setClickable(true);
            this.E.setIconColor(this.f130347h.getResources().getColor(R.color.an));
            if (this.X != null) {
                Z6();
            } else {
                V6();
            }
            if (this.f130363t1 != null) {
                Y6();
            } else {
                U6();
            }
            String str = this.f130348i;
            bu2.g gVarE = y.e(str);
            gVarE.f18037b = false;
            ((HashMap) bu2.n.f18075a).put(str, gVarE);
        } else if (this.f130349l1) {
            this.D.setHint(x8.K0(this.f130355p1) ? this.f130347h.getString(R.string.flk) : this.f130355p1);
        }
        if (this.D.isClickable()) {
            return;
        }
        V6();
        U6();
    }

    /* JADX WARN: Removed duplicated region for block: B:106:0x00e1 A[PHI: r2
  0x00e1: PHI (r2v2 long) = (r2v1 long), (r2v19 long) binds: [B:102:0x00d8, B:105:0x00df] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:115:0x0122  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x0125  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean T6(boolean r12) {
        /*
            Method dump skipped, instructions count: 337
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.game.chatroom.ui.GameChatRoomUI.T6(boolean):boolean");
    }

    public final void U6() {
        View view = this.L;
        int i16 = this.f130367v1 ? 4 : 8;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Integer.valueOf(i16));
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/game/chatroom/ui/GameChatRoomUI", "hidePanelEntrance", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/game/chatroom/ui/GameChatRoomUI", "hidePanelEntrance", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }

    public final void V6() {
        View view = this.f130346J;
        int i16 = this.f130365u1 ? 4 : 8;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Integer.valueOf(i16));
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/game/chatroom/ui/GameChatRoomUI", "hideRightBottom", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/game/chatroom/ui/GameChatRoomUI", "hideRightBottom", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }

    public final void W6(String str, boolean z16) {
        if (!x8.K0(str) && this.f130370x.getTag() == null) {
            this.f130370x.setTag(str);
            aw2.y.a().e(null, str, null, new AnonymousClass5(z16));
        }
    }

    public final void X6(RealtimeControlInfo realtimeControlInfo) throws JSONException {
        ChatroomUserData chatroomUserData;
        boolean z16;
        boolean z17;
        LinkedList<BanAction> linkedList;
        BanAction banAction;
        x xVar;
        String str;
        if (realtimeControlInfo != null) {
            String str2 = this.Y;
            boolean z18 = x8.f182599a;
            String str3 = "";
            if (str2 == null) {
                str2 = "";
            }
            if (str2.equals(realtimeControlInfo.version)) {
                return;
            }
            this.Y = realtimeControlInfo.version;
            if (this.f130377z1) {
                this.f130373y.setVisibility(8);
            } else {
                this.f130373y.setVisibility(0);
            }
            String str4 = this.f130348i;
            bu2.g gVarE = y.e(str4);
            gVarE.f18036a = false;
            ((HashMap) bu2.n.f18075a).put(str4, gVarE);
            this.f130354p0 = realtimeControlInfo.disable_emoji;
            if (!x8.L0(realtimeControlInfo.update_user_data_list)) {
                Iterator<ChatroomUserData> it = realtimeControlInfo.update_user_data_list.iterator();
                while (it.hasNext()) {
                    ((bu2.d) ((du2.g) n0.c(du2.g.class))).ma(it.next());
                }
                if (!this.f130377z1) {
                    x xVar2 = this.f130372x1;
                    LinkedList<ChatroomUserData> updateUserList = realtimeControlInfo.update_user_data_list;
                    AdminInfo adminInfo = this.f130352o.admin_info;
                    xVar2.getClass();
                    kotlin.jvm.internal.o.g(updateUserList, "updateUserList");
                    String str5 = xVar2.f330782f;
                    if (str5 != null) {
                        kotlinx.coroutines.l.d(d1.a(xVar2), (th5.l) xVar2.f330787n.getValue(), null, new pu2.r(updateUserList, xVar2, str5, adminInfo, null), 2, null);
                    }
                }
                du2.h hVarFa = ((bu2.d) ((du2.g) n0.c(du2.g.class))).fa(this.f130356q);
                if (hVarFa != null) {
                    this.C.setHostContact(hVarFa);
                    this.H.setCanAtAll(((hu2.e) hVarFa).field_canAtAll);
                }
            }
            int i16 = realtimeControlInfo.user_chatroom_relation;
            if (i16 == 3) {
                if (!this.f130377z1 && (str = (xVar = this.f130372x1).f330782f) != null) {
                    kotlinx.coroutines.l.d(d1.a(xVar), (th5.l) xVar.f330787n.getValue(), null, new pu2.q(xVar, str, null), 2, null);
                }
                if (!this.R) {
                    this.R = true;
                    j1.d().g(new eu2.x(this.f130348i, 1, 0L));
                    String string = x8.K0(realtimeControlInfo.kick_out_wording) ? this.f130347h.getString(R.string.axx) : realtimeControlInfo.kick_out_wording;
                    KickOutCardInfo kickOutCardInfo = realtimeControlInfo.kick_out_card_info;
                    boolean z19 = kickOutCardInfo == null || x8.K0(kickOutCardInfo.right_button_wording);
                    r1 r1Var = new r1(this.f130347h);
                    r1Var.g(string);
                    r1Var.a(false);
                    r1Var.n(z19 ? this.f130347h.getString(R.string.vj) : realtimeControlInfo.kick_out_card_info.right_button_wording);
                    r1Var.l(new t1() { // from class: com.tencent.mm.plugin.game.chatroom.ui.GameChatRoomUI.13

                        /* renamed from: a */
                        public final /* synthetic */ boolean f130384a;

                        /* renamed from: b */
                        public final /* synthetic */ RealtimeControlInfo f130385b;

                        public AnonymousClass13(boolean z192, RealtimeControlInfo realtimeControlInfo2) {
                            z = z192;
                            realtimeControlInfo = realtimeControlInfo2;
                        }

                        @Override // com.tencent.mm.ui.widget.dialog.t1
                        public void a(boolean z162, String str6) {
                            KickOutCardInfo kickOutCardInfo2;
                            GameChatRoomUI gameChatRoomUI = GameChatRoomUI.this;
                            gameChatRoomUI.hideVKB();
                            int i162 = GameChatRoomUI.H1;
                            gameChatRoomUI.T6(true);
                            gameChatRoomUI.R = false;
                            if (z || (kickOutCardInfo2 = realtimeControlInfo.kick_out_card_info) == null) {
                                return;
                            }
                            y.h(gameChatRoomUI.f130347h, kickOutCardInfo2.right_button_jump_info);
                        }
                    });
                    if (!z192) {
                        r1Var.j(this.f130347h.getString(R.string.vj));
                        r1Var.i(new t1() { // from class: com.tencent.mm.plugin.game.chatroom.ui.GameChatRoomUI.14
                            public AnonymousClass14() {
                            }

                            @Override // com.tencent.mm.ui.widget.dialog.t1
                            public void a(boolean z162, String str6) {
                                GameChatRoomUI gameChatRoomUI = GameChatRoomUI.this;
                                gameChatRoomUI.hideVKB();
                                int i162 = GameChatRoomUI.H1;
                                gameChatRoomUI.T6(true);
                                gameChatRoomUI.R = false;
                            }
                        });
                    }
                    r1Var.p(true);
                    r1Var.o();
                }
            } else if (i16 == 1) {
                JoinConfirmView joinConfirmView = this.I;
                if (joinConfirmView != null) {
                    joinConfirmView.setVisibility(8);
                }
                ChatroomData chatroomData = this.f130352o;
                if (chatroomData != null && (chatroomUserData = this.f130353p) != null && !this.f130377z1) {
                    x xVar3 = this.f130372x1;
                    String chatroomName = chatroomData.chatroom_name;
                    AdminInfo adminInfoOrg = chatroomData.admin_info;
                    boolean z26 = chatroomUserData.can_at_all;
                    String selfUserName = chatroomUserData.username;
                    xVar3.getClass();
                    kotlin.jvm.internal.o.g(chatroomName, "chatroomName");
                    kotlin.jvm.internal.o.g(adminInfoOrg, "adminInfoOrg");
                    kotlin.jvm.internal.o.g(selfUserName, "selfUserName");
                    xVar3.f330782f = chatroomName;
                    LinkedList linkedList2 = new LinkedList(adminInfoOrg.admin_username_list);
                    linkedList2.add(adminInfoOrg.owner_username);
                    ArrayList arrayList = new ArrayList();
                    for (Object obj : linkedList2) {
                        if (!kotlin.jvm.internal.o.b((String) obj, selfUserName)) {
                            arrayList.add(obj);
                        }
                    }
                    AdminInfo adminInfo2 = new AdminInfo();
                    adminInfo2.admin_username_list = new LinkedList<>(arrayList);
                    adminInfo2.owner_username = adminInfoOrg.owner_username;
                    kotlinx.coroutines.l.d(d1.a(xVar3), (th5.l) xVar3.f330787n.getValue(), null, new pu2.t(xVar3, adminInfo2, selfUserName, z26, null), 2, null);
                    pu2.m mVar = pu2.m.f330752d;
                    mVar.c().put(chatroomName, new pu2.u(xVar3, selfUserName, adminInfoOrg));
                    if (mVar.b().get(chatroomName) == null) {
                        j1.d().a(5069, mVar);
                        j1.d().a(4713, mVar);
                        j1.d().a(4952, mVar);
                        mVar.b().put(chatroomName, adminInfo2);
                        j1.d().g(new eu2.n(chatroomName));
                        kotlinx.coroutines.l.d(y0.a(kotlinx.coroutines.p1.f293216c), null, null, new pu2.i(chatroomName, adminInfo2, null), 3, null);
                    }
                }
            } else {
                GameChatCommentFooter gameChatCommentFooter = this.H;
                if (gameChatCommentFooter != null && gameChatCommentFooter.getVisibility() != 8) {
                    this.H.setVisibility(8);
                }
                if (this.I.getVisibility() != 0) {
                    this.I.setVisibility(0);
                    ChatroomEnterInfo chatroomEnterInfo = this.f130361s1;
                    com.tencent.mm.game.report.f fVar = com.tencent.mm.game.report.g.f64197a;
                    if (chatroomEnterInfo != null) {
                        JoinConfirmView joinConfirmView2 = this.I;
                        ChatroomData chatroomData2 = this.f130352o;
                        ChatroomUserData chatroomUserData2 = this.f130353p;
                        Lbs lbs = this.f130358r;
                        JumpInfo jumpInfo = this.S;
                        joinConfirmView2.getClass();
                        joinConfirmView2.removeAllViews();
                        JoinRoomExternalConfirmView joinRoomExternalConfirmView = new JoinRoomExternalConfirmView(joinConfirmView2.getContext(), null);
                        joinRoomExternalConfirmView.f130595e = joinConfirmView2.f130593e;
                        joinRoomExternalConfirmView.f130594d = joinConfirmView2.f130592d;
                        joinConfirmView2.addView(joinRoomExternalConfirmView);
                        fVar.n(0L, 1L, 1L, joinRoomExternalConfirmView.f130595e, joinRoomExternalConfirmView.f130594d, chatroomEnterInfo.report_str);
                        gu2.g gVar = joinRoomExternalConfirmView.f130596f;
                        gVar.f256143d.setText(chatroomEnterInfo.title);
                        LinkedList<ContentBlock> content_list = chatroomEnterInfo.content_list;
                        kotlin.jvm.internal.o.f(content_list, "content_list");
                        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                        Iterator<ContentBlock> it5 = content_list.iterator();
                        int length = 0;
                        while (it5.hasNext()) {
                            ContentBlock next = it5.next();
                            if (!x8.K0(next.content)) {
                                Color color = next.color;
                                String str6 = color != null ? color.dark_color : null;
                                if (str6 == null) {
                                    str6 = "";
                                }
                                Integer numL = y.l(str6);
                                if (numL == null) {
                                    numL = Integer.valueOf(joinRoomExternalConfirmView.getContext().getResources().getColor(R.color.BW_100_Alpha_0_8));
                                }
                                spannableStringBuilder.append((CharSequence) next.content);
                                spannableStringBuilder.setSpan(new ForegroundColorSpan(numL.intValue()), length, next.content.length() + length, 33);
                                length = spannableStringBuilder.length();
                            }
                        }
                        gVar.f256142c.setText(spannableStringBuilder);
                        UserEnterOption userEnterOption = chatroomEnterInfo.user_enter_option;
                        if (userEnterOption != null) {
                            aw2.v vVar = new aw2.v();
                            vVar.f10146e = true;
                            aw2.y.a().e(gVar.f256147h, userEnterOption.avatar, vVar.a(), null);
                            gVar.f256146g.setText(userEnterOption.option_desc);
                        }
                        String str7 = chatroomEnterInfo.buttom_desc;
                        Button button = gVar.f256145f;
                        button.setText(str7);
                        button.setOnClickListener(new p3(chatroomData2, chatroomUserData2, joinRoomExternalConfirmView, chatroomEnterInfo, lbs, jumpInfo));
                        BackgroundInfo backgroundInfo = chatroomEnterInfo.background_info;
                        if (backgroundInfo != null) {
                            Drawable background = gVar.f256144e.getBackground();
                            kotlin.jvm.internal.o.e(background, "null cannot be cast to non-null type android.graphics.drawable.GradientDrawable");
                            GradientDrawable gradientDrawable = (GradientDrawable) background;
                            Color color2 = backgroundInfo.color;
                            gradientDrawable.setColor(y.k(color2 != null ? color2.dark_color : null, R.color.a0));
                            joinRoomExternalConfirmView.postDelayed(new s3(backgroundInfo, joinRoomExternalConfirmView), 200L);
                        }
                    } else {
                        JoinConfirmView joinConfirmView3 = this.I;
                        String str8 = this.f130356q;
                        ChatroomData chatroomData3 = this.f130352o;
                        ChatroomUserData chatroomUserData3 = this.f130353p;
                        Lbs lbs2 = this.f130358r;
                        JumpInfo jumpInfo2 = this.S;
                        ChatroomExternInfo chatroomExternInfo = this.V;
                        joinConfirmView3.removeAllViews();
                        JoinChatRoomConfirmView joinChatRoomConfirmView = new JoinChatRoomConfirmView(joinConfirmView3.getContext());
                        joinChatRoomConfirmView.f130586f = joinConfirmView3.f130593e;
                        joinChatRoomConfirmView.f130585e = joinConfirmView3.f130592d;
                        joinConfirmView3.addView(joinChatRoomConfirmView);
                        if (chatroomData3 != null && !x8.K0(str8) && chatroomUserData3 != null) {
                            joinChatRoomConfirmView.setVisibility(0);
                            LinkedList<RestrictRule> linkedList3 = chatroomData3.rule_list;
                            if (x8.L0(linkedList3)) {
                                joinChatRoomConfirmView.f130587g.setVisibility(8);
                            } else {
                                joinChatRoomConfirmView.f130587g.setVisibility(0);
                                joinChatRoomConfirmView.post(new o3(joinChatRoomConfirmView, linkedList3.size() > 0 ? joinChatRoomConfirmView.b(linkedList3.get(0)) : null, linkedList3.size() > 1 ? joinChatRoomConfirmView.b(linkedList3.get(1)) : null));
                            }
                            x05.a.a(joinChatRoomConfirmView.f130590m, str8);
                            GradientDrawable gradientDrawable2 = (GradientDrawable) joinChatRoomConfirmView.f130589i.getBackground();
                            if (chatroomData3.can_join) {
                                if (!chatroomUserData3.is_authorized && jumpInfo2 != null && !x8.K0(jumpInfo2.jump_url)) {
                                    p1.e(s1.class, jumpInfo2.jump_url, null);
                                }
                                fVar.m(0L, 1L, 1L, joinChatRoomConfirmView.f130586f, joinChatRoomConfirmView.f130585e);
                                joinChatRoomConfirmView.f130591n.setText(R.string.g6o);
                                gradientDrawable2.setColor(joinChatRoomConfirmView.f130584d.getResources().getColor(R.color.ae));
                                joinChatRoomConfirmView.f130589i.setTextColor(joinChatRoomConfirmView.f130584d.getResources().getColor(R.color.BW_BG_100));
                                joinChatRoomConfirmView.f130589i.setClickable(true);
                                joinChatRoomConfirmView.f130589i.setOnClickListener(new n3(joinChatRoomConfirmView, chatroomUserData3, chatroomData3, lbs2, jumpInfo2));
                            } else {
                                fVar.m(0L, 1L, 2L, joinChatRoomConfirmView.f130586f, joinChatRoomConfirmView.f130585e);
                                if (chatroomExternInfo == null || x8.K0(chatroomExternInfo.cannot_join_reason)) {
                                    joinChatRoomConfirmView.f130591n.setText(R.string.g6p);
                                } else {
                                    joinChatRoomConfirmView.f130591n.setText(chatroomExternInfo.cannot_join_reason);
                                }
                                gradientDrawable2.setColor(joinChatRoomConfirmView.f130584d.getResources().getColor(R.color.rl));
                                joinChatRoomConfirmView.f130589i.setTextColor(joinChatRoomConfirmView.f130584d.getResources().getColor(R.color.BW_100_Alpha_0_2));
                                joinChatRoomConfirmView.f130589i.setClickable(false);
                            }
                        }
                    }
                }
                this.f130373y.setVisibility(8);
                String str9 = this.f130348i;
                bu2.g gVarE2 = y.e(str9);
                gVarE2.f18036a = true;
                ((HashMap) bu2.n.f18075a).put(str9, gVarE2);
            }
            PremadeCardInfo premadeCardInfo = realtimeControlInfo2.premade_card_info;
            if (premadeCardInfo != null && premadeCardInfo.team_icon_info != null) {
                Z6();
                this.K.setText(realtimeControlInfo2.premade_card_info.team_icon_info.desc);
                PremadeCardInfo premadeCardInfo2 = realtimeControlInfo2.premade_card_info;
                this.X = premadeCardInfo2.team_icon_info.jump_info;
                String str10 = premadeCardInfo2.premade_info;
                this.W = str10;
                ChatRoomStateView chatRoomStateView = this.B;
                if (chatRoomStateView != null) {
                    chatRoomStateView.setPremadeCardInfo(str10);
                }
                ChatChannelPage chatChannelPage = this.C;
                if (chatChannelPage != null) {
                    chatChannelPage.setPremadeCardInfo(this.W);
                }
            }
            ChatroomBanAction chatroomBanAction = realtimeControlInfo2.chatroom_ban_action;
            if (chatroomBanAction == null || (banAction = chatroomBanAction.ban_action) == null || banAction.type != 1) {
                z16 = false;
            } else {
                str3 = banAction.desc;
                z16 = true;
            }
            UserBanAction userBanAction = realtimeControlInfo2.user_ban_action;
            if (userBanAction == null || (linkedList = userBanAction.ban_action_list) == null) {
                z17 = false;
            } else {
                Iterator<BanAction> it6 = linkedList.iterator();
                z17 = false;
                while (it6.hasNext()) {
                    BanAction next2 = it6.next();
                    if (next2.type == 3) {
                        if (!z16) {
                            str3 = next2.desc;
                        }
                        z17 = true;
                    }
                }
            }
            if (z16 || z17) {
                this.f130374y0 = false;
                Q6(str3);
            } else {
                this.f130374y0 = true;
                R6();
            }
            this.H.setShowCustom(realtimeControlInfo2.enable_custom_emoji);
        }
    }

    public final void Y6() {
        View view = this.L;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(0);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/game/chatroom/ui/GameChatRoomUI", "showPanelEntrance", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/game/chatroom/ui/GameChatRoomUI", "showPanelEntrance", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        this.f130367v1 = true;
    }

    public final void Z6() {
        View view = this.f130346J;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(0);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/game/chatroom/ui/GameChatRoomUI", "showRightBottom", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/game/chatroom/ui/GameChatRoomUI", "showRightBottom", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        this.f130365u1 = true;
    }

    public final bu2.j a7(int i16, int i17, MsgOptions msgOptions, MsgContent msgContent, boolean z16, boolean z17, String str) {
        com.tencent.mm.plugin.game.chatroom.channel.a aVar;
        bu2.j jVar = str != null ? (bu2.j) ((HashMap) nu2.g.f314755b).get(str) : null;
        if (jVar == null) {
            jVar = new bu2.j();
        }
        jVar.f18051a = this.f130356q;
        jVar.f18052b = this.f130348i;
        jVar.f18053c = i16;
        jVar.f18055e = i17;
        if (msgOptions != null) {
            jVar.f18056f = msgOptions;
            if (!x8.L0(msgOptions.at_list) && jVar.f18056f.at_list.contains(getString(R.string.a6l))) {
                String chatroomName = this.f130348i;
                kotlin.jvm.internal.o.g(chatroomName, "chatroomName");
                long jCurrentTimeMillis = System.currentTimeMillis();
                vt2.t1 t1Var = (vt2.t1) n0.c(vt2.t1.class);
                String strConcat = chatroomName.concat("atAllTime");
                byte[] bArr = new byte[8];
                for (int i18 = 0; i18 < 8; i18++) {
                    bArr[i18] = (byte) ((jCurrentTimeMillis >> (i18 * 8)) & 255);
                }
                ((com.tencent.mm.plugin.game.s1) t1Var).da(strConcat, bArr);
            }
        }
        if (msgContent != null) {
            jVar.f18057g = msgContent;
        }
        eu2.t tVar = new eu2.t(jVar);
        if (z16) {
            j1.d().g(tVar);
        }
        if (z17 && (aVar = this.C.f130323m) != null) {
            Iterator it = ((ArrayList) aVar.f130337m).iterator();
            while (it.hasNext()) {
                ChatChannelFragment chatChannelFragment = (ChatChannelFragment) it.next();
                GameChatListView gameChatListView = chatChannelFragment.f130301e;
                if (gameChatListView != null && chatChannelFragment.f130307n) {
                    ((ConcurrentHashMap) gameChatListView.Y1.f130763h).put(jVar.f18054d, jVar);
                    ChatroomMsgPack chatroomMsgPack = new ChatroomMsgPack();
                    chatroomMsgPack.msg_type = jVar.f18053c;
                    chatroomMsgPack.from_username = jVar.f18051a;
                    chatroomMsgPack.cli_msg_id = jVar.f18054d;
                    chatroomMsgPack.send_time = System.currentTimeMillis() / 1000;
                    chatroomMsgPack.msg_content = jVar.f18057g;
                    MsgOptions msgOptions2 = jVar.f18056f;
                    if (msgOptions2 == null) {
                        msgOptions2 = new MsgOptions();
                    }
                    int i19 = gameChatListView.f130555c2;
                    on0.l lVar = y.f18087a;
                    long j16 = (i19 << 4) | 1;
                    byte[] bArr2 = new byte[8];
                    for (int i26 = 0; i26 < 8; i26++) {
                        bArr2[i26] = (byte) (j16 >> (i26 * 8));
                    }
                    byte[] bArr3 = new byte[8];
                    for (int i27 = 0; i27 < 8; i27++) {
                        bArr3[i27] = bArr2[7 - i27];
                    }
                    msgOptions2.cli_local_data = new com.tencent.mm.protobuf.g(bArr3, 0, 8);
                    chatroomMsgPack.msg_options = msgOptions2;
                    chatroomMsgPack.channel_id = jVar.f18055e;
                    gameChatListView.f130555c2++;
                    LinkedList linkedList = new LinkedList();
                    linkedList.add(chatroomMsgPack);
                    gameChatListView.m1(linkedList, 5, null);
                }
            }
        }
        return jVar;
    }

    @Override // com.tencent.mm.ui.MMFragmentActivity, androidx.appcompat.app.AppCompatActivity, androidx.core.app.ComponentActivity, android.app.Activity, android.view.Window.Callback
    public boolean dispatchKeyEvent(KeyEvent keyEvent) {
        this.H.f(keyEvent);
        return super.dispatchKeyEvent(keyEvent);
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.bf2;
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i16, int i17, Intent intent) {
        c cVar;
        super.onActivityResult(i16, i17, intent);
        if (i16 == 11) {
            j1.d().g(new eu2.c(this.f130348i, this.f130358r, this.f130359r1));
            return;
        }
        if (i16 == 12) {
            JumpInfo jumpInfo = this.T;
            if (jumpInfo == null || x8.K0(jumpInfo.jump_url)) {
                return;
            }
            p1.e(s1.class, this.T.jump_url, null);
            return;
        }
        if (i16 == 13) {
            JumpInfo jumpInfo2 = this.U;
            if (jumpInfo2 == null || x8.K0(jumpInfo2.jump_url)) {
                return;
            }
            p1.e(s1.class, this.U.jump_url, null);
            return;
        }
        if (i16 != 14) {
            if (i16 != 15 || (cVar = this.f130375y1) == null) {
                return;
            }
            cVar.f130432d = System.currentTimeMillis();
            cVar.f130430b = false;
            return;
        }
        Map map = nu2.g.f314754a;
        if (intent == null) {
            return;
        }
        ArrayList<String> stringArrayListExtra = intent.getStringArrayListExtra("CropImage_OutputPath_List");
        if (stringArrayListExtra == null || stringArrayListExtra.size() <= 0) {
            m2.e("MicroMsg.SendImgUtil", "send image list is null or nil", null);
            return;
        }
        if (stringArrayListExtra.size() == 0) {
            m2.e("MicroMsg.SendImgUtil", "filelist is empty!", null);
            return;
        }
        if (intent.getBooleanExtra("CropImage_Compress_Img", true)) {
            g0.INSTANCE.c(11095, 1);
        } else {
            g0.INSTANCE.c(11095, 0);
        }
        final int intExtra = intent.getIntExtra("CropImage_rotateCount", 0);
        final ArrayList arrayList = new ArrayList();
        Iterator<String> it = stringArrayListExtra.iterator();
        while (it.hasNext()) {
            String next = it.next();
            if (next != null && !next.equals("") && w6.k(next)) {
                arrayList.add(next);
            }
        }
        if (arrayList.size() > 0) {
            ((t0) t0.f344539d).g(new Runnable() { // from class: nu2.g$$a
                /* JADX WARN: Multi-variable type inference failed */
                /* JADX WARN: Removed duplicated region for block: B:25:0x00ea  */
                /* JADX WARN: Removed duplicated region for block: B:31:0x0100  */
                /* JADX WARN: Removed duplicated region for block: B:39:0x0137  */
                /* JADX WARN: Removed duplicated region for block: B:45:0x014b  */
                @Override // java.lang.Runnable
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct code enable 'Show inconsistent code' option in preferences
                */
                public final void run() {
                    /*
                        Method dump skipped, instructions count: 357
                        To view this dump change 'Code comments level' option to 'DEBUG'
                    */
                    throw new UnsupportedOperationException("Method not decompiled: nu2.g$$a.run():void");
                }
            });
        }
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        boolean z16;
        GameChatCommentFooter gameChatCommentFooter = this.H;
        if (gameChatCommentFooter.getVisibility() == 0) {
            gameChatCommentFooter.setVisibility(8);
            z16 = false;
        } else {
            z16 = true;
        }
        if (z16) {
            T6(true);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:130:0x04a8  */
    @Override // com.tencent.mm.plugin.game.chatroom.ui.GameChatRoomBaseUI, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onCreate(android.os.Bundle r25) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 1407
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.game.chatroom.ui.GameChatRoomUI.onCreate(android.os.Bundle):void");
    }

    @Override // com.tencent.mm.plugin.game.chatroom.ui.GameChatRoomBaseUI, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        m2.j("GameChatRoom.GameChatRoomUI", "onDestroy", null);
        P6();
    }

    @Override // com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        m2.j("GameChatRoom.GameChatRoomUI", "onNewIntent", null);
        on0.l lVar = y.f18087a;
        if (this instanceof GameChatRoomAffinityUI) {
            finish();
            P6();
            ArrayList arrayList = new ArrayList();
            arrayList.add(intent);
            Collections.reverse(arrayList);
            ie0.a.d(this, arrayList.toArray(), "com/tencent/mm/plugin/game/chatroom/ui/GameChatRoomUI", "onNewIntent", "(Landroid/content/Intent;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            startActivity((Intent) arrayList.get(0));
            ie0.a.f(this, "com/tencent/mm/plugin/game/chatroom/ui/GameChatRoomUI", "onNewIntent", "(Landroid/content/Intent;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        }
    }

    @Override // com.tencent.mm.plugin.game.chatroom.ui.GameChatRoomBaseUI, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        mu2.b bVar = mu2.b.f307118d;
        mu2.b.f307119e.f294161o = 2;
        GameChatCommentFooter gameChatCommentFooter = this.H;
        if (gameChatCommentFooter != null) {
            ChatFooterPanel chatFooterPanel = gameChatCommentFooter.f130541r;
            if (chatFooterPanel != null) {
                chatFooterPanel.h();
            }
            r7 r7Var = gameChatCommentFooter.f130542s;
            if (r7Var != null) {
                ((c9) r7Var).d();
            }
            gameChatCommentFooter.f130536m.onPause();
        }
        c cVar = this.f130375y1;
        if (cVar != null) {
            cVar.f130431c = true;
        }
    }

    @Override // com.tencent.mm.plugin.game.chatroom.ui.GameChatRoomBaseUI, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        mu2.b bVar = mu2.b.f307118d;
        mu2.b.f307119e.f294161o = 1;
        GameChatCommentFooter gameChatCommentFooter = this.H;
        if (gameChatCommentFooter != null) {
            ChatFooterPanel chatFooterPanel = gameChatCommentFooter.f130541r;
            if (chatFooterPanel != null && chatFooterPanel.getVisibility() == 0) {
                gameChatCommentFooter.f130541r.i();
            }
            if (gameChatCommentFooter.f130543t == 0) {
                gameChatCommentFooter.postDelayed(new com.tencent.mm.plugin.game.chatroom.view.b2(gameChatCommentFooter), 200L);
            }
        }
        ChatChannelPage chatChannelPage = this.C;
        if (chatChannelPage != null && chatChannelPage.f130322i != null) {
            chatChannelPage.postDelayed(new com.tencent.mm.plugin.game.chatroom.channel.e(chatChannelPage), 1000L);
        }
        c cVar = this.f130375y1;
        if (cVar != null) {
            cVar.f130431c = false;
        }
    }

    @Override // com.tencent.mm.hellhoundlib.activities.HellActivity, com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, n1 n1Var) throws JSONException, Resources.NotFoundException {
        ChatroomData chatroomData;
        int i18;
        String str2;
        JumpInfo jumpInfo;
        JumpInfo jumpInfo2;
        RobotInfo robotInfo;
        int type = n1Var.getType();
        if (type != 4391) {
            if (type == 4993) {
                eu2.t tVar = (eu2.t) n1Var;
                ChatroomMsgPack chatroomMsgPack = ((SendChatroomMsgRequest) tVar.f224045e.f66620a.f66594a).msg_pack;
                String str3 = chatroomMsgPack != null ? chatroomMsgPack.cli_msg_id : "";
                if (i16 == 0 && i17 == 0) {
                    com.tencent.mm.plugin.game.chatroom.channel.a aVar = this.C.f130323m;
                    if (aVar != null) {
                        Iterator it = ((ArrayList) aVar.f130337m).iterator();
                        while (it.hasNext()) {
                            GameChatListView gameChatListView = ((ChatChannelFragment) it.next()).f130301e;
                            if (gameChatListView != null) {
                                i3 i3Var = gameChatListView.Y1;
                                i3Var.I(str3, 0);
                                ((ConcurrentHashMap) i3Var.f130763h).remove(str3);
                            }
                        }
                    }
                } else {
                    com.tencent.mm.plugin.game.chatroom.channel.a aVar2 = this.C.f130323m;
                    if (aVar2 != null) {
                        Iterator it5 = ((ArrayList) aVar2.f130337m).iterator();
                        while (it5.hasNext()) {
                            GameChatListView gameChatListView2 = ((ChatChannelFragment) it5.next()).f130301e;
                            if (gameChatListView2 != null) {
                                gameChatListView2.Y1.I(str3, 2);
                            }
                        }
                    }
                }
                SendChatroomMsgResponse sendChatroomMsgResponse = (SendChatroomMsgResponse) tVar.f224045e.f66621b.f66604a;
                if (x8.K0(sendChatroomMsgResponse.send_notice)) {
                    return;
                }
                r1 r1Var = new r1(this.f130347h);
                r1Var.g(sendChatroomMsgResponse.send_notice);
                r1Var.a(false);
                r1Var.n(this.f130347h.getString(R.string.vi));
                r1Var.l(new t1() { // from class: com.tencent.mm.plugin.game.chatroom.ui.GameChatRoomUI.3
                    public AnonymousClass3() {
                    }

                    @Override // com.tencent.mm.ui.widget.dialog.t1
                    public void a(boolean z16, String str4) {
                        GameChatRoomUI.this.R = false;
                    }
                });
                r1Var.p(true);
                r1Var.o();
                return;
            }
            if (type != 4897) {
                if (type == 4596) {
                    s.e.a(n1Var);
                    throw null;
                }
                if (type == 5072) {
                    com.tencent.mm.protobuf.f fVar = ((eu2.f) n1Var).f224006e.f66621b.f66604a;
                    kotlin.jvm.internal.o.e(fVar, "null cannot be cast to non-null type com.tencent.mm.plugin.game.autogen.chatroom.GetChatroomPanelResponse");
                    this.f130363t1 = ((GetChatroomPanelResponse) fVar).chatroom_panel;
                    this.L.setOnClickListener(new View.OnClickListener() { // from class: com.tencent.mm.plugin.game.chatroom.ui.GameChatRoomUI.17
                        public AnonymousClass17() {
                        }

                        @Override // android.view.View.OnClickListener
                        public void onClick(View view) throws JSONException {
                            ArrayList arrayList = new ArrayList();
                            arrayList.add(view);
                            Object[] array = arrayList.toArray();
                            arrayList.clear();
                            ie0.a.b("com/tencent/mm/plugin/game/chatroom/ui/GameChatRoomUI$17", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
                            GameChatRoomUI gameChatRoomUI = GameChatRoomUI.this;
                            new ChatRoomPanelController(gameChatRoomUI.f130347h, gameChatRoomUI.f130362t, gameChatRoomUI.f130360s).b(gameChatRoomUI.f130363t1);
                            com.tencent.mm.game.report.f fVar2 = com.tencent.mm.game.report.g.f64197a;
                            fVar2.b(3L, 2L, gameChatRoomUI.f130362t, gameChatRoomUI.f130360s);
                            com.tencent.mm.game.report.f.i(fVar2, 1324L, 0L, 1L, 0L, gameChatRoomUI.f130362t, gameChatRoomUI.f130360s, com.tencent.mm.game.report.g.f64199c, 0L, "", "", 0, 1024, null);
                            ie0.a.h(this, "com/tencent/mm/plugin/game/chatroom/ui/GameChatRoomUI$17", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
                        }
                    });
                    if (this.f130363t1 != null) {
                        aw2.y.a().e(this.M, this.f130363t1.panel_icon, null, null);
                        this.N.setText(this.f130363t1.panel_text);
                        if (this.D.isClickable()) {
                            Y6();
                            com.tencent.mm.game.report.g.f64197a.b(3L, 1L, this.f130362t, this.f130360s);
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            }
            JoinChatroomResponse joinChatroomResponse = (JoinChatroomResponse) ((eu2.o) n1Var).f224030e.f66621b.f66604a;
            if (i16 != 0 || i17 != 0) {
                String string = a3.f181964e.getString(R.string.axt);
                if (joinChatroomResponse != null && !x8.K0(joinChatroomResponse.errmsg)) {
                    string = joinChatroomResponse.errmsg;
                }
                u7.g(this.f130347h, string);
                if (this.I.getVisibility() == 8) {
                    j1.d().g(new eu2.c(this.f130348i, this.f130358r, this.f130359r1));
                }
                JumpInfo jumpInfo3 = joinChatroomResponse.chatroom_full_jump_info;
                if (jumpInfo3 != null) {
                    y.h(this.f130347h, jumpInfo3);
                    return;
                }
                return;
            }
            if (joinChatroomResponse.need_jump_create_account) {
                y.i(this.f130347h, joinChatroomResponse.create_account_jump_info, 11, null);
                j1.d().g(new eu2.c(this.f130348i, this.f130358r, this.f130359r1));
                return;
            }
            u7.h(this.f130347h, a3.f181964e.getString(R.string.axu));
            this.I.setVisibility(8);
            j1.d().g(new eu2.c(this.f130348i, this.f130358r, this.f130359r1));
            ChatRoomJoinOrQuitEvent chatRoomJoinOrQuitEvent = new ChatRoomJoinOrQuitEvent();
            c2 c2Var = chatRoomJoinOrQuitEvent.f51384g;
            c2Var.f212458a = 1;
            c2Var.f212459b = this.f130348i;
            chatRoomJoinOrQuitEvent.e();
            return;
        }
        if (i16 == 0 && i17 == 0) {
            GetChatroomBaseInfoResponse getChatroomBaseInfoResponse = (GetChatroomBaseInfoResponse) ((eu2.c) n1Var).f224000e.f66621b.f66604a;
            this.f130353p = getChatroomBaseInfoResponse.current_user_data;
            this.f130352o = getChatroomBaseInfoResponse.current_chatroom_data;
            this.V = getChatroomBaseInfoResponse.extern_info;
            this.C.setChatRoomJumpInfo(getChatroomBaseInfoResponse.jump_info);
            this.f130361s1 = getChatroomBaseInfoResponse.chatroom_enter_info;
            if (this.f130353p == null || (chatroomData = this.f130352o) == null) {
                m2.j("GameChatRoom.GameChatRoomUI", "chatroom data is null", null);
                T6(false);
                return;
            }
            String str4 = chatroomData.chatroom_icon;
            this.f130350m = str4;
            Background background = getChatroomBaseInfoResponse.background;
            if (background == null || (i18 = background.type) == 1) {
                com.tencent.mm.game.report.g.a(10L, this.f130362t, this.f130360s);
                W6(str4, true);
            } else if (i18 == 2) {
                final BgPagInfo bgPagInfo = background.pag_info;
                if (x8.K0(bgPagInfo.pag_url)) {
                    W6(str4, true);
                } else {
                    pu2.d0 d0Var = (pu2.d0) k1.a(this, null).a(pu2.d0.class);
                    String pagUrl = bgPagInfo.pag_url;
                    d0Var.getClass();
                    kotlin.jvm.internal.o.g(pagUrl, "pagUrl");
                    j0 j0Var = new j0();
                    if (pagUrl.length() == 0) {
                        str2 = null;
                    } else {
                        String strD = vj0.b.D();
                        kotlin.jvm.internal.o.d(strD);
                        if (!i0.l(strD, "/", false)) {
                            strD = strD.concat("/");
                        }
                        char[] cArr = z2.f182641a;
                        str2 = strD + "chatroom/res/pag/" + z2.b(pagUrl.getBytes()) + ".pag";
                    }
                    if (up4.a.b(str2)) {
                        j0Var.setValue(new oh5.l(Boolean.TRUE, str2));
                    } else {
                        kotlinx.coroutines.l.d(d1.a(d0Var), (th5.l) d0Var.f330738e.getValue(), null, new pu2.c0(pagUrl, str2, j0Var, null), 2, null);
                    }
                    j0Var.observe(this, new k0() { // from class: com.tencent.mm.plugin.game.chatroom.ui.GameChatRoomUI$$a
                        @Override // androidx.lifecycle.k0
                        public final void onChanged(Object obj) {
                            oh5.l lVar = (oh5.l) obj;
                            int i19 = GameChatRoomUI.H1;
                            GameChatRoomUI gameChatRoomUI = this.f130378d;
                            gameChatRoomUI.getClass();
                            int i26 = bgPagInfo.play_time;
                            if (!((Boolean) lVar.f319907d).booleanValue()) {
                                gameChatRoomUI.W6(gameChatRoomUI.f130350m, true);
                                gameChatRoomUI.f130369w1.setVisibility(8);
                                return;
                            }
                            gameChatRoomUI.f130370x.setVisibility(8);
                            gameChatRoomUI.f130369w1.setVisibility(0);
                            String str5 = (String) lVar.f319908e;
                            if (TextUtils.equals(str5, gameChatRoomUI.f130369w1.getPath())) {
                                return;
                            }
                            gameChatRoomUI.f130369w1.setRepeatCount(i26);
                            gameChatRoomUI.f130369w1.setPath(str5);
                            gameChatRoomUI.f130369w1.setScaleMode(3);
                            gameChatRoomUI.f130369w1.g();
                            com.tencent.mm.game.report.g.a(20L, gameChatRoomUI.f130362t, gameChatRoomUI.f130360s);
                        }
                    });
                }
            } else if (i18 == 3) {
                BgImgInfo bgImgInfo = background.img_info;
                W6(bgImgInfo.img_url, bgImgInfo.need_gaussian_blur);
                if (background.img_info.need_gaussian_blur) {
                    com.tencent.mm.game.report.g.a(31L, this.f130362t, this.f130360s);
                } else {
                    com.tencent.mm.game.report.g.a(30L, this.f130362t, this.f130360s);
                }
            }
            ChatChannelPage chatChannelPage = this.C;
            if (chatChannelPage != null) {
                chatChannelPage.g(this.f130348i, getChatroomBaseInfoResponse.channel_info, false);
            }
            MsgBaseInfo msgBaseInfo = getChatroomBaseInfoResponse.msg_base_info;
            if (msgBaseInfo != null) {
                this.C.setJumpFirstSeq(msgBaseInfo.chatroom_first_seq);
                rd5.u0 u0Var = t0.f344539d;
                AnonymousClass1 anonymousClass1 = new Runnable(this) { // from class: com.tencent.mm.plugin.game.chatroom.ui.GameChatRoomUI.1

                    /* renamed from: d */
                    public final /* synthetic */ GetChatroomBaseInfoResponse f130380d;

                    public AnonymousClass1(final GameChatRoomUI this, GetChatroomBaseInfoResponse getChatroomBaseInfoResponse2) {
                        getChatroomBaseInfoResponse = getChatroomBaseInfoResponse2;
                    }

                    @Override // java.lang.Runnable
                    public void run() {
                        GetChatroomBaseInfoResponse getChatroomBaseInfoResponse2 = getChatroomBaseInfoResponse;
                        if (getChatroomBaseInfoResponse2.msg_base_info.enter_lead_speak_info != null) {
                            NewUserNoticeEvent newUserNoticeEvent = new NewUserNoticeEvent();
                            gl glVar = newUserNoticeEvent.f51881g;
                            glVar.f212937a = 1;
                            EnterLeadSpeakInfo enterLeadSpeakInfo = getChatroomBaseInfoResponse2.msg_base_info.enter_lead_speak_info;
                            glVar.f212938b = enterLeadSpeakInfo.jump_wording;
                            glVar.f212939c = enterLeadSpeakInfo.lead_speak_wording;
                            glVar.f212940d = enterLeadSpeakInfo.disappear_second;
                            newUserNoticeEvent.e();
                        }
                    }
                };
                t0 t0Var = (t0) u0Var;
                t0Var.getClass();
                t0Var.z(anonymousClass1, 1000L, false);
            }
            ChatroomPreloadInfo chatroomPreloadInfo = getChatroomBaseInfoResponse2.preload_info;
            if (chatroomPreloadInfo != null) {
                this.S = chatroomPreloadInfo.preload_create_account_jump_info;
                this.T = chatroomPreloadInfo.preload_profile_jump_info;
                this.U = chatroomPreloadInfo.preload_premade_h5_jump_info;
            }
            if (!x8.L0(getChatroomBaseInfoResponse2.robot_info_list) && (robotInfo = getChatroomBaseInfoResponse2.robot_info_list.get(0)) != null && !x8.K0(robotInfo.username)) {
                GameChatCommentFooter gameChatCommentFooter = this.H;
                if (gameChatCommentFooter != null) {
                    gameChatCommentFooter.setRobotUserName(robotInfo.username);
                }
                this.f130372x1.f330783g = robotInfo.username;
                ((bu2.d) ((du2.g) n0.c(du2.g.class))).aa(robotInfo.username, null);
            }
            JumpInfo jumpInfo4 = this.f130352o.chatroom_member_jump_info;
            ChatRoomStateView chatRoomStateView = this.B;
            if (chatRoomStateView != null) {
                JumpInfo jumpInfo5 = this.T;
                ChatMemberListView chatMemberListView = chatRoomStateView.f130519f;
                chatMemberListView.f130475f2 = jumpInfo5;
                chatMemberListView.f130477h2 = jumpInfo4;
            }
            ChatChannelPage chatChannelPage2 = this.C;
            if (chatChannelPage2 != null) {
                chatChannelPage2.setPreloadInfo(this.T);
            }
            JumpInfo jumpInfo6 = this.T;
            if (jumpInfo6 != null && !x8.K0(jumpInfo6.jump_url)) {
                p1.e(s1.class, this.T.jump_url, null);
            }
            JumpInfo jumpInfo7 = this.U;
            if (jumpInfo7 != null && !x8.K0(jumpInfo7.jump_url)) {
                p1.e(s1.class, this.U.jump_url, null);
            }
            com.tencent.mm.game.report.g.f64199c = this.f130352o.appid;
            this.Z = getChatroomBaseInfoResponse2.chatroom_button;
            this.f130346J.setOnClickListener(new View.OnClickListener() { // from class: com.tencent.mm.plugin.game.chatroom.ui.GameChatRoomUI.2

                /* renamed from: com.tencent.mm.plugin.game.chatroom.ui.GameChatRoomUI$2$1 */
                public class AnonymousClass1 implements m1 {
                    public AnonymousClass1() {
                    }

                    @Override // com.tencent.mm.plugin.game.luggage.m1
                    public void a(boolean z16, boolean z17) throws JSONException {
                        int iH;
                        m2.j("GameChatRoom.GameChatRoomUI", "right bottom, checkPreload,  hasPreload:[%b], result[%b]", Boolean.valueOf(z16), Boolean.valueOf(z17));
                        AnonymousClass2 anonymousClass2 = AnonymousClass2.this;
                        if (z16) {
                            JSONObject jSONObject = new JSONObject();
                            try {
                                jSONObject.put("premade_info", GameChatRoomUI.this.W);
                                jSONObject.put("raw_url", GameChatRoomUI.this.X.jump_url);
                                jSONObject.put("source_id", 1305L);
                            } catch (JSONException unused) {
                            }
                            String strEncode = URLEncoder.encode(jSONObject.toString());
                            GameChatRoomUI gameChatRoomUI = GameChatRoomUI.this;
                            iH = y.i(gameChatRoomUI.f130347h, gameChatRoomUI.U, 13, strEncode);
                            m2.j("GameChatRoom.GameChatRoomUI", "use preload premade url: %s", GameChatRoomUI.this.U.jump_url);
                        } else {
                            GameChatRoomUI gameChatRoomUI2 = GameChatRoomUI.this;
                            iH = y.h(gameChatRoomUI2.f130347h, gameChatRoomUI2.X);
                        }
                        GameChatRoomUI.O6(GameChatRoomUI.this, iH);
                    }
                }

                public AnonymousClass2() {
                }

                @Override // android.view.View.OnClickListener
                public void onClick(View v16) throws JSONException {
                    /*
                        this = this;
                        java.lang.String r0 = "com/tencent/mm/plugin/game/chatroom/ui/GameChatRoomUI$2"
                        java.lang.String r1 = "android/view/View$OnClickListener"
                        java.lang.String r2 = "onClick"
                        java.lang.String r3 = "(Landroid/view/View;)V"
                        java.util.ArrayList r4 = new java.util.ArrayList
                        r4.<init>()
                        r4.add(r7)
                        java.lang.Object[] r5 = r4.toArray()
                        r4.clear()
                        r4 = r6
                        ie0.a.b(r0, r1, r2, r3, r4, r5)
                        com.tencent.mm.plugin.game.chatroom.ui.GameChatRoomUI r7 = com.tencent.mm.plugin.game.chatroom.ui.GameChatRoomUI.this
                        java.lang.String r0 = r7.f130348i
                        bu2.g r0 = bu2.y.e(r0)
                        boolean r0 = r0.f18036a
                        if (r0 != 0) goto L71
                        com.tencent.mm.plugin.game.autogen.chatroom.JumpInfo r0 = r7.X
                        if (r0 == 0) goto L71
                        int r1 = r0.jump_type
                        r2 = 1
                        if (r1 == r2) goto L3b
                        android.content.Context r1 = r7.f130347h
                        int r0 = bu2.y.h(r1, r0)
                        com.tencent.mm.plugin.game.chatroom.ui.GameChatRoomUI.O6(r7, r0)
                        goto L71
                    L3b:
                        com.tencent.mm.plugin.game.autogen.chatroom.JumpInfo r0 = r7.U
                        if (r0 == 0) goto L66
                        java.lang.String r0 = r0.jump_url
                        boolean r0 = com.tencent.mm.sdk.platformtools.x8.K0(r0)
                        if (r0 != 0) goto L66
                        com.tencent.mm.plugin.game.autogen.chatroom.JumpInfo r0 = r7.U
                        java.lang.String r0 = r0.preload_id
                        if (r0 != 0) goto L4f
                        java.lang.String r0 = ""
                    L4f:
                        com.tencent.mm.plugin.game.autogen.chatroom.JumpInfo r1 = r7.X
                        java.lang.String r1 = r1.preload_id
                        boolean r0 = r0.equals(r1)
                        if (r0 == 0) goto L66
                        com.tencent.mm.plugin.game.autogen.chatroom.JumpInfo r7 = r7.U
                        java.lang.String r7 = r7.jump_url
                        com.tencent.mm.plugin.game.chatroom.ui.GameChatRoomUI$2$1 r0 = new com.tencent.mm.plugin.game.chatroom.ui.GameChatRoomUI$2$1
                        r0.<init>()
                        com.tencent.mm.plugin.game.luggage.p1.a(r7, r0)
                        goto L71
                    L66:
                        android.content.Context r0 = r7.f130347h
                        com.tencent.mm.plugin.game.autogen.chatroom.JumpInfo r1 = r7.X
                        int r0 = bu2.y.h(r0, r1)
                        com.tencent.mm.plugin.game.chatroom.ui.GameChatRoomUI.O6(r7, r0)
                    L71:
                        java.lang.String r7 = "onClick"
                        java.lang.String r0 = "(Landroid/view/View;)V"
                        java.lang.String r1 = "com/tencent/mm/plugin/game/chatroom/ui/GameChatRoomUI$2"
                        java.lang.String r2 = "android/view/View$OnClickListener"
                        ie0.a.h(r6, r1, r2, r7, r0)
                        return
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.game.chatroom.ui.GameChatRoomUI.AnonymousClass2.onClick(android.view.View):void");
                }
            });
            ChatroomButton chatroomButton = this.Z;
            if (chatroomButton == null || (jumpInfo2 = chatroomButton.button_jump_info) == null) {
                V6();
            } else {
                this.X = jumpInfo2;
                Z6();
            }
            String str5 = this.f130353p.username;
            this.f130356q = str5;
            GameChatCommentFooter gameChatCommentFooter2 = this.H;
            if (gameChatCommentFooter2 != null) {
                gameChatCommentFooter2.setHostUserName(str5);
            }
            ((bu2.d) ((du2.g) n0.c(du2.g.class))).ma(this.f130353p);
            du2.h hVarFa = ((bu2.d) ((du2.g) n0.c(du2.g.class))).fa(this.f130356q);
            if (hVarFa != null) {
                this.C.setHostContact(hVarFa);
                this.H.setCanAtAll(((hu2.e) hVarFa).field_canAtAll);
            }
            TextView textView = this.f130376z;
            x90.x xVar = (x90.x) n0.c(x90.x.class);
            String str6 = this.f130352o.room_name;
            ((w90.e) xVar).getClass();
            textView.setText(a0.i(this, str6));
            ku2.f fVar2 = this.P;
            if (!fVar2.f294167f) {
                String str7 = this.f130348i;
                synchronized (fVar2) {
                    fVar2.f294167f = true;
                    m2.j("GameChatRoom.ReceiveChatRoomMsgKeepAliveService", "startKeepAlive chatroomName\uff1a%s, seq: %d", str7, 0L);
                    j1.d().a(4302, fVar2);
                    fVar2.a(str7, 0L, "");
                }
            }
            ku2.b bVar = this.Q;
            if (!bVar.f294149f) {
                String str8 = this.f130348i;
                synchronized (bVar) {
                    bVar.f294149f = true;
                    m2.j("GameChatRoom.GetChatRoomRealtimeInfoKeepAliveService", "startKeepAlive chatroomName\uff1a%s, version: %s", str8, "");
                    j1.d().a(4316, bVar);
                    bVar.a(str8, "");
                }
            }
            X6(getChatroomBaseInfoResponse2.control_info);
            FirstEnterNotify firstEnterNotify = getChatroomBaseInfoResponse2.first_enter_notify;
            if (firstEnterNotify == null || (jumpInfo = firstEnterNotify.jump_info) == null) {
                return;
            }
            y.h(this.f130347h, jumpInfo);
        }
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStart() {
        super.onStart();
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onStop() {
        super.onStop();
    }

    /* JADX WARN: Removed duplicated region for block: B:369:0x02cb  */
    @Override // du2.e
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void s3(bu2.i r18, com.tencent.mm.protobuf.f r19) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 800
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.game.chatroom.ui.GameChatRoomUI.s3(bu2.i, com.tencent.mm.protobuf.f):void");
    }

    @Override // com.tencent.mm.ui.MMActivity
    public void setActionbarColor(int i16) {
        super.setActionbarColor(i16);
        View view = this.A1;
        if (view != null) {
            view.setBackgroundColor(getWindow().getStatusBarColor());
            s35.n.e(getWindow());
        }
    }

    @Override // com.tencent.mm.ui.MMFragmentActivity
    public boolean supportNavigationSwipeBack() {
        return !getIntent().getBooleanExtra("disable_game_page_swipe", false);
    }
}
