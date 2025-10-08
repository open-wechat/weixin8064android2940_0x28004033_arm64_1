package y42;

import android.content.Context;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import com.tencent.mm.protocal.protobuf.NativeInfo;
import com.tencent.mm.ui.MMFragmentActivity;
import fk2.p5;
import gl.d4;
import java.util.Iterator;
import java.util.LinkedList;
import org.json.JSONException;
import org.json.JSONObject;
import wq4.al2;
import wq4.c71;
import wq4.h71;
import wq4.vt2;
import wq4.w26;
import wq4.xo5;
import wq4.y20;

/* loaded from: classes2.dex */
public final class n {

    /* renamed from: a, reason: collision with root package name */
    public static final n f429654a = new n();

    public static void b(n nVar, Context context, View view, l0 infoEx, int i16, String str, l lVar, JSONObject jSONObject, xo5 xo5Var, int i17, Object obj) {
        int i18 = (i17 & 8) != 0 ? 0 : i16;
        String eid = (i17 & 16) != 0 ? "feed_jumpicon" : str;
        l lVar2 = (i17 & 32) != 0 ? null : lVar;
        JSONObject jSONObject2 = (i17 & 64) != 0 ? null : jSONObject;
        xo5 xo5Var2 = (i17 & 128) != 0 ? null : xo5Var;
        nVar.getClass();
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(infoEx, "infoEx");
        kotlin.jvm.internal.o.g(eid, "eid");
        d(nVar, context, view, eid, 1, infoEx, i18, 0, lVar2, jSONObject2, xo5Var2, 64, null);
    }

