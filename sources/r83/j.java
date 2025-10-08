package r83;

import android.content.Context;
import android.graphics.Paint;
import android.graphics.Rect;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.plugin.multitalk.ilinkservice.i4;
import com.tencent.mm.plugin.multitalk.ilinkservice.w;
import com.tencent.mm.plugin.multitalk.model.e3;
import com.tencent.mm.sdk.platformtools.k2;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.r4;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.pg;
import com.tencent.mm.ui.qg;
import iw1.d0;
import iw1.e0;
import java.util.Arrays;
import kotlin.jvm.internal.o;
import v55.c1;
import v55.y;

/* loaded from: classes12.dex */
public final class j {

    /* renamed from: a */
    public static final j f343390a = new j();

    public static final boolean a() {
        r4 r4VarH = r4.H("mmkv_screen_project_info");
        o.f(r4VarH, "getMMKV(...)");
        return r4VarH.getBoolean("screen_project_has_been_educated", false);
    }

    public static final int c(String str) {
        if (x8.K0(str) || e3.sa().f141370t == null) {
            return -1;
        }
        e3.sa().f141370t.getClass();
        w wVarB = i4.INSTANCE.f140822f.b(str);
        if (wVarB != null) {
            return wVarB.f141039a;
        }
        return -1;
    }

    public static final String d() {
        String strB = f343390a.b();
        if (x8.K0(strB)) {
            return null;
        }
        try {
            return new lf0.g(strB).optString("talking");
        } catch (Exception e16) {
            m2.n("MicroMsg.MultitalkUtils", e16, "getMulitalkMemberListSizeWording error", new Object[0]);
            return null;
        }
    }

    public static final int e() {
        return ((oy1.e) ((e0) n0.c(e0.class))).sa(d0.clicfg_multitalk_max_limited_number, 15);
    }

    public static final boolean g() {
        c1 c1Var = c1.f378898a;
        y yVar = y.RepairerConfig_MultiTalk_GlRender_Int;
        boolean z16 = (c1Var.i(yVar, -1) == -1 ? ((oy1.e) ((e0) n0.c(e0.class))).sa(d0.clicfg_multitalk_use_new_render, 0) : c1Var.i(yVar, -1)) == 1;
        boolean zH = h();
        m2.j("MicroMsg.MultitalkUtils", "useNewRender: " + z16 + ", useNewView: " + zH, null);
        return z16 || zH;
    }

    public static final boolean h() {
        c1 c1Var = c1.f378898a;
        y yVar = y.RepairerConfig_MultiTalk_NewView_Int;
        boolean z16 = (c1Var.i(yVar, -1) == -1 ? ((oy1.e) ((e0) n0.c(e0.class))).sa(d0.clicfg_multitalk_use_new_view, 1) : c1Var.i(yVar, -1)) == 1;
        m2.j("MicroMsg.MultitalkUtils", "useNewView: " + z16, null);
        return z16;
    }

    public final String b() {
        String strFa = ((oy1.e) ((e0) n0.c(e0.class))).Fa(d0.clicfg_multitalk_navpop_wording, "", true);
        if (x8.K0(strFa)) {
            return null;
        }
        try {
            lf0.g gVar = new lf0.g(strFa);
            String strD = k2.d();
            m2.j("MicroMsg.MultitalkUtils", "getMultitalkNavpopWording, langCode:%s", strD);
            return gVar.optString(strD);
        } catch (Exception e16) {
            m2.n("MicroMsg.MultitalkUtils", e16, "getMultitalkNavpopWording error", new Object[0]);
            return null;
        }
    }

    public final String f(Context context, String nickName) {
        String strOptString;
        String strSubstring;
        o.g(context, "context");
        o.g(nickName, "nickName");
        String strB = b();
        if (x8.K0(strB)) {
            strOptString = null;
        } else {
            try {
                strOptString = new lf0.g(strB).optString("screen_cast_title");
            } catch (Exception e16) {
                m2.n("MicroMsg.MultitalkUtils", e16, "getMultitalkWaitingAcceptWording error", new Object[0]);
            }
        }
        if (strOptString == null) {
            strOptString = context.getString(R.string.ib8);
            o.f(strOptString, "getString(...)");
        }
        if (strOptString.length() >= 3) {
            strSubstring = strOptString.substring(0, 3);
            o.f(strSubstring, "substring(...)");
        } else {
            strSubstring = strOptString;
        }
        pg pgVarA = qg.a(context);
        int iB = is4.a.b(context, 112);
        float fA = is4.a.a(context, context.getResources().getDimension(R.dimen.a72));
        Rect rect = new Rect();
        Paint paint = new Paint();
        paint.setTextSize(fA);
        paint.getTextBounds(strSubstring, 0, strSubstring.length(), rect);
        int iWidth = rect.width();
        Rect rect2 = new Rect();
        Paint paint2 = new Paint();
        paint2.setTextSize(fA);
        paint2.getTextBounds(nickName, 0, nickName.length(), rect2);
        int iWidth2 = rect2.width();
        if (iWidth + iWidth2 + iB <= pgVarA.f196354a || iWidth2 == 0) {
            String str = String.format(strOptString, Arrays.copyOf(new Object[]{nickName}, 1));
            o.f(str, "format(...)");
            return str;
        }
        int length = (int) (((((r4 - iB) - iWidth) / iWidth2) * nickName.length()) - 1);
        if (length <= 0) {
            String str2 = String.format(strOptString, Arrays.copyOf(new Object[]{""}, 1));
            o.f(str2, "format(...)");
            return str2;
        }
        String strSubstring2 = nickName.substring(0, length);
        o.f(strSubstring2, "substring(...)");
        String str3 = String.format(strOptString, Arrays.copyOf(new Object[]{strSubstring2.concat("...")}, 1));
        o.f(str3, "format(...)");
        return str3;
    }
}
