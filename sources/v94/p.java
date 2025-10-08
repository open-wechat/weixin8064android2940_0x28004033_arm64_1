package v94;

import android.content.Context;
import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.c1;
import bv4.n0;
import com.tencent.mm.plugin.finder.extension.reddot.ra;
import com.tencent.mm.sdk.platformtools.a3;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes9.dex */
public final class p {

    /* renamed from: a */
    public static final p f380460a = new p();

    public final void a(Map map, ra raVar) {
        String str;
        map.put("tipsid", raVar.field_tipsId);
        map.put("ext_reportinfo", raVar.field_ctrInfo.f404147t);
        long j16 = raVar.c1().getLong(0);
        if (j16 == 0) {
            str = "0";
        } else if (j16 > 0) {
            str = Long.toString(j16, 10);
        } else {
            char[] cArr = new char[64];
            long j17 = (j16 >>> 1) / 5;
            long j18 = 10;
            int i16 = 63;
            cArr[63] = Character.forDigit((int) (j16 - (j17 * j18)), 10);
            while (j17 > 0) {
                i16--;
                cArr[i16] = Character.forDigit((int) (j17 % j18), 10);
                j17 /= j18;
            }
            str = new String(cArr, i16, 64 - i16);
        }
        map.put("object_id", str);
        map.put("ctrl_type", Integer.valueOf(raVar.field_ctrInfo.f404135e));
    }

    public final void b(Context context, String str, int i16) {
        HashMap map = new HashMap();
        map.put("view_id", "ws_tab_tips_bubble");
        Context context2 = a3.f181960a;
        kotlin.jvm.internal.o.f(context2, "getContext(...)");
        map.put("my_finder_username", np2.c.e(context2));
        kotlin.jvm.internal.o.g(context, "context");
        d05.z zVar = d05.z.f207384a;
        if (!(context instanceof AppCompatActivity)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        c1 c1VarA = zVar.a((AppCompatActivity) context).a(r94.d.class);
        kotlin.jvm.internal.o.f(c1VarA, "get(...)");
        map.put("in_tab_reddot_info", ((r94.d) c1VarA).B3(false).a());
        map.put("tab_category_id", Integer.valueOf(i16));
        ((kq1.a) ((lq1.v) n0.c(lq1.v.class))).Qb(str, null, map, 3, false);
    }
}
