package kv2;

import com.tencent.kinda.framework.app.KindaConfigCacheStg;
import com.tencent.mm.plugin.game.luggage.ipc.CommonLogicTask;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.io.UnsupportedEncodingException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import wq4.jl3;
import wq4.y94;

/* loaded from: classes6.dex */
public class c {

    /* renamed from: a, reason: collision with root package name */
    public List f294259a;

    /* renamed from: b, reason: collision with root package name */
    public final Map f294260b = new HashMap();

    public c(String str) throws UnsupportedEncodingException {
        this.f294259a = lk4.a.f298583a;
        try {
            CommonLogicTask commonLogicTask = new CommonLogicTask();
            commonLogicTask.f131161g = 9;
            commonLogicTask.f131160f.putString("game_hv_menu_appid", str);
            commonLogicTask.e();
            String string = commonLogicTask.f131160f.getString("game_hv_menu_pbcache");
            if (!x8.K0(string)) {
                byte[] bytes = string.getBytes(KindaConfigCacheStg.SAVE_CHARSET);
                jl3 jl3Var = new jl3();
                LinkedList linkedList = jl3Var.f402518d;
                jl3Var.parseFrom(bytes);
                if (!x8.L0(linkedList)) {
                    this.f294259a = linkedList;
                    m2.j("MicroMsg.H5GameMenuHelp", "use net menu data", null);
                }
            }
        } catch (Exception e16) {
            m2.e("MicroMsg.H5GameMenuHelp", "get cache hv game menu fail! exception:%s", e16.getMessage());
        }
        Collections.sort(this.f294259a, new b(this));
        int i16 = ((y94) this.f294259a.get(r6.size() - 1)).f415016i;
        ArrayList arrayList = new ArrayList();
        for (int i17 = 0; i17 < i16; i17++) {
            arrayList.add(null);
        }
        for (y94 y94Var : this.f294259a) {
            int i18 = y94Var.f415016i;
            if (i18 > 0 && i18 <= arrayList.size()) {
                arrayList.set(y94Var.f415016i - 1, y94Var);
            }
        }
        this.f294259a = arrayList;
        a(new q(1));
        a(new m(2));
        a(new t(3));
        a(new p(4));
        a(new r(7));
        a(new j(8));
        a(new l(10));
    }

    public final void a(a aVar) {
        this.f294260b.put(Integer.valueOf(aVar.f294258a), aVar);
    }
}
