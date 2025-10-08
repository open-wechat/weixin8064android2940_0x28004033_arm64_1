package rv2;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.LinkedList;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public class s1 implements me1.p {

    /* renamed from: a */
    public final /* synthetic */ a2 f349945a;

    public s1(a2 a2Var) {
        this.f349945a = a2Var;
    }

    @Override // me1.p
    public void a(View view, int i16, long j16) throws JSONException {
        yt2.l lVar;
        yt2.s sVar;
        a2 a2Var = this.f349945a;
        k0 k0Var = a2Var.f349741h.X1;
        if (i16 >= 0) {
            LinkedList linkedList = k0Var.f349868i;
            if (i16 < linkedList.size()) {
                lVar = (yt2.l) linkedList.get(i16);
            }
            if (!lVar.f439441e || lVar.f439442f) {
            }
            a2Var.f349751u = lVar;
            yt2.g0 g0Var = lVar.f439459z;
            if (!((g0Var == null || (sVar = g0Var.f439416e) == null) ? false : !x8.K0(sVar.f439480d)) || lVar.f439440d) {
                Bundle bundle = new Bundle();
                bundle.putBoolean("game_straight_to_publish", a2Var.f349749s);
                if (lVar.f439440d) {
                    ((x3) ((vt2.v1) bv4.n0.c(vt2.v1.class))).da(a2Var.getContext(), 7, lVar.f439452s, lVar.f439445i, null, null, a2Var.hashCode() & 65535, bundle, a2Var.f349750t);
                    return;
                } else {
                    ((x3) ((vt2.v1) bv4.n0.c(vt2.v1.class))).da(a2Var.getContext(), 7, lVar.f439452s, null, lVar.f439445i, lVar.f439444h, a2Var.hashCode() & 65535, bundle, a2Var.f349750t);
                    return;
                }
            }
            String str = lVar.f439452s;
            String str2 = lVar.f439453t;
            yt2.s sVar2 = lVar.f439459z.f439416e;
            Activity activity = (Activity) a2Var.getContext();
            if (sVar2 == null || activity == null) {
                return;
            }
            Intent intent = new Intent();
            intent.putExtra("key_game_video_appid", str);
            intent.putExtra("key_game_video_appname", str2);
            intent.putExtra("key_game_video_page_type", 1);
            intent.putExtra("key_game_video_encode_json_array", true);
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("jumpType", sVar2.f439481e);
            jSONObject.put("jumpUrl", sVar2.f439480d);
            lf0.e eVar = new lf0.e();
            eVar.q(jSONObject);
            String string = eVar.toString();
            kotlin.jvm.internal.o.f(string, "toString(...)");
            intent.putExtra("key_video_info", string);
            activity.setResult(-1, intent);
            activity.finish();
            return;
        }
        k0Var.getClass();
        lVar = null;
        if (lVar.f439441e) {
        }
    }
}
