package pa0;

import android.content.Context;
import android.text.TextUtils;
import com.tencent.liteapp.ui.WxaLiteAppTransparentUI;
import com.tencent.mm.R;
import com.tencent.mm.plugin.ting.ui.TingPostLiteAppTransparentUI;
import com.tencent.mm.plugin.ting.ui.TingPostLiteAppUI;
import com.tencent.mm.sdk.platformtools.x8;
import f74.k8;
import gf5.ad0;
import gf5.fz;
import gf5.jx;
import gf5.kb0;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import urgen.ur_0025.UR_4862;
import urgen.ur_0025.UR_6F99;
import vj.i9;
import vj.k9;
import wq4.a96;

@cv4.b
/* loaded from: classes9.dex */
public final class m4 extends bv4.w implements k9 {

    /* renamed from: d */
    public final HashMap f326026d = new HashMap();

    public boolean Ba() {
        synchronized (this.f326026d) {
            for (Map.Entry entry : this.f326026d.entrySet()) {
                if (((Boolean) entry.getValue()).booleanValue()) {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TingUtilService", "isInTingPlayerPage " + ((Number) entry.getKey()).intValue() + ", " + ((Boolean) entry.getValue()).booleanValue(), null);
                    int i16 = b94.i4.f13467f;
                    b94.h4 h4Var = (b94.h4) UR_6F99.UR_1332();
                    Boolean boolValueOf = h4Var != null ? Boolean.valueOf(((b94.i4) h4Var).g0()) : null;
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TingUtilService", "isInTingPlayerPage - Flutter Stack " + ((Number) entry.getKey()).intValue() + ", " + boolValueOf, null);
                    return boolValueOf != null ? boolValueOf.booleanValue() : true;
                }
                ((Number) entry.getKey()).intValue();
                ((Boolean) entry.getValue()).booleanValue();
            }
            return false;
        }
    }

    public boolean Ca() {
        kb0 kb0VarHb;
        fz fzVarD;
        i9 i9VarMa = ((m4) ((k9) bv4.n0.c(k9.class))).Ma();
        return x74.l.g((i9VarMa == null || (kb0VarHb = ((k8) i9VarMa).Hb()) == null || (fzVarD = kb0VarHb.d()) == null) ? 0 : fzVarD.f240146e);
    }

