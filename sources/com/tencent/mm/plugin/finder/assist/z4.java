package com.tencent.mm.plugin.finder.assist;

import android.content.Context;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import com.tencent.mm.ui.MMFragmentActivity;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import nt0.kc;

/* loaded from: classes2.dex */
public final class z4 {

    /* renamed from: a, reason: collision with root package name */
    public static final z4 f97245a = new z4();

    /* renamed from: b, reason: collision with root package name */
    public static final ConcurrentHashMap f97246b = new ConcurrentHashMap();

    public final oh5.o a(String str) {
        String string;
        String strD;
        String string2;
        List listB0 = wk5.n0.b0(str, new String[]{"#"}, false, 0, 6, null);
        string = "";
        if (listB0.size() >= 3) {
            String str2 = (String) ph5.n0.Y(listB0, 0);
            if (str2 == null) {
                str2 = "";
            }
            string2 = (String) ph5.n0.Y(listB0, 1);
            if (string2 == null) {
                string2 = "";
            }
            String str3 = (String) ph5.n0.Y(listB0, 2);
            strD = str3 != null ? str3 : "";
            string = str2;
        } else {
            strD = "";
            string2 = strD;
        }
        if (com.tencent.mm.sdk.platformtools.x8.K0(string)) {
            string = com.tencent.mm.sdk.platformtools.a3.f181960a.getString(R.string.f3u);
            kotlin.jvm.internal.o.f(string, "getString(...)");
        }
        if (com.tencent.mm.sdk.platformtools.x8.K0(string2)) {
            string2 = com.tencent.mm.sdk.platformtools.a3.f181960a.getString(R.string.f3v);
            kotlin.jvm.internal.o.f(string2, "getString(...)");
        }
        if (com.tencent.mm.sdk.platformtools.x8.K0(strD) && (strD = dl2.c0.f214813a.d("FinderObjectDynamicItemKey_FinderSelfSeeTipsFav")) == null) {
            strD = com.tencent.mm.sdk.platformtools.a3.f181960a.getString(R.string.f3t);
            kotlin.jvm.internal.o.f(strD, "getString(...)");
        }
        return new oh5.o(string, string2, strD);
    }

    public final oh5.o b(Context context, BaseFinderFeed feed, int i16, di5.l cgiBack) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(feed, "feed");
        kotlin.jvm.internal.o.g(cgiBack, "cgiBack");
        long id6 = feed.getFeedObject().getId();
        long j16 = 1000;
        long jA = kc.a() / j16;
        ConcurrentHashMap concurrentHashMap = f97246b;
        w4 w4Var = (w4) concurrentHashMap.get(Long.valueOf(id6));
        boolean z16 = true;
        if (w4Var != null && (kc.a() / j16) - w4Var.f97159a < w4Var.f97160b) {
            z16 = false;
        }
        if (z16) {
            String objectNonceId = feed.getFeedObject().getObjectNonceId();
            String userName = feed.getFeedObject().getUserName();
            jz jzVar = context instanceof MMFragmentActivity ? (jz) d05.z.f207384a.a((AppCompatActivity) context).a(jz.class) : null;
            new g32.w3(id6, objectNonceId, 3, i16, userName, false, null, null, 0L, null, false, true, null, jzVar != null ? jzVar.J3() : null, 0, null, false, null, null, null, null, null, 0, 0, null, null, 67098592, null).j().i(new x4(feed, id6, jA)).s(new y4(feed, cgiBack));
        } else {
            w4 w4Var2 = (w4) concurrentHashMap.get(Long.valueOf(id6));
            if (w4Var2 != null) {
                com.tencent.mm.sdk.platformtools.m2.s("Finder.ObjectStatusRefresher", "can't request. lastReqTime=" + jA + " lastReqTime=" + w4Var2.f97159a + " waitTime=" + w4Var2.f97160b, null);
            }
        }
        return a(wk5.n0.q0(feed.getFeedObject().getNotShareMsg()).toString());
    }
}
