package com.tencent.mm.plugin.finder.feed.ui;

import android.content.Context;
import android.content.Intent;
import com.tencent.mm.protocal.protobuf.FinderContact;
import com.tencent.mm.protocal.protobuf.FinderJumpInfo;
import java.util.ArrayList;
import wq4.mh5;
import wq4.sw0;
import wq4.vr5;

/* loaded from: classes2.dex */
public final class ej extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f104222d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f104223e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f104224f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ FinderSharePostUI f104225g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ String f104226h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ String f104227i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ String f104228m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ int f104229n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ String f104230o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ sw0 f104231p;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.c0 f104232q;

    /* renamed from: r, reason: collision with root package name */
    public final /* synthetic */ String f104233r;

    /* renamed from: s, reason: collision with root package name */
    public final /* synthetic */ String f104234s;

    /* renamed from: t, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.h0 f104235t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ej(String str, int i16, String str2, FinderSharePostUI finderSharePostUI, String str3, String str4, String str5, int i17, String str6, sw0 sw0Var, kotlin.jvm.internal.c0 c0Var, String str7, String str8, kotlin.jvm.internal.h0 h0Var) {
        super(0);
        this.f104222d = str;
        this.f104223e = i16;
        this.f104224f = str2;
        this.f104225g = finderSharePostUI;
        this.f104226h = str3;
        this.f104227i = str4;
        this.f104228m = str5;
        this.f104229n = i17;
        this.f104230o = str6;
        this.f104231p = sw0Var;
        this.f104232q = c0Var;
        this.f104233r = str7;
        this.f104234s = str8;
        this.f104235t = h0Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // di5.a
    public Object invoke() {
        String str;
        int i16;
        FinderJumpInfo finderJumpInfo;
        String username;
        String nickname;
        String headUrl;
        String nickname2;
        Intent intent = new Intent();
        intent.putExtra("postType", 4);
        String str2 = this.f104222d;
        intent.putExtra("KEY_POST_REMOTE_URL", str2);
        int i17 = this.f104223e;
        intent.putExtra("KEY_POST_FROM_APPTYPE", i17);
        intent.putExtra("KEY_POST_FROM_APP_PARAMJSON", this.f104224f);
        intent.putExtra("key_finder_post_from", 8);
        FinderSharePostUI finderSharePostUI = this.f104225g;
        vr5 vr5Var = finderSharePostUI.f103807x;
        if (vr5Var == null) {
            kotlin.jvm.internal.o.o("shareData");
            throw null;
        }
        intent.putExtra("KEY_POST_FROM_SHARE", vr5Var.toByteArray());
        intent.putExtra("saveDesc", this.f104226h);
        intent.putExtra("KEY_POST_EXTEND_URL", this.f104227i);
        intent.putExtra("KEY_MIAOJIAN_EXTINFO", this.f104228m);
        intent.putExtra("KEY_POST_FROM_APP_SOURCE", this.f104229n);
        intent.putExtra("key_app_id", this.f104230o);
        intent.putExtra("key_activity_src_type", "key_scene_from_outside");
        String str3 = finderSharePostUI.f103800q;
        sw0 sw0Var = this.f104231p;
        if (sw0Var != null) {
            FinderContact finderContact = (FinderContact) sw0Var.getCustom(1);
            str = str2;
            intent.putExtra("key_topic_id", sw0Var.getLong(0));
            intent.putExtra("key_activity_type", 102);
            if (finderContact == null || (username = finderContact.getUsername()) == null) {
                username = "";
            }
            intent.putExtra("key_user_name", username);
            if (finderContact == null || (nickname = finderContact.getNickname()) == null) {
                nickname = "";
            }
            intent.putExtra("key_nick_name", nickname);
            if (finderContact == null || (headUrl = finderContact.getHeadUrl()) == null) {
                headUrl = "";
            }
            intent.putExtra("key_avatar_url", headUrl);
            String string = sw0Var.getString(5);
            if (string == null) {
                string = "";
            }
            intent.putExtra("key_cover_url", string);
            intent.putExtra("key_activity_display_mask", sw0Var.getLong(17));
            String string2 = sw0Var.getString(2);
            if (string2 == null) {
                string2 = "";
            }
            intent.putExtra("key_activity_name", string2);
            String string3 = sw0Var.getString(3);
            if (string3 == null) {
                string3 = "";
            }
            intent.putExtra("key_activity_desc", string3);
            intent.putExtra("key_activity_end_time", sw0Var.getLong(13));
            intent.putExtra("saveActivity", true);
            if (finderContact == null || (nickname2 = finderContact.getNickname()) == null) {
                nickname2 = "";
            }
            com.tencent.mm.sdk.platformtools.m2.j(str3, "eventInfo nickname = ".concat(nickname2), null);
            String string4 = sw0Var.getString(2);
            if (string4 == null) {
                string4 = "";
            }
            com.tencent.mm.sdk.platformtools.m2.j(str3, "eventInfo eventname = ".concat(string4), null);
            String string5 = sw0Var.getString(3);
            if (string5 == null) {
                string5 = "";
            }
            com.tencent.mm.sdk.platformtools.m2.j(str3, "eventInfo description = ".concat(string5), null);
        } else {
            str = str2;
        }
        if (this.f104232q.f292771d) {
            intent.putExtra("isLongVideoPost", true);
        }
        ArrayList arrayList = new ArrayList();
        kotlin.jvm.internal.h0 h0Var = this.f104235t;
        arrayList.add(h0Var.f292782d);
        intent.putStringArrayListExtra("postMediaList", arrayList);
        ((dz0.w6) ((pp2.f5) bv4.n0.c(pp2.f5.class))).Rb(11, 8, 74, intent);
        rg0.j1.u().d().x(com.tencent.mm.storage.y2.USERINFO_FINDER_OPEN_UPLOAD_DRAFT_STRING_SYNC, "");
        StringBuilder sb6 = new StringBuilder("from:");
        String str4 = this.f104233r;
        sb6.append(str4);
        com.tencent.mm.sdk.platformtools.m2.j(str3, sb6.toString(), null);
        if (!kotlin.jvm.internal.o.b(str4, "channels") || fk2.k2.f230403b == null) {
            fk2.k2 k2Var = fk2.k2.f230402a;
            k2Var.V(k2Var.i(finderSharePostUI.getContext(), 8, false));
        } else {
            intent.putExtra("KEY_SHARE_VIDEO_SOURCE", 4);
        }
        if (kotlin.jvm.internal.o.b(str4, "channels-samestyle")) {
            i16 = 4;
            intent.putExtra("KEY_SHARE_VIDEO_SOURCE", 4);
        } else {
            i16 = 4;
        }
        vr5 vr5Var2 = finderSharePostUI.f103807x;
        if (vr5Var2 == null) {
            kotlin.jvm.internal.o.o("shareData");
            throw null;
        }
        mh5 mh5Var = (mh5) vr5Var2.getCustom(1);
        if (mh5Var != null && (finderJumpInfo = (FinderJumpInfo) mh5Var.getCustom(i16)) != null) {
            com.tencent.mm.sdk.platformtools.m2.j(str3, "put jumpInfo, " + finderJumpInfo.getJumpinfo_type(), null);
            intent.putExtra("JUMP_INFO", finderJumpInfo.toByteArray());
        }
        com.tencent.mm.plugin.finder.assist.j0 j0Var = (com.tencent.mm.plugin.finder.assist.j0) bv4.n0.c(com.tencent.mm.plugin.finder.assist.j0.class);
        Context context = com.tencent.mm.sdk.platformtools.a3.f181960a;
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        j0Var.de(context, intent);
        ((pp2.f5) bv4.n0.c(pp2.f5.class)).getClass();
        String wording = "success, rawPath:" + this.f104234s + ", path:" + com.tencent.mm.vfs.w6.i((String) h0Var.f292782d, false) + " url:" + str + ", fromApp:" + i17;
        kotlin.jvm.internal.o.g(wording, "wording");
        String str5 = com.tencent.mm.sdk.platformtools.z.f182616a;
        finderSharePostUI.overridePendingTransition(0, 0);
        finderSharePostUI.T6();
        return oh5.f0.f319900a;
    }
}
