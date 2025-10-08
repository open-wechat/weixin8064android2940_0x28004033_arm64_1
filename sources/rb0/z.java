package rb0;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.vfs.a3;
import com.tencent.mm.vfs.b3;
import com.tencent.mm.vfs.e8;
import com.tencent.mm.vfs.q7;
import com.tencent.mm.vfs.w6;
import com.tencent.mm.vfs.z2;
import com.tencent.mm.vfs.z7;
import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;
import wk5.n0;

/* loaded from: classes6.dex */
public final class z {

    /* renamed from: c */
    public static boolean f343924c;

    /* renamed from: a */
    public static final z f343922a = new z();

    /* renamed from: b */
    public static final List f343923b = new ArrayList();

    /* renamed from: d */
    public static final Object f343925d = new Object();

    public final void a() throws JSONException {
        String str = q7.b("PublicResource") + "/anops";
        z7 z7VarA = z7.a(str);
        String str2 = z7VarA.f199965f;
        if (str2 != null) {
            String strK = e8.k(str2, false, false);
            if (!str2.equals(strK)) {
                z7VarA = new z7(z7VarA.f199963d, z7VarA.f199964e, strK, z7VarA.f199966g, z7VarA.f199967h);
            }
        }
        b3 b3Var = a3.f199467a;
        z2 z2VarO = b3Var.o(z7VarA, null);
        if (!(!z2VarO.a() ? false : z2VarO.f199952a.B(z2VarO.f199953b))) {
            z7 z7VarA2 = z7.a(str);
            String str3 = z7VarA2.f199965f;
            if (str3 != null) {
                String strK2 = e8.k(str3, false, false);
                if (!str3.equals(strK2)) {
                    z7VarA2 = new z7(z7VarA2.f199963d, z7VarA2.f199964e, strK2, z7VarA2.f199966g, z7VarA2.f199967h);
                }
            }
            z2 z2VarO2 = b3Var.o(z7VarA2, null);
            if (z2VarO2.a()) {
                z2VarO2.f199952a.t(z2VarO2.f199953b);
            }
        }
        String strConcat = str.concat("/comm.img");
        z7 z7VarA3 = z7.a(strConcat);
        String str4 = z7VarA3.f199965f;
        if (str4 != null) {
            String strK3 = e8.k(str4, false, false);
            if (!str4.equals(strK3)) {
                z7VarA3 = new z7(z7VarA3.f199963d, z7VarA3.f199964e, strK3, z7VarA3.f199966g, z7VarA3.f199967h);
            }
        }
        z2 z2VarO3 = b3Var.o(z7VarA3, null);
        boolean z16 = true;
        String str5 = "";
        if (!z2VarO3.a() ? false : z2VarO3.f199952a.B(z2VarO3.f199953b)) {
            String strConcat2 = str.concat("/comm.json");
            t tVar = t.f343909a;
            if (tVar.b(strConcat, strConcat2).length() == 0) {
                tVar.f("TL config dec failed!");
            } else {
                str5 = strConcat2;
            }
        } else {
            t.f343909a.f("TL config not found!");
        }
        if (str5 != null && str5.length() != 0) {
            z16 = false;
        }
        if (z16) {
            return;
        }
        try {
            InputStream inputStreamF = w6.F(str5);
            try {
                InputStreamReader inputStreamReader = new InputStreamReader(inputStreamF);
                try {
                    BufferedReader bufferedReader = new BufferedReader(inputStreamReader);
                    try {
                        String strC = ai5.v.c(bufferedReader);
                        ai5.b.a(bufferedReader, null);
                        ai5.b.a(inputStreamReader, null);
                        ai5.b.a(inputStreamF, null);
                        b(strC);
                    } finally {
                    }
                } finally {
                }
            } finally {
            }
        } catch (Exception e16) {
            t.f343909a.f("TL config read error!");
            m2.e("MicroMsg.TLCManager", "read failed: %s", e16.getLocalizedMessage());
        }
        z7 z7VarA4 = z7.a(str5);
        String str6 = z7VarA4.f199965f;
        if (str6 != null) {
            String strK4 = e8.k(str6, false, false);
            if (!str6.equals(strK4)) {
                z7VarA4 = new z7(z7VarA4.f199963d, z7VarA4.f199964e, strK4, z7VarA4.f199966g, z7VarA4.f199967h);
            }
        }
        z2 z2VarO4 = a3.f199467a.o(z7VarA4, null);
        if (z2VarO4.a()) {
            z2VarO4.f199952a.e(z2VarO4.f199953b);
        }
    }

    public final void b(String str) {
        JSONObject jSONObject = new JSONObject(str);
        kotlin.jvm.internal.o.f(jSONObject.optString("config_ver", ""), "optString(...)");
        String strOptString = jSONObject.optString("scene_list", "");
        if (strOptString == null || strOptString.length() == 0) {
            return;
        }
        List<String> listB0 = n0.b0(strOptString, new String[]{";"}, false, 0, 6, null);
        List list = f343923b;
        ((ArrayList) list).clear();
        for (String str2 : listB0) {
            if (!n0.K(str2)) {
                ((ArrayList) list).add(n0.q0(str2).toString());
            }
        }
    }
}
