package com.tencent.mm.plugin.profile;

import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.storage.t6;
import java.util.HashMap;

/* loaded from: classes.dex */
public class n implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f144851d;

    public n(y yVar, String str) {
        this.f144851d = str;
    }

    @Override // java.lang.Runnable
    public void run() {
        t6[] t6VarArrR0;
        dq4.r[] rVarArrF;
        String str = this.f144851d;
        int i16 = 0;
        if (str != null && (t6VarArrR0 = yv0.w.da().R0(str, 3)) != null && (rVarArrF = dq4.r.f(a3.f181960a, t6VarArrR0)) != null) {
            if (!(rVarArrF.length == 0)) {
                int length = rVarArrF.length;
                int i17 = 0;
                while (true) {
                    if (i17 >= length) {
                        break;
                    }
                    if (rVarArrF[i17].j()) {
                        i16 = 1;
                        break;
                    }
                    i17++;
                }
            }
        }
        HashMap map = new HashMap();
        map.put("view_id", "friend_request_reply_btn");
        map.put("friend_request_has_img", Integer.valueOf(i16));
        map.put("add_username", str);
        ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).lc("view_exp", map, 33926);
    }
}
