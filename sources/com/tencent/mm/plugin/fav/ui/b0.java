package com.tencent.mm.plugin.fav.ui;

import com.tencent.kinda.framework.widget.tools.ConstantsKinda;
import com.tencent.mm.plugin.mmsight.segment.FFmpegMetadataRetriever;
import java.util.HashMap;
import wq4.wk0;
import wq4.zk0;

/* loaded from: classes7.dex */
public abstract class b0 {
    public static boolean a(wk0 wk0Var) {
        if (wk0Var == null) {
            return false;
        }
        return wk0Var.f413504h == 3 || wk0Var.f413508o == 1;
    }

    public static HashMap b(vz1.d2 d2Var) {
        wk0 wk0Var = d2Var.field_favProto.I;
        zk0 zk0VarG = vz1.o1.G(d2Var);
        String str = String.format("file://%s", vz1.o1.U(zk0VarG));
        if (!com.tencent.mm.vfs.w6.k(str)) {
            str = String.format("file://%s", vz1.o1.x(zk0VarG));
        }
        HashMap map = new HashMap();
        map.put("desc", d2Var.field_favProto.f410846q);
        map.put("type", 2);
        map.put(FFmpegMetadataRetriever.METADATA_KEY_TITLE, d2Var.field_favProto.f410846q);
        map.put(ConstantsKinda.INTENT_LITEAPP_APPID, wk0Var.f413501e);
        map.put("pkg_type", Integer.valueOf(wk0Var.f413502f));
        map.put("pkg_version", Integer.valueOf(wk0Var.f413507n));
        map.put("img_url", str);
        map.put("is_dynamic", Boolean.FALSE);
        map.put("cache_key", "");
        map.put(ConstantsKinda.INTENT_LITEAPP_PATH, wk0Var.f413505i);
        map.put("subType", Integer.valueOf(wk0Var.f413511r));
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FavAppBrandLogic", "buildAppBrandMsgParamsForIntent image path:%s", str);
        return map;
    }
}
