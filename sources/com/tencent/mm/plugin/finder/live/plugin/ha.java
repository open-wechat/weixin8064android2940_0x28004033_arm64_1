package com.tencent.mm.plugin.finder.live.plugin;

import android.content.Context;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import com.tencent.mm.plugin.finder.replay.FinderLiveThumbPlayerProxy;
import com.tencent.mm.plugin.finder.storage.FeedData;
import wq4.iz3;
import wq4.q04;

/* loaded from: classes3.dex */
public final class ha implements androidx.lifecycle.k0 {

    /* renamed from: d */
    public final /* synthetic */ ka f106854d;

    public ha(ka kaVar) {
        this.f106854d = kaVar;
    }

    @Override // androidx.lifecycle.k0
    public void onChanged(Object obj) {
        String str;
        String string;
        String string2;
        iz3 iz3Var = (iz3) obj;
        if (iz3Var != null) {
            boolean z16 = md2.k4.f304092a.l2(iz3Var);
            ka kaVar = this.f106854d;
            if (!z16) {
                com.tencent.mm.sdk.platformtools.m2.j(kaVar.f107145p, "liveRoomImg invaild = " + ah0.b0.g(iz3Var), null);
                return;
            }
            kaVar.getClass();
            String str2 = "[showLiveRoomImg] info = " + ah0.b0.g(iz3Var);
            String str3 = kaVar.f107145p;
            com.tencent.mm.sdk.platformtools.m2.j(str3, str2, null);
            kaVar.x1();
            int integer = iz3Var.getInteger(2);
            str = "";
            FrameLayout frameLayout = kaVar.f107147r;
            if (integer == 0) {
                frameLayout.removeAllViews();
                frameLayout.setVisibility(8);
                kaVar.f107146q.setVisibility(0);
                String string3 = iz3Var.getString(0);
                kaVar.t1(string3 != null ? string3 : "");
                return;
            }
            if (integer != 1) {
                com.tencent.mm.sdk.platformtools.m2.j(str3, "[showLiveRoomImg] unknown img type", null);
                return;
            }
            wq4.kc0 kc0Var = (wq4.kc0) iz3Var.getCustom(1);
            if (kc0Var != null && (string2 = kc0Var.getString(1)) != null) {
                str = string2;
            }
            kaVar.t1(str);
            frameLayout.removeAllViews();
            if (kaVar.f107150u) {
                com.tencent.mm.sdk.platformtools.m2.j(str3, "plugin has unmount, dont new player", null);
                return;
            }
            Context context = kaVar.f3734d.getContext();
            kotlin.jvm.internal.o.f(context, "getContext(...)");
            FinderLiveThumbPlayerProxy finderLiveThumbPlayerProxy = new FinderLiveThumbPlayerProxy(context);
            finderLiveThumbPlayerProxy.setFullScreenEnjoy(true);
            finderLiveThumbPlayerProxy.setLoop(true);
            finderLiveThumbPlayerProxy.setMute(true);
            finderLiveThumbPlayerProxy.setScaleType(com.tencent.mm.pluginsdk.ui.k1.COVER);
            q04 q04Var = new q04();
            wq4.kc0 kc0Var2 = (wq4.kc0) iz3Var.getCustom(1);
            q04Var.set(0, kc0Var2 != null ? kc0Var2.getString(0) : null);
            wq4.kc0 kc0Var3 = (wq4.kc0) iz3Var.getCustom(1);
            q04Var.set(1, kc0Var3 != null ? kc0Var3.getString(1) : null);
            q04Var.set(9, rj.k.e(q04Var.getString(0)));
            oe2.p4 p4Var = new oe2.p4(q04Var, com.tencent.mm.plugin.finder.storage.f40.f119623g, "xV0", 0, 0, null, false, null, 248, null);
            wq4.kc0 kc0Var4 = (wq4.kc0) iz3Var.getCustom(1);
            finderLiveThumbPlayerProxy.v(p4Var, (kc0Var4 == null || (string = kc0Var4.getString(0)) == null || wk5.i0.w(string, "http", false)) ? false : true, new FeedData());
            kaVar.f107148s = finderLiveThumbPlayerProxy;
            finderLiveThumbPlayerProxy.setLayoutParams(new RelativeLayout.LayoutParams(-1, -1));
            com.tencent.mm.sdk.platformtools.m2.j(str3, "playerView new " + kaVar.f107148s, null);
            frameLayout.addView(kaVar.f107148s);
            FinderLiveThumbPlayerProxy finderLiveThumbPlayerProxy2 = kaVar.f107148s;
            if (finderLiveThumbPlayerProxy2 != null) {
                finderLiveThumbPlayerProxy2.setVideoViewFocused(true);
            }
            FinderLiveThumbPlayerProxy finderLiveThumbPlayerProxy3 = kaVar.f107148s;
            if (finderLiveThumbPlayerProxy3 != null) {
                pp2.k4.o(finderLiveThumbPlayerProxy3, null, 1, null);
            }
            frameLayout.setVisibility(0);
        }
    }
}
