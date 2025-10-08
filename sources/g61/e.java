package g61;

import com.tencent.mapsdk.internal.ep;
import com.tencent.mm.autogen.events.ReInitVoiceOffLineSynthesizerEvent;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.r4;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.r2;
import com.tencent.mm.storage.y2;
import java.util.HashSet;
import java.util.Set;
import rg0.j1;

/* loaded from: classes8.dex */
public class e {

    /* renamed from: c */
    public static final String f236186c = vj0.b.Y() + "files/wxofflinevoicenew/";

    /* renamed from: d */
    public static e f236187d;

    /* renamed from: a */
    public Set f236188a;

    /* renamed from: b */
    public final Object f236189b = new Object();

    public static r4 a() {
        return r4.H("voice_offline_res_new");
    }

    public static e b() {
        if (f236187d == null) {
            f236187d = new e();
        }
        return f236187d;
    }

    public static String c(String str) {
        return a().getString(str + ep.f30814u, "");
    }

    public static void f(String str) {
        j1.u().d().x(y2.USERINFO_VOICE_OFFLINE_RES_ID_STRING_SYNC, str);
        new ReInitVoiceOffLineSynthesizerEvent().e();
    }

    public final void d() {
        if (this.f236188a == null) {
            this.f236188a = new HashSet();
            String str = (String) j1.u().d().m(y2.USERINFO_VOICE_OFFLINE_RES_IDS_STRING_SYNC, "");
            if (x8.K0(str)) {
                return;
            }
            for (String str2 : str.split(",")) {
                this.f236188a.add(str2);
            }
        }
    }

    public boolean e(String str, String str2, String str3, String str4) {
        synchronized (this.f236189b) {
            m2.j("MicroMsg.OfflineVoice.VoiceOffLineHelper", "saveVoiceOfflineLanguageResId, resId :%s\u3001path:%s\u3001md5:%s,version:%s", str, str2, str3, str4);
            d();
            r4 r4VarA = a();
            r4VarA.getClass();
            r4VarA.putString(str, str2).commit();
            if (x8.D0(str, "0")) {
                r4 r4VarA2 = a();
                r4VarA2.getClass();
                r4VarA2.putString("0-1_md5", str3).commit();
                r4 r4VarA3 = a();
                r4VarA3.getClass();
                if (str4 == null) {
                    str4 = "";
                }
                r4VarA3.putString("0-1_version", str4).commit();
                return true;
            }
            r4 r4VarA4 = a();
            r4VarA4.getClass();
            r4VarA4.putString(str + ep.f30814u, str3).commit();
            r4 r4VarA5 = a();
            r4VarA5.getClass();
            String str5 = str + ep.f30813t;
            if (str4 == null) {
                str4 = "";
            }
            r4VarA5.putString(str5, str4).commit();
            if (((HashSet) this.f236188a).contains(str)) {
                return true;
            }
            r2 r2VarD = j1.u().d();
            y2 y2Var = y2.USERINFO_VOICE_OFFLINE_RES_IDS_STRING_SYNC;
            StringBuilder sb6 = new StringBuilder((String) r2VarD.m(y2Var, ""));
            if (((HashSet) this.f236188a).size() <= 0) {
                sb6.append(str);
            } else {
                sb6.append(",");
                sb6.append(str);
            }
            j1.u().d().x(y2Var, sb6.toString());
            return ((HashSet) this.f236188a).add(str);
        }
    }
}
