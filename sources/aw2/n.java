package aw2;

import android.text.TextUtils;
import bv4.n0;
import com.tencent.mm.plugin.game.model.LocalTabCornerSetting;
import com.tencent.mm.plugin.game.ui.chat_tab.GameTabData2;
import com.tencent.mm.sdk.platformtools.k2;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import cs.q0;
import ds.i0;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;

/* loaded from: classes9.dex */
public abstract class n {
    public static boolean a(GameTabData2 gameTabData2) {
        if (gameTabData2 == null || x8.L0(gameTabData2.a())) {
            return false;
        }
        Iterator it = ((ArrayList) gameTabData2.a()).iterator();
        loop0: while (it.hasNext()) {
            GameTabData2.TabItem tabItem = (GameTabData2.TabItem) it.next();
            if (!x8.L0(tabItem.F)) {
                Iterator it5 = tabItem.F.iterator();
                while (it5.hasNext()) {
                    if (TextUtils.equals(((LocalTabCornerSetting) it5.next()).f131747d, "chat")) {
                        break loop0;
                    }
                }
            }
        }
        return true;
    }

    public static void b(com.tencent.mm.pluginsdk.model.app.m mVar) {
        boolean z16;
        boolean zUpdate;
        if (mVar == null) {
            m2.e("MicroMsg.GameDataUtil", "Null appInfo", null);
            return;
        }
        if (x8.K0(mVar.field_appId)) {
            m2.e("MicroMsg.GameDataUtil", "Invalid appId", null);
            return;
        }
        String str = mVar.field_appId;
        ((cs.c) ((i0) n0.c(i0.class))).getClass();
        com.tencent.mm.pluginsdk.model.app.m mVarG = com.tencent.mm.pluginsdk.model.app.w.g(str);
        if (mVarG == null) {
            mVarG = new com.tencent.mm.pluginsdk.model.app.m();
            mVarG.field_appId = str;
            z16 = true;
        } else {
            z16 = false;
        }
        String strD = k2.d();
        if (strD.equals("zh_CN")) {
            mVarG.field_appName = mVar.field_appName;
        } else if (strD.equals("zh_TW") || strD.equals("zh_HK")) {
            mVarG.field_appName_tw = mVar.field_appName;
        } else {
            mVarG.field_appName_en = mVar.field_appName;
        }
        mVarG.field_appType = mVar.field_appType;
        mVarG.field_packageName = mVar.field_packageName;
        mVarG.I0(mVar.f250658J);
        mVarG.G0(mVar.P);
        mVarG.F0(mVar.T);
        mVarG.J0(mVar.Q);
        mVarG.W = mVar.W;
        mVarG.X = mVar.X;
        mVarG.U = mVar.U;
        mVarG.V = mVar.V;
        mVarG.Z = mVar.Z;
        mVarG.A = true;
        if (!x8.K0(mVar.M)) {
            mVarG.M = mVar.M;
            mVarG.A = true;
        }
        if (z16) {
            ((q0) ((ds.q0) n0.c(ds.q0.class))).getClass();
            zUpdate = qd3.p.sa().insert(mVarG);
            ((cs.a) rd3.e.a()).da(str);
        } else {
            int i16 = mVarG.field_appVersion;
            if (i16 < mVar.field_appVersion) {
                m2.j("MicroMsg.GameDataUtil", "oldVersion = %s, newVersion = %s", Integer.valueOf(i16), Integer.valueOf(mVar.field_appVersion));
                ((q0) ((ds.q0) n0.c(ds.q0.class))).getClass();
                zUpdate = qd3.p.sa().update(mVarG, new String[0]);
                ((cs.a) rd3.e.a()).da(str);
            } else {
                if (x8.K0(mVarG.field_appIconUrl) ? true : x8.K0(mVar.field_appIconUrl) ? false : !mVarG.field_appIconUrl.equals(mVar.field_appIconUrl)) {
                    m2.j("MicroMsg.GameDataUtil", "oldIcon = %s, newIcon = %s", mVarG.field_appIconUrl, mVar.field_appIconUrl);
                    mVarG.field_appIconUrl = mVar.field_appIconUrl;
                    ((q0) ((ds.q0) n0.c(ds.q0.class))).getClass();
                    zUpdate = qd3.p.sa().update(mVarG, new String[0]);
                    ((q0) ((ds.q0) n0.c(ds.q0.class))).getClass();
                    qd3.p.ga().a(str, 1);
                    ((q0) ((ds.q0) n0.c(ds.q0.class))).getClass();
                    qd3.p.ga().a(str, 2);
                    ((q0) ((ds.q0) n0.c(ds.q0.class))).getClass();
                    qd3.p.ga().a(str, 3);
                    ((q0) ((ds.q0) n0.c(ds.q0.class))).getClass();
                    qd3.p.ga().a(str, 4);
                    ((q0) ((ds.q0) n0.c(ds.q0.class))).getClass();
                    qd3.p.ga().a(str, 5);
                } else {
                    ((q0) ((ds.q0) n0.c(ds.q0.class))).getClass();
                    zUpdate = qd3.p.sa().update(mVarG, new String[0]);
                }
            }
        }
        m2.j("MicroMsg.GameDataUtil", "Saving AppInfo, appId: %s, insert?: %s, return: %s", str, Boolean.valueOf(z16), Boolean.valueOf(zUpdate));
    }

    public static void c(LinkedList linkedList) {
        if (linkedList == null) {
            m2.e("MicroMsg.GameDataUtil", "Null appInfos", null);
            return;
        }
        Iterator it = linkedList.iterator();
        while (it.hasNext()) {
            b((com.tencent.mm.pluginsdk.model.app.m) it.next());
        }
    }
}
