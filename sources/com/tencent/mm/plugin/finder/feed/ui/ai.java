package com.tencent.mm.plugin.finder.feed.ui;

import android.content.Intent;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.finder.search.eventsearch.FinderActivitySearchLoader;
import com.tencent.mm.plugin.finder.ui.FinderActivityDescUI;
import com.tencent.mm.protocal.protobuf.FinderContact;
import org.json.JSONObject;
import wq4.sw0;
import wq4.xw0;

/* loaded from: classes2.dex */
public final class ai implements c75.x {

    /* renamed from: d */
    public final /* synthetic */ FinderSelectActivityUI2 f103941d;

    public ai(FinderSelectActivityUI2 finderSelectActivityUI2) {
        this.f103941d = finderSelectActivityUI2;
    }

    @Override // c75.x
    public void y1(androidx.recyclerview.widget.c2 adapter, View view, int i16, androidx.recyclerview.widget.h3 h3Var) throws ClassNotFoundException {
        sw0 sw0Var;
        String username;
        byte[] byteArray;
        String headUrl;
        c75.s0 holder = (c75.s0) h3Var;
        kotlin.jvm.internal.o.g(adapter, "adapter");
        kotlin.jvm.internal.o.g(view, "view");
        kotlin.jvm.internal.o.g(holder, "holder");
        FinderSelectActivityUI2 finderSelectActivityUI2 = this.f103941d;
        FinderActivitySearchLoader finderActivitySearchLoader = finderSelectActivityUI2.B;
        if (finderActivitySearchLoader == null) {
            kotlin.jvm.internal.o.o("feedloader");
            throw null;
        }
        Object obj = finderActivitySearchLoader.getDataList().get(i16);
        kotlin.jvm.internal.o.f(obj, "get(...)");
        sf2.j5 j5Var = (sf2.j5) obj;
        if ((j5Var instanceof sf2.w) && (sw0Var = ((sf2.w) j5Var).f355634d) != null) {
            Intent intent = new Intent();
            com.tencent.mm.sdk.platformtools.m2.j(finderSelectActivityUI2.f103778z, "onSelectActivity: eventTopicId:" + sw0Var + ".eventTopicId  eventName:" + sw0Var + ".eventName description:" + sw0Var + ".description cover:" + sw0Var + ".coverImgUrl", null);
            FinderContact finderContact = (FinderContact) sw0Var.getCustom(1);
            String str = "";
            if (finderContact == null || (username = finderContact.getUsername()) == null) {
                username = "";
            }
            intent.putExtra("key_user_name", username);
            FinderContact finderContact2 = (FinderContact) sw0Var.getCustom(1);
            intent.putExtra("key_nick_name", finderContact2 != null ? finderContact2.getNickname() : null);
            intent.putExtra("key_cover_url", sw0Var.getString(5));
            FinderContact finderContact3 = (FinderContact) sw0Var.getCustom(1);
            if (finderContact3 != null && (headUrl = finderContact3.getHeadUrl()) != null) {
                str = headUrl;
            }
            intent.putExtra("key_avatar_url", str);
            intent.putExtra("key_topic_id", sw0Var.getLong(0));
            intent.putExtra("key_activity_name", sw0Var.getString(2));
            intent.putExtra("key_activity_desc", sw0Var.getString(3));
            intent.putExtra("key_activity_end_time", sw0Var.getLong(13));
            intent.putExtra("key_activity_type", 102);
            intent.putExtra("key_activity_already_participate", true);
            intent.putExtra("key_activity_display_mask", sw0Var.getLong(17));
            intent.putExtra("vst_id", finderSelectActivityUI2.C);
            xw0 xw0Var = (xw0) sw0Var.getCustom(18);
            if (xw0Var != null && (byteArray = xw0Var.toByteArray()) != null) {
                intent.putExtra("key_wording_info", byteArray);
            }
            intent.setClass(finderSelectActivityUI2, FinderActivityDescUI.class);
            finderSelectActivityUI2.startActivityForResult(intent, 0);
        }
        fk2.x2 x2Var = fk2.x2.f230686a;
        AppCompatActivity context = finderSelectActivityUI2.getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        x2Var.a("4", np2.c.e(context), new JSONObject().put("vst_id", finderSelectActivityUI2.C));
    }
}
