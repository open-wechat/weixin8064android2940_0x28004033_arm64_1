package com.tencent.mm.plugin.game.chatroom.view;

import android.content.Context;
import android.graphics.drawable.GradientDrawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.autogen.mmdata.rpt.GameChatRoomReportStruct;
import com.tencent.mm.plugin.game.autogen.chatroom.ChatroomData;
import com.tencent.mm.plugin.game.autogen.chatroom.ChatroomRecInfo;
import com.tencent.mm.plugin.game.autogen.chatroom.ChatroomTag;
import com.tencent.mm.plugin.game.autogen.chatroom.ChattingInfo;
import com.tencent.mm.plugin.game.autogen.chatroom.Lbs;
import com.tencent.mm.plugin.game.autogen.chatroom.RestrictRule;
import com.tencent.mm.plugin.game.autogen.chatroom.ShowIcon;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.oj;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes9.dex */
public class e1 extends t0 {

    /* renamed from: e */
    public final TextView f130672e;

    /* renamed from: f */
    public final ImageView f130673f;

    /* renamed from: g */
    public final ImageView f130674g;

    /* renamed from: h */
    public final ImageView f130675h;

    /* renamed from: i */
    public final TextView f130676i;

    /* renamed from: m */
    public final TextView f130677m;

    /* renamed from: n */
    public final LinearLayout f130678n;

    /* renamed from: o */
    public final LinearLayout f130679o;

    /* renamed from: p */
    public final LinearLayout f130680p;

    /* renamed from: q */
    public ChatroomData f130681q;

    /* renamed from: r */
    public Lbs f130682r;

    /* renamed from: s */
    public int f130683s;

    /* renamed from: t */
    public long f130684t;

    /* renamed from: u */
    public long f130685u;

    /* renamed from: v */
    public boolean f130686v;

    /* renamed from: w */
    public boolean f130687w;

    /* renamed from: x */
    public final List f130688x;

    /* renamed from: y */
    public Map f130689y;

    public e1(View view) {
        super(view);
        this.f130686v = false;
        this.f130687w = false;
        this.f130688x = new LinkedList();
        this.f130672e = (TextView) view.findViewById(R.id.bg3);
        this.f130673f = (ImageView) view.findViewById(R.id.bg5);
        this.f130677m = (TextView) view.findViewById(R.id.bfu);
        this.f130674g = (ImageView) view.findViewById(R.id.bg0);
        this.f130675h = (ImageView) view.findViewById(R.id.bg6);
        this.f130676i = (TextView) view.findViewById(R.id.bg7);
        this.f130678n = (LinearLayout) view.findViewById(R.id.m1n);
        this.f130679o = (LinearLayout) view.findViewById(R.id.m1o);
        this.f130680p = (LinearLayout) view.findViewById(R.id.nwj);
        view.setOnClickListener(new x0(this, view));
    }

    public static void i(e1 e1Var, int i16) throws JSONException {
        ChatroomData chatroomData = e1Var.f130681q;
        String str = chatroomData == null ? "" : chatroomData.appid;
        String str2 = chatroomData != null ? chatroomData.chatroom_name : "";
        JSONObject jSONObject = new JSONObject();
        ChatroomData chatroomData2 = e1Var.f130681q;
        if (chatroomData2 != null) {
            try {
                jSONObject.put("reportStr", chatroomData2.report_str);
            } catch (Exception unused) {
            }
        }
        if (!e1Var.f130687w) {
            com.tencent.mm.game.report.g.f64197a.k(1002L, e1Var.f130683s, 2L, e1Var.f130686v ? 4L : i16, e1Var.f130684t, e1Var.f130685u, str, str2, jSONObject.toString());
            return;
        }
        long j16 = e1Var.f130683s;
        long j17 = e1Var.f130686v ? 4L : i16;
        long j18 = e1Var.f130684t;
        long j19 = e1Var.f130685u;
        String string = jSONObject.toString();
        GameChatRoomReportStruct gameChatRoomReportStruct = new GameChatRoomReportStruct();
        gameChatRoomReportStruct.f55485d = 11L;
        gameChatRoomReportStruct.f55486e = 1102L;
        gameChatRoomReportStruct.f55487f = j16;
        gameChatRoomReportStruct.f55488g = 2L;
        gameChatRoomReportStruct.f55489h = j17;
        gameChatRoomReportStruct.f55490i = j18;
        gameChatRoomReportStruct.f55491j = j19;
        gameChatRoomReportStruct.f55500s = x8.U(com.tencent.mm.game.report.g.f64200d, 0L);
        gameChatRoomReportStruct.f55502u = gameChatRoomReportStruct.b("session_id", com.tencent.mm.plugin.game.commlib.util.i.b().getString("session_id"), true);
        gameChatRoomReportStruct.f55503v = System.currentTimeMillis();
        gameChatRoomReportStruct.q(str);
        gameChatRoomReportStruct.p(str2);
        gameChatRoomReportStruct.f55499r = gameChatRoomReportStruct.b("ExternInfo", string != null ? URLEncoder.encode(string) : null, true);
        gameChatRoomReportStruct.k();
    }

