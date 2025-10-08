package com.tencent.mm.plugin.game.model;

import com.tencent.mm.plugin.game.autogen.chatroom.HalfScreen;
import com.tencent.mm.sdk.platformtools.da;
import com.tencent.mm.sdk.platformtools.x8;
import gl.n5;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;

/* loaded from: classes9.dex */
public class e1 extends n5 {
    public static final ht4.e0 W2 = n5.initAutoDBInfo(e1.class);
    public int K2;
    public int L2;
    public String M2;
    public String N2;
    public String O2;
    public boolean V1;
    public boolean X1;

    /* renamed from: q2 */
    public String f131858q2;

    /* renamed from: r2 */
    public String f131859r2;

    /* renamed from: s2 */
    public String f131860s2;

    /* renamed from: t2 */
    public String f131861t2;

    /* renamed from: u2 */
    public String f131862u2;

    /* renamed from: v2 */
    public t0 f131863v2;
    public long L1 = 0;
    public boolean M1 = false;
    public String N1 = "";
    public String O1 = "";
    public String P1 = "";
    public String Q1 = "";
    public String R1 = "";
    public String S1 = "";
    public String T1 = "";
    public final LinkedList U1 = new LinkedList();
    public final q0 W1 = new q0();
    public final p0 Y1 = new p0();
    public final HashMap Z1 = new HashMap();

    /* renamed from: a2 */
    public String f131842a2 = "";

    /* renamed from: b2 */
    public int f131843b2 = 0;

    /* renamed from: c2 */
    public String f131844c2 = "";

    /* renamed from: d2 */
    public int f131845d2 = 0;

    /* renamed from: e2 */
    public int f131846e2 = 0;

    /* renamed from: f2 */
    public long f131847f2 = 0;

    /* renamed from: g2 */
    public long f131848g2 = 0;

    /* renamed from: h2 */
    public int f131849h2 = 0;

    /* renamed from: i2 */
    public final h0 f131850i2 = new h0();

    /* renamed from: j2 */
    public String f131851j2 = "";

    /* renamed from: k2 */
    public String f131852k2 = "";

    /* renamed from: l2 */
    public String f131853l2 = "";

    /* renamed from: m2 */
    public String f131854m2 = "";

    /* renamed from: n2 */
    public String f131855n2 = "";

    /* renamed from: o2 */
    public String f131856o2 = "";

    /* renamed from: p2 */
    public String f131857p2 = "";

    /* renamed from: w2 */
    public final s0 f131864w2 = new s0();

    /* renamed from: x2 */
    public final u0 f131865x2 = new u0();

    /* renamed from: y2 */
    public final w0 f131866y2 = new w0();

    /* renamed from: z2 */
    public final o0 f131867z2 = new o0();
    public final d1 A2 = new d1();
    public final a1 B2 = new a1();
    public final c1 C2 = new c1();
    public final z0 D2 = new z0();
    public final n0 E2 = new n0();
    public final y0 F2 = new y0();
    public final l0 G2 = new l0();
    public final k0 H2 = new k0();
    public final List I2 = new ArrayList();
    public final x0 J2 = new x0();
    public boolean P2 = false;
    public float Q2 = 0.5f;
    public boolean R2 = false;
    public int S2 = 0;
    public String T2 = "";
    public boolean U2 = false;
    public boolean V2 = false;

    @Override // gl.n5, ht4.f0
    public ht4.e0 getDBInfo() {
        return W2;
    }

