package fk2;

import android.content.Context;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.MMFragmentActivity;
import com.tencent.thumbplayer.tplayer.plugins.ITPEventID;
import org.json.JSONException;
import org.json.JSONObject;
import wq4.al2;

/* loaded from: classes2.dex */
public final class n3 {

    /* renamed from: a, reason: collision with root package name */
    public static final n3 f230498a = new n3();

    /* renamed from: b, reason: collision with root package name */
    public static long f230499b;

    /* renamed from: c, reason: collision with root package name */
    public static JSONObject f230500c;

    public final void a(tw4.g4 menu) throws JSONException {
        JSONObject jSONObject;
        JSONObject jSONObject2;
        JSONObject jSONObject3;
        JSONObject jSONObject4;
        kotlin.jvm.internal.o.g(menu, "menu");
        if (menu.findItem(103) != null && (jSONObject4 = f230500c) != null) {
            jSONObject4.put("button_forward_friendcircle", 1);
        }
        if (menu.findItem(102) != null && (jSONObject3 = f230500c) != null) {
            jSONObject3.put("button_forward_friend", 1);
        }
        if (menu.findItem(113) != null && (jSONObject2 = f230500c) != null) {
            jSONObject2.put("textstatus_in_menu", 1);
        }
        if (menu.findItem(114) == null || (jSONObject = f230500c) == null) {
            return;
        }
        jSONObject.put("button_set_bell", 1);
    }

    public final void b(tw4.g4 menu) throws JSONException {
        JSONObject jSONObject;
        JSONObject jSONObject2;
        JSONObject jSONObject3;
        JSONObject jSONObject4;
        JSONObject jSONObject5;
        JSONObject jSONObject6;
        JSONObject jSONObject7;
        JSONObject jSONObject8;
        JSONObject jSONObject9;
        kotlin.jvm.internal.o.g(menu, "menu");
        if (menu.findItem(ITPEventID.RICH_MEDIA_SYNCHRONIZER_RELEASE) != null && (jSONObject9 = f230500c) != null) {
            jSONObject9.put("button_minimize", 1);
        }
        if (menu.findItem(116) != null && (jSONObject8 = f230500c) != null) {
            jSONObject8.put("button_speedplay", 1);
        }
        if (menu.findItem(109) != null && (jSONObject7 = f230500c) != null) {
            jSONObject7.put("button_original_sound", 1);
        }
        if (menu.findItem(99) != null && (jSONObject6 = f230500c) != null) {
            jSONObject6.put("button_uninterested", 1);
        }
        if (menu.findItem(101) != null && (jSONObject5 = f230500c) != null) {
            jSONObject5.put("button_complaint", 1);
        }
        if (menu.findItem(202) != null && (jSONObject4 = f230500c) != null) {
            jSONObject4.put("launch_promotion", 1);
        }
        if (menu.findItem(207) != null && (jSONObject3 = f230500c) != null) {
            jSONObject3.put("copy_id", 1);
        }
        if (menu.findItem(ITPEventID.RICH_MEDIA_SYNCHRONIZER_RESET) != null && (jSONObject2 = f230500c) != null) {
            jSONObject2.put("close_auto_slide", 1);
        }
        if (menu.findItem(305) != null && (jSONObject = f230500c) != null) {
            jSONObject.put("open_auto_slide", 1);
        }
        JSONObject jSONObject10 = f230500c;
        if (jSONObject10 != null) {
            jSONObject10.put("button_cancel", 1);
        }
    }

    public final void c(Context context, String eid, long j16, int i16) throws JSONException {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(eid, "eid");
        p5 p5Var = p5.f230556a;
        jz jzVar = context instanceof MMFragmentActivity ? (jz) d05.z.f207384a.a((AppCompatActivity) context).a(jz.class) : null;
        al2 al2VarJ3 = jzVar != null ? jzVar.J3() : null;
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("from_action", i16);
        jSONObject.put("feedid", ah0.v.t(j16));
        p5.e(p5Var, al2VarJ3, eid, 1, jSONObject, false, 16, null);
    }

    public final void d(MMActivity context, long j16, int i16) throws JSONException {
        kotlin.jvm.internal.o.g(context, "context");
        p5 p5Var = p5.f230556a;
        jz jzVar = (jz) d05.z.f207384a.a(context).a(jz.class);
        al2 al2VarJ3 = jzVar != null ? jzVar.J3() : null;
        JSONObject jSONObject = f230500c;
        if (jSONObject != null) {
            jSONObject.put("feedid", ah0.v.t(j16));
            jSONObject.put("from_action", i16);
        } else {
            jSONObject = new JSONObject();
            jSONObject.put("feedid", ah0.v.t(j16));
            jSONObject.put("from_action", i16);
        }
        p5Var.d(al2VarJ3, "channel_feedcard_moreActionPanel", false, jSONObject);
        f230500c = null;
    }

    public final void e(MMActivity context, String userName, long j16, int i16) throws JSONException {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(userName, "userName");
        p5 p5Var = p5.f230556a;
        jz jzVar = (jz) d05.z.f207384a.a(context).a(jz.class);
        al2 al2VarJ3 = jzVar != null ? jzVar.J3() : null;
        JSONObject jSONObject = new JSONObject();
        jSONObject.put(gl.d4.COL_USERNAME, userName);
        jSONObject.put("menu_exp_time", f230499b);
        jSONObject.put("from_action", i16);
        jSONObject.put("feedid", ah0.v.t(j16));
        p5.e(p5Var, al2VarJ3, "icon_recent_forward", 1, jSONObject, false, 16, null);
    }
}
