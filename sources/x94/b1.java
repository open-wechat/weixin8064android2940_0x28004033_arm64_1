package x94;

import android.content.Intent;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.DoFavoriteEvent;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.d3;
import com.tencent.mm.ui.MMActivity;
import dl.d4;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import mh4.f2;
import nt0.w1;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import wq4.bm0;
import wq4.ja6;
import wq4.lm0;
import wq4.ma6;
import wq4.t20;
import wq4.tl0;
import wq4.zk0;

/* loaded from: classes13.dex */
public class b1 {

    /* renamed from: b */
    public static final b1 f421620b = new b1();

    /* renamed from: a */
    public ma6 f421621a;

    public void a(MMActivity mMActivity, ja6 ja6Var, ma6 ma6Var) {
        DoFavoriteEvent doFavoriteEvent = new DoFavoriteEvent();
        tl0 tl0Var = new tl0();
        bm0 bm0Var = new bm0();
        zk0 zk0Var = new zk0();
        String string = x8.K0(ma6Var.f404811p) ? mMActivity.getString(R.string.hsm) : ma6Var.f404811p;
        zk0Var.N0(ma6Var.f404809n);
        zk0Var.R0(ma6Var.f404810o);
        zk0Var.p0(string);
        zk0Var.s0(ma6Var.f404813q);
        zk0Var.A0(true);
        zk0Var.B0(true);
        zk0Var.k0(5);
        lm0 lm0Var = new lm0();
        lm0Var.p(ma6Var.f404813q);
        lm0Var.r(ma6Var.f404810o);
        lm0Var.j(string);
        tl0Var.s(lm0Var);
        f2 f2Var = new f2();
        f2Var.f305129b = ma6Var.f404806h;
        f2Var.f305130c = ma6Var.f404820x;
        f2Var.f305131d = ja6Var.f402225m;
        f2Var.f305132e = ma6Var.f404819w;
        f2Var.f305133f = 100201L;
        f2Var.f305134g = ma6Var.f404809n;
        f2Var.f305135h = ma6Var.f404810o;
        f2Var.f305136i = ma6Var.f404811p;
        f2Var.f305137j = ma6Var.f404813q;
        f2Var.f305138k = ma6Var.f404814r;
        f2Var.f305139l = ma6Var.f404815s;
        f2Var.f305140m = ma6Var.f404816t;
        f2Var.f305141n = ma6Var.f404817u;
        f2Var.f305142o = ma6Var.f404821y;
        f2Var.f305143p = ma6Var.f404822z;
        LinkedList linkedList = new LinkedList();
        linkedList.addAll(ja6Var.f402229q);
        linkedList.addAll(ma6Var.W);
        f2Var.f305145r = h94.b0.s(ma6Var.D).toString();
        f2Var.f305144q = c(linkedList).toString();
        f2Var.f305146s = ma6Var.M;
        f2Var.f305147t = ma6Var.f404804f;
        StringBuilder sb6 = new StringBuilder();
        f2Var.c(sb6, null, null, null, 0, 0);
        lm0Var.s(sb6.toString());
        bm0Var.e(w1.s());
        bm0Var.j(w1.s());
        bm0Var.g(3);
        bm0Var.c(System.currentTimeMillis());
        bm0Var.f(ma6Var.f404809n);
        bm0Var.i(ma6Var.f404809n);
        String str = zk0Var.f416077d;
        d4 d4Var = doFavoriteEvent.f51437g;
        d4Var.f212560d = str;
        d4Var.f212557a = tl0Var;
        d4Var.f212569m = 25;
        d4Var.getClass();
        d4Var.f212559c = 5;
        d4Var.f212565i = mMActivity;
        tl0Var.o(bm0Var);
        tl0Var.f410838f.add(zk0Var);
        doFavoriteEvent.e();
    }

    public void b(b bVar, int i16, int i17, Intent intent) {
        ArrayList<String> stringArrayListExtra;
        if (i16 == 1024) {
            if (i17 == -1) {
                co.a.makeText(a3.f181960a, R.string.yi, 1).show();
                h94.d0.h(bVar.v0(), this.f421621a, "1", w1.s(), "");
                return;
            }
            return;
        }
        if (i16 != 2048 || i17 != -1 || (stringArrayListExtra = intent.getStringArrayListExtra("SendMsgUsernames")) == null || stringArrayListExtra.size() <= 0) {
            return;
        }
        StringBuilder sb6 = new StringBuilder("");
        StringBuilder sb7 = new StringBuilder("");
        Iterator<String> it = stringArrayListExtra.iterator();
        while (it.hasNext()) {
            String next = it.next();
            if (d3.E4(next)) {
                sb6.append("3;");
            } else {
                sb6.append("2;");
            }
            sb7.append(next);
            sb7.append(";");
        }
        h94.d0.h(bVar.v0(), this.f421621a, sb6.toString(), w1.s(), sb7.toString());
    }

    public final JSONArray c(List list) throws JSONException {
        JSONArray jSONArray = new JSONArray();
        for (int i16 = 0; i16 < list.size(); i16++) {
            try {
                JSONObject jSONObject = new JSONObject();
                t20 t20Var = (t20) list.get(i16);
                jSONObject.put("key", t20Var.f410410d);
                jSONObject.put("uintValue", t20Var.f410411e);
                jSONObject.put("textValue", t20Var.f410412f);
                jSONArray.put(jSONObject);
            } catch (Exception unused) {
            }
        }
        return jSONArray;
    }
}