    public void Fa(int i16, boolean z16) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TingUtilService", "markInTingPlayerPage %s, %s", Integer.valueOf(i16), Boolean.valueOf(z16));
        synchronized (this.f326026d) {
            if (z16) {
                this.f326026d.put(Integer.valueOf(i16), Boolean.TRUE);
            } else {
                this.f326026d.remove(Integer.valueOf(i16));
            }
        }
    }

    public a96 Ia(String prefix, Map values) {
        String strC;
        kotlin.jvm.internal.o.g(prefix, "prefix");
        kotlin.jvm.internal.o.g(values, "values");
        a96 a96Var = new a96();
        try {
            String strConcat = prefix.concat(".tingCategoryItem");
            boolean z16 = true;
            if (!values.isEmpty()) {
                a96Var.f394557d = x8.D1((String) values.get(strConcat + ".type"), 0);
                String str = (String) values.get(strConcat + ".categoryItem");
                String str2 = "";
                if (str == null) {
                    str = "";
                }
                a96Var.f394558e = str;
                String str3 = (String) values.get(strConcat + ".categoryId");
                if (str3 == null) {
                    str3 = "";
                }
                a96Var.f394559f = str3;
                if (str3.length() != 0) {
                    z16 = false;
                }
                if (z16) {
                    jx jxVarU = x74.d.u(a96Var.f394558e);
                    if (jxVarU != null && (strC = jxVarU.c()) != null) {
                        str2 = strC;
                    }
                    a96Var.f394559f = str2;
                }
            }
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.TingAlbumShareParser", "parse error! %s", e16.getMessage());
        }
        return a96Var;
    }

    public void Ka(String appId) {
        kotlin.jvm.internal.o.g(appId, "appId");
        if (kotlin.jvm.internal.o.b(appId, "wxalitef1d58076d58fb4e8cc6bed37a19a4534")) {
            ((com.tencent.mm.feature.lite.i) ((i40.g0) bv4.n0.c(i40.g0.class))).Cd(appId, TingPostLiteAppUI.class);
            com.tencent.mm.feature.lite.i iVar = (com.tencent.mm.feature.lite.i) ((i40.g0) bv4.n0.c(i40.g0.class));
            iVar.getClass();
            if (!TextUtils.isEmpty(appId) && WxaLiteAppTransparentUI.class.isAssignableFrom(TingPostLiteAppTransparentUI.class)) {
                ((ConcurrentHashMap) iVar.f63242h).put(appId, TingPostLiteAppTransparentUI.class);
                return;
            }
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.LiteAppFeatureService", "registerTransparentLiteAppActivity error. " + TingPostLiteAppTransparentUI.class + " is not subclass of WxaLiteAppTransparentUI", null);
        }
    }

    public i9 Ma() {
        boolean z16;
        synchronized (k8.class) {
            z16 = k8.f226797p;
        }
        if (z16) {
            return (i9) bv4.n0.c(i9.class);
        }
        return null;
    }

    public void aa(String listenId, boolean z16, boolean z17, di5.q callback) {
        kotlin.jvm.internal.o.g(listenId, "listenId");
        kotlin.jvm.internal.o.g(callback, "callback");
        if (listenId.length() == 0) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.TingUtilService", "fetchMusicPlayItem  listenId empty", null);
            callback.invoke(Boolean.FALSE, "listenId invalid", null);
            return;
        }
        int i16 = b94.y1.f13533d;
        b94.x1 x1Var = (b94.x1) UR_4862.UR_AFBA();
        if (x1Var == null) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.TingUtilService", "fetchService is nil, fetch fail", null);
            callback.invoke(Boolean.FALSE, "cpp fetch service is nil", null);
            return;
        }
        fz fzVar = new fz();
        fzVar.x(listenId);
        fzVar.A(1);
        kb0 kb0Var = new kb0();
        kb0Var.j(fzVar);
        kb0Var.g("temp_".concat(listenId));
        j4 j4Var = new j4(callback);
        byte[] byteArray = kb0Var.toByteArray();
        b94.v0 v0Var = new b94.v0();
        v0Var.f13519f = j4Var;
        long cppPointer = ((b94.y1) x1Var).getCppPointer();
        kotlin.jvm.internal.o.d(byteArray);
        UR_4862.UR_7FD9(cppPointer, byteArray, z16, z17, v0Var);
    }

    public String da(Context context, rn0.q content) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(content, "content");
        x74.a aVar = (x74.a) content.x(x74.a.class);
        String strO = x74.d.o(context, aVar != null ? aVar.f421286e : null, true);
        if (!(strO.length() > 0)) {
            String str = content.f347423f;
            return str == null ? "" : str;
        }
        StringBuilder sb6 = new StringBuilder();
        sb6.append(strO);
        String str2 = content.f347423f;
        sb6.append(str2 != null ? str2 : "");
        return sb6.toString();
    }

    public String fa(Context context, rn0.q content) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(content, "content");
        x74.a aVar = (x74.a) content.x(x74.a.class);
        boolean z16 = true;
        String strO = x74.d.o(context, aVar != null ? aVar.f421286e : null, true);
        String str = content.f347423f;
        if (str != null && str.length() != 0) {
            z16 = false;
        }
        if (z16) {
            return strO;
        }
        return strO + content.f347423f;
    }

    public String ga(Context context, rn0.q content) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(content, "content");
        String string = context.getString(R.string.oac);
        kotlin.jvm.internal.o.f(string, "getString(...)");
        StringBuilder sb6 = new StringBuilder("[");
        sb6.append(string);
        sb6.append(']');
        String str = content.f347423f;
        if (str == null) {
            str = "";
        }
        sb6.append(str);
        return sb6.toString();
    }

    public String ma(Context context, rn0.q content) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(content, "content");
        String str = content.f347423f;
        if (str == null || str.length() == 0) {
            com.tencent.mm.pluginsdk.ui.tools.i0 i0Var = (com.tencent.mm.pluginsdk.ui.tools.i0) content.x(com.tencent.mm.pluginsdk.ui.tools.i0.class);
            return x74.l.f(context, i0Var != null ? i0Var.f181244r : 0, true);
        }
        String title = content.f347423f;
        kotlin.jvm.internal.o.f(title, "title");
        return title;
    }

    public String sa(Context context, rn0.q content) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(content, "content");
        boolean z16 = true;
        String strF = x74.l.f(context, ((com.tencent.mm.pluginsdk.ui.tools.i0) content.x(com.tencent.mm.pluginsdk.ui.tools.i0.class)).f181244r, true);
        String str = content.f347423f;
        if (str != null && str.length() != 0) {
            z16 = false;
        }
        if (z16) {
            return strF;
        }
        return strF + ' ' + content.f347423f;
    }

    public ad0 ya(gi1.b bVar) {
        if (bVar == null) {
            return null;
        }
        try {
            ad0 ad0Var = new ad0();
            ad0Var.parseFrom(bVar.f394652e.f181696a);
            return ad0Var;
        } catch (Throwable th6) {
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.TingUtilService", th6, "getTingSnapShotDataFromAudioPlayInfo exception", new Object[0]);
            return null;
        }
    }
}
