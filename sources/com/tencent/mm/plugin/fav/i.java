package com.tencent.mm.plugin.fav;

import android.os.Looper;
import com.tencent.mm.autogen.events.FavoriteOperationEvent;
import com.tencent.mm.modelbase.p0;
import com.tencent.mm.modelbase.q0;
import com.tencent.mm.sdk.platformtools.m2;
import dl.ba;
import java.util.Map;
import r53.a4;
import vz1.f2;

/* loaded from: classes9.dex */
public class i implements a4 {
    @Override // r53.a4
    public q0 B6(String str, Map map, p0 p0Var) {
        m2.j("MicroMsg.Fav.FavNewXmlConsumer", "consumeNewXml subtype: %s values: %s", str, map.toString());
        str.getClass();
        if (str.equals("resendfavitem")) {
            FavoriteOperationEvent favoriteOperationEvent = new FavoriteOperationEvent();
            ba baVar = favoriteOperationEvent.f51591g;
            baVar.f212390a = 39;
            baVar.f212406q = (String) map.get(".sysmsg.favitem.favid");
            baVar.f212407r = (String) map.get(".sysmsg.favitem.dataidlist");
            favoriteOperationEvent.b(Looper.getMainLooper());
            f2.b(0);
            return null;
        }
        if (!str.equals("uploadfavitem")) {
            return null;
        }
        FavoriteOperationEvent favoriteOperationEvent2 = new FavoriteOperationEvent();
        ba baVar2 = favoriteOperationEvent2.f51591g;
        baVar2.f212390a = 38;
        baVar2.f212406q = (String) map.get(".sysmsg.favids");
        favoriteOperationEvent2.b(Looper.getMainLooper());
        f2.b(1);
        return null;
    }
}
