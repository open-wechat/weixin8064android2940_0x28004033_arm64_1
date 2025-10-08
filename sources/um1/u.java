package um1;

import android.text.TextUtils;
import com.tencent.mm.sdk.platformtools.da;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.Map;

/* loaded from: classes13.dex */
public abstract class u {
    public static int a(String str) {
        if (TextUtils.isEmpty(str) || !a0.y(str)) {
            return 0;
        }
        return x8.O(str, 0);
    }

    public static rn0.q b(cm1.j jVar, String str, int i16) {
        int i17;
        if (jVar == null) {
            return null;
        }
        if (i16 == 23) {
            i16 = 2;
            i17 = 1;
        } else {
            i17 = 0;
        }
        StringBuilder sb6 = new StringBuilder();
        rn0.q qVar = new rn0.q();
        if (jVar.x0() != null) {
            qVar.f347423f = jVar.Z().f409245d;
            qVar.f347427g = jVar.x0().f397569n;
            qVar.f347435i = 16;
            qVar.I = 0;
            qVar.f347471r = 3;
            qVar.f347415d = jVar.x0().f397563f;
            qVar.Z = 0;
            qVar.f347499y = jVar.x0().f397562e;
            qVar.U0 = i16;
            qVar.T0 = jVar.x0().f397568m;
            qVar.f347439j = jVar.x0().A;
        }
        StringBuilder sb7 = new StringBuilder("<from_username>");
        sb7.append(jVar.a());
        sb7.append("</from_username>");
        if (a0.u(i16)) {
            sb7.append("<card_id>");
            sb7.append(jVar.f());
            sb7.append("</card_id>");
        } else if (i16 == 5) {
            sb7.append("<card_id>");
            sb7.append(jVar.g());
            sb7.append("</card_id>");
        }
        sb7.append("<card_type>");
        sb7.append(jVar.x0().f397566i);
        sb7.append("</card_type><from_scene>");
        sb7.append(i16);
        sb7.append("</from_scene><color>");
        sb7.append(jVar.x0().f397571p);
        sb7.append("</color><card_type_name>");
        sb7.append(jVar.x0().f397589y);
        sb7.append("</card_type_name><brand_name>");
        sb7.append(jVar.x0().f397568m);
        sb7.append("</brand_name>");
        if (TextUtils.isEmpty(str)) {
            sb7.append("<card_ext></card_ext>");
        } else {
            sb7.append("<card_ext>");
            sb7.append(str);
            sb7.append("</card_ext>");
        }
        sb7.append("<is_recommend>");
        sb7.append(i17);
        sb7.append("</is_recommend><recommend_card_id>");
        sb7.append(jVar.g());
        sb7.append("</recommend_card_id>");
        sb6.append(sb7.toString());
        qVar.S0 = sb6.toString();
        qVar.R0 = rn0.q.t(qVar, null, null);
        return qVar;
    }

    public static String c(gm1.f fVar) {
        StringBuilder sb6 = new StringBuilder("<from_username>");
        sb6.append(fVar.f254402a);
        sb6.append("</from_username><card_id>");
        sb6.append(fVar.f254403b);
        sb6.append("</card_id><card_type>");
        sb6.append(fVar.f254404c);
        sb6.append("</card_type><from_scene>");
        sb6.append(fVar.f254405d);
        sb6.append("</from_scene><color>");
        sb6.append(fVar.f254406e);
        sb6.append("</color><card_type_name>");
        sb6.append(fVar.f254407f);
        sb6.append("</card_type_name><brand_name>");
        sb6.append(fVar.f254408g);
        sb6.append("</brand_name>");
        if (TextUtils.isEmpty(fVar.f254409h)) {
            sb6.append("<card_ext></card_ext>");
        } else {
            sb6.append("<card_ext>");
            sb6.append(fVar.f254409h);
            sb6.append("</card_ext>");
        }
        sb6.append("<is_recommend>");
        sb6.append(fVar.f254410i);
        sb6.append("</is_recommend><recommend_card_id>");
        sb6.append(fVar.f254411j);
        sb6.append("</recommend_card_id>");
        return sb6.toString();
    }

    public static gm1.f d(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        gm1.f fVar = new gm1.f();
        Map mapC = da.c(str, "msg", null);
        if (mapC == null) {
            return fVar;
        }
        fVar.f254402a = (String) mapC.get(".msg.appmsg.carditem.from_username");
        fVar.f254403b = (String) mapC.get(".msg.appmsg.carditem.card_id");
        fVar.f254404c = a((String) mapC.get(".msg.appmsg.carditem.card_type"));
        fVar.f254405d = a((String) mapC.get(".msg.appmsg.carditem.from_scene"));
        fVar.f254406e = (String) mapC.get(".msg.appmsg.carditem.color");
        fVar.f254407f = (String) mapC.get(".msg.appmsg.carditem.card_type_name");
        fVar.f254408g = (String) mapC.get(".msg.appmsg.carditem.brand_name");
        fVar.f254409h = (String) mapC.get(".msg.appmsg.carditem.card_ext");
        fVar.f254410i = a((String) mapC.get(".msg.appmsg.carditem.is_recommend"));
        fVar.f254411j = (String) mapC.get(".msg.appmsg.carditem.recommend_card_id");
        return fVar;
    }
}
