package com.tencent.mm.ui;

import java.util.List;
import java.util.Map;

/* loaded from: classes9.dex */
public class j4 implements r53.o3 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ FindMoreFriendsUI f195817a;

    public j4(FindMoreFriendsUI findMoreFriendsUI) {
        this.f195817a = findMoreFriendsUI;
    }

    @Override // r53.o3
    public void Y(String str, Map map, com.tencent.mm.modelbase.p0 p0Var) {
        boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
        if (str == null) {
            str = "";
        }
        if (!str.equals("lifeappreddot") || map == null) {
            return;
        }
        boolean zEquals = "1".equals(map.get(".sysmsg.lifeappreddot"));
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FindMoreFriendsUI", "life around xml msg content, showRedDot: %s.", Boolean.valueOf(zEquals));
        rg0.j1.u().d().x(com.tencent.mm.storage.y2.MY_LIFE_AROUND_APP_RED_DOT_TAG_BOOLEAN, Boolean.valueOf(zEquals));
        FindMoreFriendsUI findMoreFriendsUI = this.f195817a;
        if (!zEquals) {
            findMoreFriendsUI.f185056q1 = v5.TYPE_NONE;
            rg0.j1.u().d().x(com.tencent.mm.storage.y2.MY_LIFE_AROUND_APP_RED_DOT_TYPE_STRING, "0");
            rg0.j1.u().d().x(com.tencent.mm.storage.y2.MY_LIFE_AROUND_APP_RED_DOT_TEXT_STRING, "");
            rg0.j1.u().d().x(com.tencent.mm.storage.y2.MY_LIFE_AROUND_APP_RED_DOT_IMG_URL_STRING, "");
            return;
        }
        String str2 = (String) map.get(".sysmsg.lifeappreddot.$type");
        String str3 = (String) map.get(".sysmsg.lifeappreddot.$text");
        String str4 = (String) map.get(".sysmsg.lifeappreddot.$imageurl");
        List list = FindMoreFriendsUI.K1;
        if (findMoreFriendsUI.b1(str3, str4)) {
            rg0.j1.u().d().x(com.tencent.mm.storage.y2.MY_LIFE_AROUND_APP_RED_DOT_TYPE_STRING, str2);
            rg0.j1.u().d().x(com.tencent.mm.storage.y2.MY_LIFE_AROUND_APP_RED_DOT_TEXT_STRING, str3);
            rg0.j1.u().d().x(com.tencent.mm.storage.y2.MY_LIFE_AROUND_APP_RED_DOT_IMG_URL_STRING, str4);
        }
    }
}