    @Override // com.tencent.mm.plugin.game.chatroom.view.t0
    public void h(fu2.a aVar, Lbs lbs, int i16, long j16, long j17, List list) {
        if (aVar.f233637b instanceof ChatroomRecInfo) {
            this.f130687w = aVar.f233638c;
            if (list != null) {
                ((LinkedList) this.f130688x).addAll(list);
            }
            ChatroomRecInfo chatroomRecInfo = (ChatroomRecInfo) aVar.f233637b;
            this.f130682r = lbs;
            this.f130683s = i16;
            this.f130684t = j16;
            this.f130685u = j17;
            this.itemView.setTag(chatroomRecInfo);
            ChatroomData chatroomData = chatroomRecInfo.chatroom_data;
            if (chatroomData != null) {
                this.f130681q = chatroomData;
                this.f130672e.setText(chatroomData.room_name);
                aw2.y.a().e(this.f130674g, chatroomRecInfo.chatroom_data.chatroom_icon, null, null);
                boolean z16 = chatroomRecInfo.chatroom_data.is_private;
                ImageView imageView = this.f130673f;
                Context context = this.f130892d;
                TextView textView = this.f130677m;
                if (z16) {
                    textView.setText(R.string.fky);
                    textView.setTextColor(context.getResources().getColor(R.color.a5));
                    imageView.setVisibility(0);
                    textView.setOnClickListener(new y0(this, chatroomRecInfo, lbs));
                } else {
                    textView.setText(R.string.fl0);
                    imageView.setVisibility(8);
                    textView.setOnClickListener(new z0(this, chatroomRecInfo, lbs));
                }
                if (chatroomRecInfo.chatroom_data.can_join) {
                    textView.setTextColor(context.getResources().getColor(R.color.a5));
                } else {
                    textView.setTextColor(context.getResources().getColor(R.color.BW_0_Alpha_0_2));
                    textView.setClickable(false);
                    this.f130686v = true;
                }
                LinkedList<RestrictRule> linkedList = chatroomRecInfo.chatroom_data.rule_list;
                boolean zL0 = x8.L0(linkedList);
                LinearLayout linearLayout = this.f130679o;
                ViewGroup viewGroup = this.f130678n;
                if (zL0) {
                    viewGroup.setVisibility(8);
                    linearLayout.setVisibility(8);
                } else {
                    ArrayList arrayList = new ArrayList();
                    for (RestrictRule restrictRule : linkedList) {
                        View viewInflate = LayoutInflater.from(context).inflate(R.layout.ccw, viewGroup, false);
                        TextView textView2 = (TextView) viewInflate.findViewById(R.id.hp2);
                        ImageView imageView2 = (ImageView) viewInflate.findViewById(R.id.hp0);
                        textView2.setText(restrictRule.rule_desc);
                        Integer numL = restrictRule.color != null ? bu2.y.l(oj.C() ? restrictRule.color.dark_color : restrictRule.color.light_color) : null;
                        if (numL == null) {
                            numL = restrictRule.can_pass ? Integer.valueOf(context.getResources().getColor(R.color.al)) : Integer.valueOf(context.getResources().getColor(R.color.FG_2));
                        }
                        textView2.setTextColor(numL.intValue());
                        float fQ = is4.a.q(context);
                        imageView2.getLayoutParams().height = (int) (imageView2.getLayoutParams().height * fQ);
                        imageView2.getLayoutParams().width = (int) (imageView2.getLayoutParams().width * fQ);
                        imageView2.requestLayout();
                        imageView2.setVisibility(0);
                        if (restrictRule.show_icon != null) {
                            boolean zC = oj.C();
                            ShowIcon showIcon = restrictRule.show_icon;
                            String str = zC ? showIcon.dark_icon : showIcon.light_icon;
                            if (x8.K0(str)) {
                                imageView2.setVisibility(8);
                            } else {
                                imageView2.setVisibility(0);
                                aw2.y.a().e(imageView2, str, null, null);
                            }
                        } else if (restrictRule.can_pass) {
                            if (oj.C()) {
                                imageView2.setImageResource(R.raw.chat_room_rule_pass_dark);
                            } else {
                                imageView2.setImageResource(R.raw.chat_room_rule_pass_light);
                            }
                        } else if (oj.C()) {
                            imageView2.setImageResource(R.raw.chat_room_rule_reject_dark);
                        } else {
                            imageView2.setImageResource(R.raw.chat_room_rule_reject_light);
                        }
                        viewInflate.measure(0, 0);
                        arrayList.add(viewInflate);
                    }
                    viewGroup.setVisibility(0);
                    linearLayout.setVisibility(0);
                    d1 d1Var = (d1) this.f130689y.get(chatroomRecInfo);
                    LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) viewGroup.getLayoutParams();
                    LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) linearLayout.getLayoutParams();
                    if (d1Var != null) {
                        int i17 = d1Var.f130660a;
                        if (i17 != 0) {
                            layoutParams.height = i17;
                        } else {
                            layoutParams.height = 0;
                        }
                        int i18 = d1Var.f130661b;
                        if (i18 != 0) {
                            layoutParams2.height = i18;
                        } else {
                            layoutParams2.height = 0;
                        }
                    } else {
                        layoutParams.height = -2;
                        layoutParams2.height = -2;
                    }
                    viewGroup.setLayoutParams(layoutParams);
                    linearLayout.setLayoutParams(layoutParams2);
                    viewGroup.removeAllViews();
                    linearLayout.removeAllViews();
                    viewGroup.post(new b1(this, chatroomRecInfo, arrayList));
                }
                LinkedList<ChatroomTag> linkedList2 = chatroomRecInfo.chatroom_data.chatroom_tag_list;
                boolean zL02 = x8.L0(linkedList2);
                LinearLayout linearLayout2 = this.f130680p;
                if (zL02) {
                    linearLayout2.setVisibility(8);
                } else {
                    linearLayout2.setVisibility(0);
                    ArrayList arrayList2 = new ArrayList();
                    for (ChatroomTag chatroomTag : linkedList2) {
                        View viewInflate2 = LayoutInflater.from(context).inflate(R.layout.ccx, (ViewGroup) linearLayout2, false);
                        TextView textView3 = (TextView) viewInflate2.findViewById(R.id.hp4);
                        ImageView imageView3 = (ImageView) viewInflate2.findViewById(R.id.hp3);
                        textView3.setText(chatroomTag.desc);
                        Integer numL2 = chatroomTag.color != null ? bu2.y.l(oj.C() ? chatroomTag.color.dark_color : chatroomTag.color.light_color) : null;
                        if (numL2 == null) {
                            numL2 = Integer.valueOf(context.getResources().getColor(R.color.FG_0));
                        }
                        textView3.setTextColor(numL2.intValue());
                        float fQ2 = is4.a.q(context);
                        imageView3.getLayoutParams().height = (int) (imageView3.getLayoutParams().height * fQ2);
                        imageView3.getLayoutParams().width = (int) (imageView3.getLayoutParams().width * fQ2);
                        imageView3.requestLayout();
                        if (x8.K0(chatroomTag.icon)) {
                            imageView3.setVisibility(8);
                        } else {
                            imageView3.setVisibility(0);
                            aw2.y.a().e(imageView3, chatroomTag.icon, null, null);
                        }
                        GradientDrawable gradientDrawable = (GradientDrawable) viewInflate2.getBackground();
                        if (gradientDrawable != null) {
                            Integer numL3 = chatroomTag.background_color != null ? bu2.y.l(oj.C() ? chatroomTag.background_color.dark_color : chatroomTag.background_color.light_color) : null;
                            if (numL3 == null) {
                                numL3 = Integer.valueOf(context.getResources().getColor(R.color.b));
                            }
                            gradientDrawable.setColor(numL3.intValue());
                        }
                        viewInflate2.measure(0, 0);
                        if (chatroomTag.tag_jump_info != null) {
                            viewInflate2.setOnClickListener(new a1(this, chatroomTag));
                        }
                        arrayList2.add(viewInflate2);
                    }
                    linearLayout2.post(new c1(this, arrayList2));
                }
            }
            ChattingInfo chattingInfo = chatroomRecInfo.chating_des;
            if (chattingInfo != null) {
                int i19 = chattingInfo.chating_type;
                this.f130676i.setText(chattingInfo.desc);
                boolean zK0 = x8.K0(chatroomRecInfo.chating_des.avator);
                ImageView imageView4 = this.f130675h;
                if (zK0) {
                    imageView4.setVisibility(8);
                } else {
                    aw2.y.a().e(imageView4, chatroomRecInfo.chating_des.avator, null, null);
                    imageView4.setVisibility(0);
                }
            }
        }
    }
}
