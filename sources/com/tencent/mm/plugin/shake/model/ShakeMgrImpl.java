package com.tencent.mm.plugin.shake.model;

import android.graphics.Paint;
import android.widget.ImageView;
import bv4.n0;
import com.tencent.mm.feature.avatar.w;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.y2;
import eq3.h0;
import jq3.z;
import kq3.a;
import kq3.d;
import nt0.n8;
import qo4.t1;
import w20.e;
import x20.i;

/* loaded from: classes9.dex */
public class ShakeMgrImpl implements t1 {
    public void attachAvatarDrawable(ImageView imageView, int i16, String str, String str2) {
        Paint paint = d.f293631m;
        if (4 != i16 && (!z.d(i16) || 6 == i16)) {
            ((w) ((rt.z) n0.c(rt.z.class))).aa(imageView, str2);
            return;
        }
        if (4 != i16) {
            imageView.setScaleType(ImageView.ScaleType.CENTER_CROP);
        }
        imageView.post(new a(imageView, str2, -1, str, i16));
    }

    @Override // qo4.t1
    public void checkShakeCardEntrance() {
        iq3.a.a();
    }

    @Override // qo4.t1
    public void clearShakeCardEntranceData() {
        m2.j("MicroMsg.ShakeCardUtil", "ShakeCardUtil clearShakeCardEntranceData()", null);
        n8.b().q().x(y2.USERINFO_SHAKE_CARD_ENTRANCE_BEGIN_TIME_INT_SYNC, 0);
        n8.b().q().x(y2.USERINFO_SHAKE_CARD_ENTRANCE_END_TIME_INT_SYNC, 0);
        n8.b().q().x(y2.USERINFO_SHAKE_CARD_ENTRANCE_NAME_STRING_SYNC, "");
        n8.b().q().x(y2.USERINFO_SHAKE_CARD_ACTIVITY_TYPE_INT_SYNC, 0);
        n8.b().q().x(y2.USERINFO_SHAKE_CARD_FLOW_CONTROL_LEVEL_MIN_INT_SYNC, 0);
        n8.b().q().x(y2.USERINFO_SHAKE_CARD_FLOW_CONTROL_LEVEL_MAX_INT_SYNC, 0);
        n8.b().q().x(y2.USERINFO_SHAKE_CARD_ENTRANCE_TIP_STRING_SYNC, "");
        ((e) ((i) n0.c(i.class))).getClass();
        ke0.a.g().p(262154, false);
        n8.b().q().x(y2.USERINFO_SHAKE_CARD_ENTRANCE_RED_DOT_ID_STRING_SYNC, "");
        n8.b().q().x(y2.USERINFO_SHAKE_CARD_ENTRANCE_RED_DOT_DESC_STRING_SYNC, "");
        n8.b().q().x(y2.USERINFO_SHAKE_CARD_ENTRANCE_RED_DOT_TEXT_STRING_SYNC, "");
    }

    public String getAttachAvatarDrawablePath(String str) {
        return d.b(str);
    }

    public int getShakeItemMusicType() {
        return 4;
    }

    @Override // qo4.t1
    public int getShakeMessageUnreadCnt() {
        return h0.sa().x0();
    }

    @Override // qo4.t1
    public boolean isShakeCardEntranceOpen() {
        return iq3.a.g();
    }

    @Override // qo4.t1
    public boolean isShowShakeTV() {
        return z.e();
    }

    @Override // qo4.t1
    public void setShakeCardEntranceData() {
        m2.j("MicroMsg.ShakeCardUtil", "ShakeCardUtil setShakeCardEntranceData()", null);
        int iCurrentTimeMillis = (int) (System.currentTimeMillis() / 1000);
        n8.b().q().x(y2.USERINFO_SHAKE_CARD_ENTRANCE_BEGIN_TIME_INT_SYNC, Integer.valueOf(iCurrentTimeMillis));
        n8.b().q().x(y2.USERINFO_SHAKE_CARD_ENTRANCE_END_TIME_INT_SYNC, Integer.valueOf(86400 + iCurrentTimeMillis));
        n8.b().q().x(y2.USERINFO_SHAKE_CARD_ENTRANCE_NAME_STRING_SYNC, "");
        n8.b().q().x(y2.USERINFO_SHAKE_CARD_ACTIVITY_TYPE_INT_SYNC, 0);
        n8.b().q().x(y2.USERINFO_SHAKE_CARD_FLOW_CONTROL_LEVEL_MIN_INT_SYNC, 1);
        n8.b().q().x(y2.USERINFO_SHAKE_CARD_FLOW_CONTROL_LEVEL_MAX_INT_SYNC, 6);
        n8.b().q().x(y2.USERINFO_SHAKE_CARD_ENTRANCE_TIP_STRING_SYNC, "");
        ((e) ((i) n0.c(i.class))).getClass();
        ke0.a.g().p(262154, true);
        n8.b().q().x(y2.USERINFO_SHAKE_CARD_ENTRANCE_RED_DOT_ID_STRING_SYNC, "" + iCurrentTimeMillis);
        n8.b().q().x(y2.USERINFO_SHAKE_CARD_ENTRANCE_RED_DOT_DESC_STRING_SYNC, "hello");
        n8.b().q().x(y2.USERINFO_SHAKE_CARD_ENTRANCE_RED_DOT_TEXT_STRING_SYNC, "shake card");
    }
}