    /* JADX WARN: Type inference failed for: r1v116 */
    /* JADX WARN: Type inference failed for: r1v117, types: [java.lang.Object[], java.lang.String] */
    /* JADX WARN: Type inference failed for: r1v149 */
    /* JADX WARN: Type inference failed for: r1v3 */
    /* JADX WARN: Type inference failed for: r1v69 */
    public void y0() {
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        ?? r16;
        Object obj;
        if (this.M1) {
            return;
        }
        int i16 = this.field_msgType;
        LinkedList linkedList = this.U1;
        a1 a1Var = this.B2;
        String str6 = ".sysmsg.gamecenter.download_type";
        p0 p0Var = this.Y1;
        String str7 = ".username";
        String str8 = "Type not matched";
        String str9 = ".$jump_id";
        String str10 = ".badge_icon";
        if (i16 == 100) {
            if (q1.f131989a == null) {
                q1.f131989a = new q1();
            }
            q1 q1Var = q1.f131989a;
            q1Var.getClass();
            String str11 = ".usericon";
            if (x8.K0(this.field_rawXML)) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.GameNewMessageParser", "msg content is null", null);
                str2 = "msg content is null";
            } else {
                str2 = "msg content is null";
                Map mapC = da.c(this.field_rawXML, "sysmsg", null);
                if (mapC == null || mapC.size() == 0) {
                    str = "Type not matched";
                    obj = null;
                    str3 = "Parse failed";
                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.GameNewMessageParser", str3, null);
                    r16 = obj;
                    str4 = "MicroMsg.GameMessageParser";
                    str5 = "gamecenter";
                } else if ("gamecenter".equalsIgnoreCase((String) mapC.get(".sysmsg.$type"))) {
                    String str12 = (String) mapC.get(".sysmsg.gamecenter.msg_center.$jump_id");
                    if (str12 == null) {
                        str12 = "";
                    }
                    this.f131858q2 = str12;
                    String str13 = (String) mapC.get(".sysmsg.gamecenter.msg_center.user_action_title");
                    if (str13 == null) {
                        str13 = "";
                    }
                    this.f131859r2 = str13;
                    String str14 = (String) mapC.get(".sysmsg.gamecenter.msg_center.first_line_content");
                    if (str14 == null) {
                        str14 = "";
                    }
                    this.f131860s2 = str14;
                    String str15 = (String) mapC.get(".sysmsg.gamecenter.msg_center.second_line.second_line_content");
                    if (str15 == null) {
                        str15 = "";
                    }
                    s0 s0Var = this.f131864w2;
                    s0Var.f132000a = str15;
                    String str16 = (String) mapC.get(".sysmsg.gamecenter.msg_center.second_line.second_line_icon_url");
                    if (str16 == null) {
                        str16 = "";
                    }
                    s0Var.f132001b = str16;
                    String str17 = (String) mapC.get(".sysmsg.gamecenter.msg_center.second_line.$jump_id");
                    if (str17 == null) {
                        str17 = "";
                    }
                    s0Var.f132002c = str17;
                    String str18 = (String) mapC.get(".sysmsg.gamecenter.msg_center.content_pic");
                    if (str18 == null) {
                        str18 = "";
                    }
                    this.f131861t2 = str18;
                    String str19 = (String) mapC.get(".sysmsg.gamecenter.msg_center.content_pic.$jump_id");
                    if (str19 == null) {
                        str19 = "";
                    }
                    this.f131862u2 = str19;
                    if (mapC.get(".sysmsg.gamecenter.msg_center.msg_sender") != null) {
                        t0 t0Var = new t0();
                        this.f131863v2 = t0Var;
                        String str20 = (String) mapC.get(".sysmsg.gamecenter.msg_center.msg_sender.sender_name");
                        if (str20 == null) {
                            str20 = "";
                        }
                        t0Var.f132040a = str20;
                        t0 t0Var2 = this.f131863v2;
                        String str21 = (String) mapC.get(".sysmsg.gamecenter.msg_center.msg_sender.sender_icon");
                        if (str21 == null) {
                            str21 = "";
                        }
                        t0Var2.f132041b = str21;
                        t0 t0Var3 = this.f131863v2;
                        String str22 = (String) mapC.get(".sysmsg.gamecenter.msg_center.msg_sender.badge_icon");
                        if (str22 == null) {
                            str22 = "";
                        }
                        t0Var3.f132042c = str22;
                        t0 t0Var4 = this.f131863v2;
                        String str23 = (String) mapC.get(".sysmsg.gamecenter.msg_center.msg_sender.$jump_id");
                        if (str23 == null) {
                            str23 = "";
                        }
                        t0Var4.f132043d = str23;
                    }
                    linkedList.clear();
                    int i17 = 0;
                    while (true) {
                        String str24 = ".sysmsg.gamecenter.msg_center.userinfo";
                        if (i17 == 0) {
                            str = str8;
                        } else {
                            str = str8;
                            str24 = ".sysmsg.gamecenter.msg_center.userinfo" + i17;
                        }
                        if (!mapC.containsKey(str24)) {
                            break;
                        }
                        q1 q1Var2 = q1Var;
                        a1 a1Var2 = a1Var;
                        v0 v0Var = new v0();
                        String str25 = (String) mapC.get(str24 + ".username");
                        boolean z16 = x8.f182599a;
                        if (str25 == null) {
                            str25 = "";
                        }
                        v0Var.f132055a = str25;
                        String str26 = (String) mapC.get(str24 + ".nickname");
                        if (str26 == null) {
                            str26 = "";
                        }
                        v0Var.f132056b = str26;
                        StringBuilder sb6 = new StringBuilder();
                        sb6.append(str24);
                        String str27 = str11;
                        sb6.append(str27);
                        String str28 = (String) mapC.get(sb6.toString());
                        if (str28 == null) {
                            str28 = "";
                        }
                        v0Var.f132057c = str28;
                        StringBuilder sb7 = new StringBuilder();
                        sb7.append(str24);
                        str11 = str27;
                        String str29 = str10;
                        sb7.append(str29);
                        String str30 = (String) mapC.get(sb7.toString());
                        if (str30 == null) {
                            str30 = "";
                        }
                        v0Var.f132058d = str30;
                        StringBuilder sb8 = new StringBuilder();
                        sb8.append(str24);
                        String str31 = str9;
                        sb8.append(str31);
                        String str32 = (String) mapC.get(sb8.toString());
                        if (str32 == null) {
                            str32 = "";
                        }
                        v0Var.f132059e = str32;
                        linkedList.add(v0Var);
                        i17++;
                        str10 = str29;
                        str9 = str31;
                        str8 = str;
                        q1Var = q1Var2;
                        a1Var = a1Var2;
                    }
                    String str33 = (String) mapC.get(".sysmsg.gamecenter.msg_center.source_info.source_name");
                    boolean z17 = x8.f182599a;
                    if (str33 == null) {
                        str33 = "";
                    }
                    u0 u0Var = this.f131865x2;
                    u0Var.f132045a = str33;
                    x8.O((String) mapC.get(".sysmsg.gamecenter.msg_center.source_info.source_clickable"), 0);
                    String str34 = (String) mapC.get(".sysmsg.gamecenter.msg_center.source_info.$jump_id");
                    if (str34 == null) {
                        str34 = "";
                    }
                    u0Var.f132046b = str34;
                    HashMap map = this.Z1;
                    map.clear();
                    int i18 = 0;
                    while (true) {
                        String str35 = ".sysmsg.gamecenter.jump_info.jump";
                        if (i18 != 0) {
                            str35 = ".sysmsg.gamecenter.jump_info.jump" + i18;
                        }
                        if (!mapC.containsKey(str35)) {
                            break;
                        }
                        String str36 = (String) mapC.get(str35 + ".$id");
                        r0 r0Var = new r0();
                        StringBuilder sb9 = new StringBuilder();
                        sb9.append(str35);
                        q1 q1Var3 = q1Var;
                        sb9.append(".jump_type");
                        int iO = x8.O((String) mapC.get(sb9.toString()), 0);
                        r0Var.f131992d = iO;
                        r0Var.jump_type = iO;
                        String str37 = (String) mapC.get(str35 + ".jump_url");
                        if (str37 == null) {
                            str37 = "";
                        }
                        r0Var.f131993e = str37;
                        r0Var.jump_url = str37;
                        HalfScreen halfScreen = new HalfScreen();
                        StringBuilder sb10 = new StringBuilder();
                        sb10.append(str35);
                        a1 a1Var3 = a1Var;
                        sb10.append(".half_screen.type");
                        halfScreen.type = x8.O((String) mapC.get(sb10.toString()), 0);
                        halfScreen.screen_height_dp = x8.O((String) mapC.get(str35 + ".half_screen.height_dp"), 0);
                        halfScreen.screen_height_percent = x8.K((String) mapC.get(str35 + ".half_screen.height_percent"), 0.0f);
                        r0Var.half_screen = halfScreen;
                        if (!x8.K0(str36)) {
                            map.put(str36, r0Var);
                        }
                        i18++;
                        q1Var = q1Var3;
                        a1Var = a1Var3;
                    }
                    q1Var.n(mapC, this);
                    String str38 = (String) mapC.get(".sysmsg.gamecenter.msg_bubble_info.bubble_icon_url");
                    boolean z18 = x8.f182599a;
                    if (str38 == null) {
                        str38 = "";
                    }
                    p0Var.f131966a = str38;
                    String str39 = (String) mapC.get(".sysmsg.gamecenter.msg_bubble_info.bubble_desc");
                    if (str39 == null) {
                        str39 = "";
                    }
                    p0Var.f131967b = str39;
                    String str40 = (String) mapC.get(".sysmsg.gamecenter.msg_bubble_info.$jump_id");
                    if (str40 == null) {
                        str40 = "";
                    }
                    p0Var.f131968c = str40;
                    q1Var.a(mapC, this);
                    q1Var.h(mapC, this);
                    q1Var.f(mapC, this);
                    String str41 = (String) mapC.get(".sysmsg.gamecenter.display_with_wepkg.$pkg_id");
                    if (str41 == null) {
                        str41 = "";
                    }
                    w0 w0Var = this.f131866y2;
                    w0Var.f132063a = str41;
                    w0Var.f132064b = x8.O((String) mapC.get(".sysmsg.gamecenter.display_with_wepkg"), 0);
                    w0Var.f132065c = x8.U((String) mapC.get(".sysmsg.gamecenter.display_with_wepkg.$always_display_after_time"), 0L);
                    this.f131845d2 = x8.O((String) mapC.get(".sysmsg.gamecenter.wifi_flag"), 0);
                    this.f131846e2 = x8.O((String) mapC.get(".sysmsg.gamecenter.device_flag"), 0);
                    q1Var.e(mapC, this);
                    q1Var.k(mapC, this);
                    q1Var.i(mapC, this);
                    q1Var.j(mapC, this);
                    q1Var.g(mapC, this);
                    q1Var.m(mapC, this);
                    q1Var.l(mapC, this);
                    a1Var.f131768a = x8.O((String) mapC.get(".sysmsg.gamecenter.download_type"), 0);
                    String str42 = (String) mapC.get(".sysmsg.wepkg.$pkg_id");
                    if (str42 == null) {
                        str42 = "";
                    }
                    this.V2 = !x8.K0(str42);
                    str3 = "Parse failed";
                    obj = null;
                    r16 = obj;
                    str4 = "MicroMsg.GameMessageParser";
                    str5 = "gamecenter";
                } else {
                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.GameNewMessageParser", "Type not matched", null);
                }
            }
            str = "Type not matched";
            str3 = "Parse failed";
            obj = null;
            r16 = obj;
            str4 = "MicroMsg.GameMessageParser";
            str5 = "gamecenter";
        } else {
            a1 a1Var4 = a1Var;
            str = "Type not matched";
            str2 = "msg content is null";
            String str43 = ".usericon";
            str3 = "Parse failed";
            Object obj2 = null;
            if (x8.K0(this.field_rawXML)) {
                str4 = "MicroMsg.GameMessageParser";
                com.tencent.mm.sdk.platformtools.m2.e(str4, str2, null);
                str5 = "gamecenter";
            } else {
                str4 = "MicroMsg.GameMessageParser";
                Map mapC2 = da.c(this.field_rawXML, "sysmsg", null);
                if (mapC2 == null || mapC2.size() == 0) {
                    str5 = "gamecenter";
                    r16 = 0;
                    com.tencent.mm.sdk.platformtools.m2.e(str4, str3, null);
                } else if ("gamecenter".equalsIgnoreCase((String) mapC2.get(".sysmsg.$type"))) {
                    str5 = "gamecenter";
                    String str44 = str;
                    this.f131845d2 = x8.O((String) mapC2.get(".sysmsg.gamecenter.wifi_flag"), 0);
                    String str45 = (String) mapC2.get(".sysmsg.gamecenter.formatcontent");
                    if (str45 == null) {
                        str45 = "";
                    }
                    this.N1 = str45;
                    String str46 = (String) mapC2.get(".sysmsg.gamecenter.url");
                    if (str46 == null) {
                        str46 = "";
                    }
                    this.O1 = str46;
                    String str47 = (String) mapC2.get(".sysmsg.gamecenter.msg_picture_url");
                    if (str47 == null) {
                        str47 = "";
                    }
                    this.f131842a2 = str47;
                    String str48 = (String) mapC2.get(".sysmsg.gamecenter.message_bubble_info.message_bubble_url");
                    if (str48 == null) {
                        str48 = "";
                    }
                    this.P1 = str48;
                    if (x8.K0(str48)) {
                        String str49 = (String) mapC2.get(".sysmsg.gamecenter.url");
                        if (str49 == null) {
                            str49 = "";
                        }
                        this.P1 = str49;
                    }
                    this.K2 = x8.O((String) mapC2.get(".sysmsg.gamecenter.notify_type"), 0);
                    String str50 = (String) mapC2.get(".sysmsg.gamecenter.appinfo.appname2");
                    if (str50 == null) {
                        str50 = "";
                    }
                    this.Q1 = str50;
                    if (x8.K0(str50)) {
                        String str51 = (String) mapC2.get(".sysmsg.gamecenter.appinfo.appname");
                        if (str51 == null) {
                            str51 = "";
                        }
                        this.Q1 = str51;
                    }
                    if (this.field_msgType == 6) {
                        String str52 = (String) mapC2.get(".sysmsg.gamecenter.appinfo.groupname");
                        if (str52 == null) {
                            str52 = "";
                        }
                        this.S1 = str52;
                        String str53 = (String) mapC2.get(".sysmsg.gamecenter.appinfo.groupurl");
                        if (str53 == null) {
                            str53 = "";
                        }
                        this.T1 = str53;
                    } else {
                        this.S1 = this.Q1;
                    }
                    String str54 = (String) mapC2.get(".sysmsg.gamecenter.appinfo.iconurl");
                    if (str54 == null) {
                        str54 = "";
                    }
                    this.R1 = str54;
                    x8.O((String) mapC2.get(".sysmsg.gamecenter.appinfo.android_apk_size"), 0);
                    linkedList.clear();
                    int i19 = 0;
                    while (true) {
                        String str55 = ".sysmsg.gamecenter.userinfo";
                        if (i19 == 0) {
                            str = str44;
                        } else {
                            str = str44;
                            str55 = ".sysmsg.gamecenter.userinfo" + i19;
                        }
                        if (!mapC2.containsKey(str55)) {
                            break;
                        }
                        a1 a1Var5 = a1Var4;
                        v0 v0Var2 = new v0();
                        String str56 = str6;
                        String str57 = (String) mapC2.get(str55 + str7);
                        boolean z19 = x8.f182599a;
                        if (str57 == null) {
                            str57 = "";
                        }
                        v0Var2.f132055a = str57;
                        String str58 = (String) mapC2.get(str55 + ".nickname");
                        if (str58 == null) {
                            str58 = "";
                        }
                        v0Var2.f132056b = str58;
                        StringBuilder sb11 = new StringBuilder();
                        sb11.append(str55);
                        String str59 = str7;
                        String str60 = str43;
                        sb11.append(str60);
                        String str61 = (String) mapC2.get(sb11.toString());
                        if (str61 == null) {
                            str61 = "";
                        }
                        v0Var2.f132057c = str61;
                        String str62 = (String) mapC2.get(str55 + str10);
                        if (str62 == null) {
                            str62 = "";
                        }
                        v0Var2.f132058d = str62;
                        String str63 = (String) mapC2.get(str55 + str9);
                        if (str63 == null) {
                            str63 = "";
                        }
                        v0Var2.f132059e = str63;
                        linkedList.add(v0Var2);
                        i19++;
                        str43 = str60;
                        a1Var4 = a1Var5;
                        str6 = str56;
                        str44 = str;
                        str7 = str59;
                    }
                    String str64 = (String) mapC2.get(".sysmsg.gamecenter.noticeid");
                    boolean z26 = x8.f182599a;
                    if (str64 == null) {
                        str64 = "";
                    }
                    this.M2 = str64;
                    this.f131847f2 = x8.U((String) mapC2.get(".sysmsg.game_control_info.control_flag"), 0L);
                    int iO2 = x8.O((String) mapC2.get(".sysmsg.gamecenter.badge_display_type"), 0);
                    q0 q0Var = this.W1;
                    q0Var.f131975a = iO2;
                    String str65 = (String) mapC2.get(".sysmsg.gamecenter.showiconurl");
                    if (str65 == null) {
                        str65 = "";
                    }
                    q0Var.f131976b = str65;
                    String str66 = (String) mapC2.get(".sysmsg.gamecenter.entrancetext");
                    if (str66 == null) {
                        str66 = "";
                    }
                    q0Var.f131977c = str66;
                    h1.b(mapC2, this);
                    this.f131843b2 = x8.O((String) mapC2.get(".sysmsg.gamecenter.message_bubble_info.message_bubble_action"), 0);
                    String str67 = (String) mapC2.get(".sysmsg.gamecenter.message_bubble_info.message_bubble_icon_url");
                    if (str67 == null) {
                        str67 = "";
                    }
                    p0Var.f131966a = str67;
                    String str68 = (String) mapC2.get(".sysmsg.gamecenter.message_bubble_info.message_bubble_desc");
                    if (str68 == null) {
                        str68 = "";
                    }
                    p0Var.f131967b = str68;
                    this.S2 = x8.O((String) mapC2.get(".sysmsg.gamecenter.message_card.message_card_jump_type"), 0);
                    String str69 = (String) mapC2.get(".sysmsg.gamecenter.message_card.message_card_jump_url");
                    if (str69 == null) {
                        str69 = "";
                    }
                    this.T2 = str69;
                    int i26 = this.field_msgType;
                    if (i26 == 2) {
                        x8.O((String) mapC2.get(".sysmsg.gameshare.share_message_info.share_msg_type"), 1);
                        x8.O((String) mapC2.get(".sysmsg.game_control_info.display_name_type"), 1);
                        String str70 = (String) mapC2.get(".sysmsg.gameshare.share_message_info.share_msg_content");
                        if (str70 == null) {
                            str70 = "";
                        }
                        this.f131844c2 = str70;
                        String str71 = (String) mapC2.get(".sysmsg.gameshare.share_message_info.thumb_url");
                        if (str71 == null) {
                            str71 = "";
                        }
                        this.f131842a2 = str71;
                        com.tencent.mm.sdk.platformtools.m2.j(str4, "Received a ShareMsg: %s", this.field_appId);
                    } else if (i26 == 30) {
                        a1Var4.f131768a = x8.O((String) mapC2.get(str6), 0);
                    } else if (i26 != 4) {
                        if (i26 == 5) {
                            String str72 = (String) mapC2.get(".sysmsg.gamepraise.praise_message_info.praise_content");
                            if (str72 == null) {
                                str72 = "";
                            }
                            this.f131855n2 = str72;
                            String str73 = (String) mapC2.get(".sysmsg.gamepraise.praise_message_info.praise_jumpurl");
                            if (str73 == null) {
                                str73 = "";
                            }
                            this.f131856o2 = str73;
                            String str74 = (String) mapC2.get(".sysmsg.gamepraise.praise_message_info.praise_iconurl");
                            if (str74 == null) {
                                str74 = "";
                            }
                            this.f131857p2 = str74;
                        } else if (i26 == 6) {
                            String str75 = (String) mapC2.get(".sysmsg.gamecenter.topic.reply_content");
                            if (str75 == null) {
                                str75 = "";
                            }
                            this.f131851j2 = str75;
                            String str76 = (String) mapC2.get(".sysmsg.gamecenter.topic.replied_content");
                            if (str76 == null) {
                                str76 = "";
                            }
                            this.f131852k2 = str76;
                            String str77 = (String) mapC2.get(".sysmsg.gamecenter.topic.topic_title");
                            if (str77 == null) {
                                str77 = "";
                            }
                            this.f131854m2 = str77;
                            String str78 = (String) mapC2.get(".sysmsg.gamecenter.topic.topic_url");
                            if (str78 == null) {
                                str78 = "";
                            }
                            this.f131853l2 = str78;
                        } else if (i26 != 10 && i26 != 11) {
                            com.tencent.mm.sdk.platformtools.m2.e(str4, "error gamecenter type: " + this.field_msgType, null);
                        }
                    }
                    h1.a(mapC2, this);
                    r16 = 0;
                } else {
                    str5 = "gamecenter";
                    obj2 = null;
                    com.tencent.mm.sdk.platformtools.m2.e(str4, str, null);
                }
            }
            r16 = obj2;
        }
        if (x8.K0(this.field_rawXML)) {
            com.tencent.mm.sdk.platformtools.m2.e(str4, str2, r16);
        } else {
            Map mapC3 = da.c(this.field_rawXML, "sysmsg", r16);
            if (mapC3 == null || mapC3.size() == 0) {
                com.tencent.mm.sdk.platformtools.m2.e(str4, str3, r16);
            } else {
                if (str5.equalsIgnoreCase((String) mapC3.get(".sysmsg.$type"))) {
                    h1.a(mapC3, this);
                } else {
                    com.tencent.mm.sdk.platformtools.m2.e(str4, str, r16);
                }
            }
        }
        this.M1 = true;
    }
}
