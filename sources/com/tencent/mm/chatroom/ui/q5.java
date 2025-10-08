package com.tencent.mm.chatroom.ui;

import android.content.Context;
import android.content.Intent;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import com.google.android.gms.common.Scopes;
import com.tencent.mm.autogen.events.SetLocalQQMobileEvent;
import com.tencent.mm.plugin.mmsight.segment.FFmpegMetadataRetriever;
import dl.au;
import java.util.LinkedList;

/* loaded from: classes7.dex */
public final class q5 extends androidx.recyclerview.widget.h3 {

    /* renamed from: d */
    public final View.OnClickListener f61474d;

    /* renamed from: e */
    public final View.OnLongClickListener f61475e;

    /* renamed from: f */
    public final View.OnTouchListener f61476f;

    /* renamed from: g */
    public final oh5.g f61477g;

    /* renamed from: h */
    public final oh5.g f61478h;

    /* renamed from: i */
    public final oh5.g f61479i;

    /* renamed from: m */
    public final oh5.g f61480m;

    /* renamed from: n */
    public final oh5.g f61481n;

    /* renamed from: o */
    public final oh5.g f61482o;

    /* renamed from: p */
    public final oh5.g f61483p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q5(View itemView, View.OnClickListener clickListener, View.OnLongClickListener longClickListener, View.OnTouchListener touchListener) {
        super(itemView);
        kotlin.jvm.internal.o.g(itemView, "itemView");
        kotlin.jvm.internal.o.g(clickListener, "clickListener");
        kotlin.jvm.internal.o.g(longClickListener, "longClickListener");
        kotlin.jvm.internal.o.g(touchListener, "touchListener");
        this.f61474d = clickListener;
        this.f61475e = longClickListener;
        this.f61476f = touchListener;
        this.f61477g = oh5.h.a(new g5(itemView));
        this.f61478h = oh5.h.a(new p5(itemView));
        this.f61479i = oh5.h.a(new h5(itemView));
        this.f61480m = oh5.h.a(new e5(itemView));
        this.f61481n = oh5.h.a(new f5(itemView));
        oh5.h.a(new n5(itemView));
        this.f61482o = oh5.h.a(new o5(itemView));
        this.f61483p = oh5.h.a(new i5(itemView));
    }

    public static final void h(q5 q5Var, Context context, String str, String str2, String str3, String str4, boolean z16, String str5) {
        q5Var.getClass();
        com.tencent.mm.storage.e2 e2VarG1 = ((zn1.a) ((ao1.f) rg0.j1.s(ao1.f.class))).a().g1(str);
        Intent intent = new Intent();
        intent.putExtra("Contact_User", str2);
        if (str4 == null || str4.length() == 0) {
            intent.putExtra("Contact_RoomNickname", e2VarG1.I0(str2));
            str4 = e2VarG1.I0(str2);
        }
        if (str4 == null || str4.length() == 0) {
            com.tencent.mm.storage.v9 v9VarG0 = ((com.tencent.mm.storage.x9) ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).Ra()).G0(str2);
            str4 = v9VarG0 != null ? v9VarG0.field_encryptUsername : null;
        }
        if (str4 != null) {
            intent.putExtra("Contact_RemarkName", str4);
        }
        intent.putExtra("key_add_contact_verify_ticket", str5);
        intent.putExtra("Contact_Nick", str3);
        intent.putExtra("Contact_RoomMember", true);
        intent.putExtra("room_name", str);
        intent.putExtra("CONTACT_INFO_UI_SOURCE", 16);
        com.tencent.mm.storage.d3 d3VarN = ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).fa().n(str2, true);
        if (d3VarN != null && ((int) d3VarN.f61774x2) > 0 && d3VarN.u2()) {
            SetLocalQQMobileEvent setLocalQQMobileEvent = new SetLocalQQMobileEvent();
            au auVar = setLocalQQMobileEvent.f52108g;
            auVar.f212339a = intent;
            auVar.f212340b = str2;
            setLocalQQMobileEvent.e();
        }
        if (d3VarN != null && d3VarN.o2()) {
            com.tencent.mm.plugin.report.service.g0.INSTANCE.kvStat(10298, d3VarN.h1() + ",14");
        }
        if (z16) {
            intent.putExtra("Contact_Scene", 96);
        } else {
            intent.putExtra("Contact_Scene", 14);
        }
        intent.putExtra("Is_RoomOwner", true);
        intent.putExtra("Contact_ChatRoomId", str);
        oq4.l.j(context, Scopes.PROFILE, ".ui.ContactInfoUI", intent, null);
    }

    public final Button i() {
        return (Button) ((oh5.n) this.f61480m).getValue();
    }

    public final TextView j() {
        return (TextView) ((oh5.n) this.f61483p).getValue();
    }

    public final String k(String str, String str2) {
        boolean z16 = true;
        if (!(str == null || str.length() == 0)) {
            if (str2 != null && str2.length() != 0) {
                z16 = false;
            }
            if (!z16) {
                gl.p8 p8Var = new gl.p8();
                p8Var.field_appid = str;
                p8Var.field_wordingId = str2;
                p8Var.field_language = com.tencent.mm.sdk.platformtools.k2.f(com.tencent.mm.sdk.platformtools.a3.f181960a);
                ((wx0.l) ((n60.k) ((o60.b0) bv4.n0.c(o60.b0.class))).da()).x0(p8Var, new String[]{"appid", "wordingId", FFmpegMetadataRetriever.METADATA_KEY_LANGUAGE});
                if (p8Var.field_wording != null) {
                    String str3 = "\uff20" + p8Var.field_wording;
                    if (str3 != null) {
                        return str3;
                    }
                }
                LinkedList linkedList = new LinkedList();
                linkedList.add(str2);
                com.tencent.mm.modelbase.s1 s1Var = rg0.j1.n().f345592b;
                o60.b0 b0Var = (o60.b0) bv4.n0.c(o60.b0.class);
                String str4 = p8Var.field_language;
                ((n60.k) b0Var).getClass();
                s1Var.g(new ox0.z(str, str4, linkedList, 0));
            }
        }
        return "";
    }
}
