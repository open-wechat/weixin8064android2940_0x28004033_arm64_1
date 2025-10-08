package e32;

import android.content.Context;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.autogen.mmdata.rpt.FinderBulletPostStruct;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import com.tencent.mm.ui.MMFragmentActivity;
import dz0.w6;
import fk2.f3;
import fk2.p5;
import org.json.JSONException;
import org.json.JSONObject;
import sf2.r1;
import to2.i2;
import wq4.al2;
import wq4.sm;

/* loaded from: classes2.dex */
public final class y {

    /* renamed from: a */
    public static final y f218296a = new y();

    public final void a(Context context, al2 al2Var, String eid, boolean z16, JSONObject udfKv, boolean z17, int i16) throws JSONException {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(eid, "eid");
        kotlin.jvm.internal.o.g(udfKv, "udfKv");
        if (i16 == 0) {
            udfKv.put("bullet_screen_belong", "other");
        } else if (i16 == 1) {
            udfKv.put("bullet_screen_belong", "my");
        } else if (i16 == 2) {
            udfKv.put("bullet_screen_belong", "author");
        }
        udfKv.put("sub_obj_type", z17 ? 1 : 0);
        udfKv.put("screen_type", context.getResources().getConfiguration().orientation != 2 ? 2 : 1);
        p5.e(p5.f230556a, al2Var, eid, z16 ? 1 : 0, udfKv, false, 16, null);
    }

    public final void c(Context context, sm bulletInfo, r1 feedObject, int i16, boolean z16) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(bulletInfo, "bulletInfo");
        kotlin.jvm.internal.o.g(feedObject, "feedObject");
        FinderBulletPostStruct finderBulletPostStruct = new FinderBulletPostStruct();
        finderBulletPostStruct.f53736d = finderBulletPostStruct.b("bs_id", ah0.v.t(bulletInfo.getLong(0)), true);
        finderBulletPostStruct.f53737e = finderBulletPostStruct.b("feed_id", ah0.v.t(feedObject.getItemId()), true);
        finderBulletPostStruct.f53738f = finderBulletPostStruct.b("bs_content", bulletInfo.getString(2), true);
        finderBulletPostStruct.f53739g = z16 ? 1 : 2;
        finderBulletPostStruct.f53740h = bulletInfo.getInteger(4);
        finderBulletPostStruct.f53741i = i16;
        finderBulletPostStruct.f53742j = context.getResources().getConfiguration().orientation == 2 ? 1 : 2;
        finderBulletPostStruct.f53743k = 1;
        finderBulletPostStruct.f53744l = ((i2) d05.u.f207372a.e(w6.class).a(i2.class)).B3(feedObject.getItemId()) + 1;
        if (z16) {
            String strA = j42.j.a(ph5.c1.j(new oh5.l("bs_id", finderBulletPostStruct.f53736d), new oh5.l("feed_id", finderBulletPostStruct.f53737e), new oh5.l("bs_content", finderBulletPostStruct.f53738f), new oh5.l("bs_status", Integer.valueOf(finderBulletPostStruct.f53739g)), new oh5.l("bs_createtime", Long.valueOf(finderBulletPostStruct.f53740h)), new oh5.l("post_play_sec", Long.valueOf(finderBulletPostStruct.f53741i)), new oh5.l("screen_type", Integer.valueOf(finderBulletPostStruct.f53742j)), new oh5.l("bs_type", Integer.valueOf(finderBulletPostStruct.f53743k)), new oh5.l("post_play_times", Integer.valueOf(finderBulletPostStruct.f53744l))));
            fk2.i0 i0Var = fk2.i0.f230361a;
            jz jzVar = context instanceof MMFragmentActivity ? (jz) d05.z.f207384a.a((AppCompatActivity) context).a(jz.class) : null;
            fk2.i0.h(i0Var, jzVar != null ? jzVar.J3() : null, feedObject.getFeedObject(), 50, j42.j.a(ph5.c1.j(new oh5.l("feedActionType", 50), new oh5.l("strValue", strA))), 0, null, 48, null);
        }
        finderBulletPostStruct.k();
        ((f3) bv4.n0.c(f3.class)).Dg(finderBulletPostStruct);
    }

    public final void d(View targetView, Context context, sm bulletInfo, long j16, int i16, boolean z16) {
        kotlin.jvm.internal.o.g(targetView, "targetView");
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(bulletInfo, "bulletInfo");
        lq1.v vVar = (lq1.v) bv4.n0.c(lq1.v.class);
        oh5.l[] lVarArr = new oh5.l[9];
        lVarArr[0] = new oh5.l("view_id", "bs_agree_button");
        lVarArr[1] = new oh5.l("bs_id", ah0.v.t(bulletInfo.getLong(0)));
        lVarArr[2] = new oh5.l("bs_content", bulletInfo.getString(2));
        lVarArr[3] = new oh5.l("bs_status", Integer.valueOf(z16 ? 1 : 2));
        lVarArr[4] = new oh5.l("post_play_sec", Long.valueOf(i16));
        lVarArr[5] = new oh5.l("screen_type", Integer.valueOf(context.getResources().getConfiguration().orientation == 2 ? 1 : 2));
        lVarArr[6] = new oh5.l("bs_type", 1);
        lVarArr[7] = new oh5.l("post_play_times", Integer.valueOf(((i2) d05.u.f207372a.e(w6.class).a(i2.class)).B3(j16) + 1));
        lVarArr[8] = new oh5.l("feed_id", ah0.v.t(j16));
        ((kq1.a) vVar).hc("post_bs", targetView, ph5.c1.j(lVarArr), 25496);
    }
}
