package com.tencent.mm.plugin.aa.ui;

import android.content.Intent;
import android.view.View;
import com.tencent.mm.plugin.aa.model.cgi.NetSceneNewAAQueryPFInfo$AALaunchItemParcel;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* loaded from: classes7.dex */
public class a3 extends com.tencent.mm.wallet_core.ui.z1 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ LaunchAAUI f68375d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a3(LaunchAAUI launchAAUI) {
        super(false);
        this.f68375d = launchAAUI;
    }

    @Override // com.tencent.mm.wallet_core.ui.z1
    public void onRealClick(View view) throws ClassNotFoundException {
        int i16 = LaunchAAUI.K1;
        LaunchAAUI launchAAUI = this.f68375d;
        launchAAUI.getClass();
        Intent intent = new Intent(launchAAUI, (Class<?>) LaunchAAByPersonAmountSelectUI.class);
        intent.putExtra("chatroom", launchAAUI.f68325n);
        intent.putExtra("maxPerAmount", launchAAUI.W.b());
        intent.putExtra("enter_scene", launchAAUI.f68348y0);
        Map map = launchAAUI.R;
        if (map != null) {
            HashMap map2 = (HashMap) map;
            if (map2.size() > 0) {
                ArrayList<String> arrayList = new ArrayList<>();
                for (String str : map2.keySet()) {
                    arrayList.add(str + "," + ((Double) map2.get(str)).doubleValue());
                }
                intent.putStringArrayListExtra("oldAmountData", arrayList);
            }
        }
        if (launchAAUI.Z6() && launchAAUI.f68333r1.f68237f != null) {
            ArrayList<String> arrayList2 = new ArrayList<>();
            Iterator it = launchAAUI.f68333r1.f68237f.iterator();
            while (it.hasNext()) {
                arrayList2.add(((NetSceneNewAAQueryPFInfo$AALaunchItemParcel) it.next()).f68226d);
            }
            intent.putStringArrayListExtra("third_party_usernamelist", arrayList2);
        }
        intent.putExtra("group_solitatire_flag", launchAAUI.f68343w1);
        if (launchAAUI.i7()) {
            intent.putStringArrayListExtra("group_solitatire_username_list", launchAAUI.f68349y1);
            intent.putStringArrayListExtra("group_solitatire_desc_list", launchAAUI.f68351z1);
        }
        intent.putExtra("maxUserNumber", launchAAUI.W.a());
        launchAAUI.startActivityForResult(intent, com.tencent.mm.plugin.appbrand.jsapi.i6.CTRL_INDEX);
        com.tencent.mm.plugin.report.service.g0.INSTANCE.c(13721, 3, 2);
    }
}
