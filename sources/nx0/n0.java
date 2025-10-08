package nx0;

import android.net.Uri;
import com.tencent.mm.sdk.platformtools.da;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.Map;

/* loaded from: classes7.dex */
public final class n0 {

    /* renamed from: a */
    public static final n0 f315064a = new n0();

    /* renamed from: b */
    public static final h0 f315065b;

    /* renamed from: c */
    public static final rj.j f315066c;

    /* renamed from: d */
    public static final rj.j f315067d;

    static {
        String str = com.tencent.mm.sdk.platformtools.z.f182616a;
        f315065b = new h0();
        f315066c = new mn0.i(20);
        f315067d = new mn0.i(20);
    }

    public static final j0 a(String str) {
        int I;
        j0 j0Var = null;
        if (str == null || str.length() == 0) {
            m2.e("MicroMsg.OpenIMKefuContactLogic", "kefuCard getCardContent content null", null);
            return null;
        }
        rj.j jVar = f315067d;
        j0 j0Var2 = (j0) ((on0.f) jVar).get(Integer.valueOf(str.hashCode()));
        if (j0Var2 != null) {
            return j0Var2;
        }
        if (!(str.length() == 0)) {
            j0 j0Var3 = new j0();
            int length = str.length() - 1;
            int i16 = 0;
            boolean z16 = false;
            while (i16 <= length) {
                boolean z17 = kotlin.jvm.internal.o.i(str.charAt(!z16 ? i16 : length), 32) <= 0;
                if (z16) {
                    if (!z17) {
                        break;
                    }
                    length--;
                } else if (z17) {
                    i16++;
                } else {
                    z16 = true;
                }
            }
            String string = str.subSequence(i16, length + 1).toString();
            if (!wk5.i0.x(string, "<", false, 2, null) && (I = wk5.n0.I(string, ":", 0, false, 6, null)) != -1) {
                string = string.substring(I + 1);
                kotlin.jvm.internal.o.f(string, "substring(...)");
            }
            Map mapC = da.c(string, "msg", null);
            if (mapC == null) {
                m2.e("MicroMsg.OpenIMKefuContactCardContent", "kefuCard parse xml invalid", null);
            } else {
                try {
                    String str2 = (String) mapC.get(".msg.$username");
                    String str3 = "";
                    if (str2 == null) {
                        str2 = "";
                    }
                    j0Var3.f315050a = str2;
                    String str4 = (String) mapC.get(".msg.$nickname");
                    if (str4 == null) {
                        str4 = "";
                    }
                    j0Var3.f315051b = str4;
                    String str5 = (String) mapC.get(".msg.$sex");
                    if (str5 == null) {
                        str5 = "";
                    }
                    x8.O(str5, 0);
                    String str6 = (String) mapC.get(".msg.$bigheadimgurl");
                    if (str6 == null) {
                        str6 = "";
                    }
                    j0Var3.f315052c = str6;
                    String str7 = (String) mapC.get(".msg.$smallheadimgurl");
                    if (str7 == null) {
                        str7 = "";
                    }
                    j0Var3.f315053d = str7;
                    String str8 = (String) mapC.get(".msg.$openimdesc");
                    if (str8 == null) {
                        str8 = "";
                    }
                    j0Var3.f315055f = str8;
                    String str9 = (String) mapC.get(".msg.$openimdescicon");
                    if (str9 == null) {
                        str9 = "";
                    }
                    j0Var3.f315054e = str9;
                    String str10 = (String) mapC.get(".msg.$ticket");
                    if (str10 != null) {
                        str3 = str10;
                    }
                    j0Var3.f315056g = str3;
                    m2.j("MicroMsg.OpenIMKefuContactCardContent", "kefuCard parse user: " + j0Var3.f315050a + ", headImageUrl: " + j0Var3.f315052c + ", " + j0Var3.f315053d + ", ticket: " + j0Var3.f315056g, null);
                } catch (Exception e16) {
                    m2.n("MicroMsg.OpenIMKefuContactCardContent", e16, "kefuCard parse exception", new Object[0]);
                }
                j0Var = j0Var3;
            }
        }
        if (j0Var != null) {
            ((on0.f) jVar).j(Integer.valueOf(str.hashCode()), j0Var);
        }
        return j0Var;
    }

    public static final g0 b(String str) {
        if (str == null || str.length() == 0) {
            return null;
        }
        h0 h0Var = f315065b;
        g0 g0VarA = h0Var.a(str);
        if (g0VarA != null) {
            return g0VarA;
        }
        q0 q0VarGa = ((lx0.l) bv4.n0.c(lx0.l.class)).ga();
        g0 g0VarX0 = q0VarGa != null ? q0VarGa.x0(str) : null;
        if (g0VarX0 != null) {
            f315064a.e(g0VarX0.field_username, g0VarX0);
        }
        return h0Var.a(str);
    }

    /* JADX WARN: Removed duplicated region for block: B:55:0x00e9  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00eb  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final boolean c(nx0.g0 r13) {
        /*
            Method dump skipped, instructions count: 345
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: nx0.n0.c(nx0.g0):boolean");
    }

    public final String d(String str) {
        Uri uri = Uri.parse(str);
        String str2 = uri.getScheme() + "://" + uri.getHost() + '/' + uri.getPath();
        m2.j("MicroMsg.OpenIMKefuContactLogic", "trimKfUrl %s", str2);
        return str2;
    }

    public final void e(String key, g0 contact) {
        if (key == null || key.length() == 0) {
            return;
        }
        h0 h0Var = f315065b;
        h0Var.getClass();
        kotlin.jvm.internal.o.g(key, "key");
        kotlin.jvm.internal.o.g(contact, "contact");
        ((on0.f) h0Var.f315045a).j(key, contact);
        ((on0.f) f315066c).j(key, contact.D0());
    }
}
