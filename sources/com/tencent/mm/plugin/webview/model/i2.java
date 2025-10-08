package com.tencent.mm.plugin.webview.model;

import java.io.IOException;
import java.util.ArrayList;
import java.util.LinkedList;
import wq4.vi5;
import wq4.yl4;

/* loaded from: classes6.dex */
public abstract class i2 {

    /* renamed from: a, reason: collision with root package name */
    public static String[] f172912a;

    /* renamed from: b, reason: collision with root package name */
    public static boolean f172913b;

    public static LinkedList a(ArrayList arrayList) {
        LinkedList linkedList = new LinkedList();
        if (arrayList != null && !arrayList.isEmpty()) {
            for (int i16 = 0; i16 < arrayList.size(); i16++) {
                try {
                    yl4 yl4Var = new yl4();
                    yl4Var.parseFrom((byte[]) arrayList.get(i16));
                    vi5 vi5Var = new vi5();
                    vi5Var.f412559f = yl4Var.f415318f;
                    vi5Var.f412558e = yl4Var.f415317e;
                    vi5Var.f412557d = yl4Var.f415316d;
                    vi5Var.f412560g = yl4Var.f415319g;
                    vi5Var.f412562i = yl4Var.f415320h;
                    linkedList.add(vi5Var);
                } catch (IOException e16) {
                    com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.OauthAuthorizeLogic", "bytesListToBytesListScopeInfoList: i:%d, exp:%s", Integer.valueOf(i16), e16.getLocalizedMessage());
                    linkedList.clear();
                }
            }
        }
        return linkedList;
    }

    public static String b() {
        String strFa = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).Fa(iw1.d0.clicfg_native_oauth_host_for_h5, "", true);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.OauthAuthorizeLogic", "getOauthHostPaths %s", strFa);
        return strFa;
    }
}