    public static void c(n nVar, Context context, View view, l0 infoEx, int i16, String str, l lVar, JSONObject jSONObject, xo5 xo5Var, int i17, Object obj) {
        int i18 = (i17 & 8) != 0 ? 0 : i16;
        String eid = (i17 & 16) != 0 ? "feed_jumpicon" : str;
        l lVar2 = (i17 & 32) != 0 ? null : lVar;
        JSONObject jSONObject2 = (i17 & 64) != 0 ? null : jSONObject;
        xo5 xo5Var2 = (i17 & 128) != 0 ? null : xo5Var;
        nVar.getClass();
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(infoEx, "infoEx");
        kotlin.jvm.internal.o.g(eid, "eid");
        d(nVar, context, view, eid, 0, infoEx, i18, 0, lVar2, jSONObject2, xo5Var2, 64, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:168:0x027a  */
    /* JADX WARN: Removed duplicated region for block: B:169:0x027c  */
    /* JADX WARN: Removed duplicated region for block: B:189:0x02c6  */
    /* JADX WARN: Removed duplicated region for block: B:211:0x031d  */
    /* JADX WARN: Removed duplicated region for block: B:214:0x0327  */
    /* JADX WARN: Removed duplicated region for block: B:220:0x034b  */
    /* JADX WARN: Removed duplicated region for block: B:223:0x0374  */
    /* JADX WARN: Removed duplicated region for block: B:227:0x0382  */
    /* JADX WARN: Removed duplicated region for block: B:228:0x0384  */
    /* JADX WARN: Removed duplicated region for block: B:229:0x0387  */
    /* JADX WARN: Removed duplicated region for block: B:232:0x038d  */
    /* JADX WARN: Removed duplicated region for block: B:233:0x0397  */
    /* JADX WARN: Removed duplicated region for block: B:235:0x039a  */
    /* JADX WARN: Removed duplicated region for block: B:236:0x039d  */
    /* JADX WARN: Removed duplicated region for block: B:239:0x03b7  */
    /* JADX WARN: Removed duplicated region for block: B:258:0x0144 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:273:0x015f A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:281:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0167 A[Catch: JSONException -> 0x0172, TRY_ENTER, TRY_LEAVE, TryCatch #1 {JSONException -> 0x0172, blocks: (B:80:0x0144, B:91:0x0167), top: B:258:0x0144 }] */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0178  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void d(y42.n r42, android.content.Context r43, android.view.View r44, java.lang.String r45, int r46, y42.l0 r47, int r48, int r49, y42.l r50, org.json.JSONObject r51, wq4.xo5 r52, int r53, java.lang.Object r54) {
        /*
            Method dump skipped, instructions count: 1088
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: y42.n.d(y42.n, android.content.Context, android.view.View, java.lang.String, int, y42.l0, int, int, y42.l, org.json.JSONObject, wq4.xo5, int, java.lang.Object):void");
    }

    public final void a(l lVar, h71 h71Var, JSONObject jSONObject, l0 l0Var) throws JSONException {
        Object next;
        if ((lVar == null ? -1 : m.f429641a[lVar.ordinal()]) == 1) {
            LinkedList<w26> style = l0Var.f429607a.getStyle();
            kotlin.jvm.internal.o.f(style, "getStyle(...)");
            Iterator<T> it = style.iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                w26 w26Var = (w26) next;
                if (w26Var.getInteger(2) == 23 && w26Var.getInteger(1) == 16) {
                    break;
                }
            }
            w26 w26Var2 = (w26) next;
            if (w26Var2 != null) {
                y20 y20Var = (y20) w26Var2.getCustom(31);
                int integer = y20Var != null ? y20Var.getInteger(5) : 0;
                c71 c71Var = new c71();
                c71Var.set(0, Integer.valueOf(integer));
                h71Var.set(5, c71Var);
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("button_action", integer);
                jSONObject.put("action_info", jSONObject2);
            }
        }
    }

    public final void e(Context context, BaseFinderFeed item, l0 infoEx, boolean z16) throws JSONException {
        String necessary_params;
        JSONObject jSONObject;
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(item, "item");
        kotlin.jvm.internal.o.g(infoEx, "infoEx");
        NativeInfo native_info = infoEx.f429607a.getNative_info();
        if (native_info == null || (necessary_params = native_info.getNecessary_params()) == null) {
            necessary_params = "";
        }
        try {
            jSONObject = new JSONObject(necessary_params);
        } catch (JSONException e16) {
            com.tencent.mm.sdk.platformtools.m2.e("Finder.JumperUtils", e16.getMessage(), null);
            jSONObject = null;
        }
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        vt2 vt2Var = new vt2();
        vt2Var.f412819d = jSONObject.optString(d4.COL_ID);
        vt2Var.f412820e = jSONObject.optInt("type");
        vt2Var.f412821f = jSONObject.optInt("sdk_version");
        vt2Var.f412828p = ah0.v.Y(t2.f429717a.q(necessary_params));
        p5 p5Var = p5.f230556a;
        jz jzVar = context instanceof MMFragmentActivity ? (jz) d05.z.f207384a.a((AppCompatActivity) context).a(jz.class) : null;
        al2 al2VarJ3 = jzVar != null ? jzVar.J3() : null;
        JSONObject jSONObject2 = new JSONObject();
        if (vt2Var.f412820e == 3) {
            String str = vt2Var.f412819d;
            jSONObject2.put("shooting_templateid", str != null ? str : "");
        } else {
            String str2 = vt2Var.f412819d;
            jSONObject2.put("templateId", str2 != null ? str2 : "");
        }
        jSONObject2.put("feedid", ah0.v.t(item.getItemId()));
        p5Var.d(al2VarJ3, "shoot_same_video", z16, jSONObject2);
    }

    public final void f(Context context, BaseFinderFeed baseFinderFeed, l0 l0Var, int i16) throws JSONException {
        String necessary_params;
        JSONObject jSONObject;
        NativeInfo native_info = l0Var.f429607a.getNative_info();
        if (native_info == null || (necessary_params = native_info.getNecessary_params()) == null) {
            necessary_params = "";
        }
        String str = necessary_params;
        try {
            jSONObject = new JSONObject(str);
        } catch (JSONException e16) {
            com.tencent.mm.sdk.platformtools.m2.e("Finder.JumperUtils", e16.getMessage(), null);
            jSONObject = null;
        }
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        vt2 vt2Var = new vt2();
        vt2Var.f412819d = jSONObject.optString(d4.COL_ID);
        vt2Var.f412820e = jSONObject.optInt("type");
        vt2Var.f412821f = jSONObject.optInt("sdk_version");
        vt2Var.f412828p = ah0.v.Y(t2.f429717a.q(str));
        if (i16 == 91) {
            fk2.k2.M(fk2.k2.f230402a, context, 62, null, 0L, 0, 28, null);
        }
        long itemId = baseFinderFeed.getItemId();
        kotlin.jvm.internal.o.g(context, "context");
        jz jzVar = context instanceof MMFragmentActivity ? (jz) d05.z.f207384a.a((AppCompatActivity) context).a(jz.class) : null;
        fk2.k2.f230402a.J(context, i16, vt2Var, itemId, jzVar != null ? jzVar.J3().getInteger(5) : 0);
    }
}
