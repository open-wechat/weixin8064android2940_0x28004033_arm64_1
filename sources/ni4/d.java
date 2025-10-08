package ni4;

import android.text.TextUtils;
import com.google.android.gms.dynamite.ProviderConstants;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.vfs.r6;
import com.tencent.mm.vfs.w6;
import java.io.InputStream;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Properties;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public class d extends b {

    /* renamed from: g */
    public int f311610g;

    /* renamed from: h */
    public long f311611h;

    /* renamed from: i */
    public final HashMap f311612i;

    public d(int i16, String str, String str2, String str3, long j16) {
        super(i16, str, str2, str3, j16);
        this.f311610g = 1;
        this.f311612i = new HashMap();
        m2.j("MicroMsg.WebSearch.WebSearchTemplate", "Init WebSearchTemplate templatePath:%s zipFileName:%s assetDir:%s", this.f311606b, this.f311607c, this.f311608d);
    }

    @Override // ni4.c
    public int b() {
        if (this.f311610g <= 1 || p().y() > this.f311611h) {
            k();
        }
        return this.f311610g;
    }

    @Override // ni4.c
    public String c() {
        return l() + "/app.html";
    }

    @Override // ni4.c
    public String e() {
        String str = this.f311608d;
        if (TextUtils.isEmpty(str)) {
            return "config.conf";
        }
        return str + "/config.conf";
    }

    @Override // ni4.c
    public HashMap f() {
        int iB = b();
        HashMap map = this.f311612i;
        if (!map.containsKey(Integer.valueOf(iB))) {
            map.put(Integer.valueOf(iB), new HashMap());
        }
        HashMap map2 = (HashMap) map.get(Integer.valueOf(iB));
        if (map2.isEmpty()) {
            try {
                r6 r6VarP = p();
                Properties properties = new Properties();
                if (r6VarP.x()) {
                    try {
                        InputStream inputStreamD = w6.D(r6VarP);
                        try {
                            properties.load(inputStreamD);
                            ai5.b.a(inputStreamD, null);
                        } finally {
                        }
                    } catch (Exception e16) {
                        m2.n("MicroMsg.WebSearch.BaseWebSearchTemplate", e16, "", new Object[0]);
                    }
                }
                JSONObject jSONObject = new JSONObject(properties.getProperty("md5map"));
                Iterator<String> itKeys = jSONObject.keys();
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    if (next != null && next.endsWith(".js")) {
                        String str = l() + "/" + next;
                        if (w6.k(str)) {
                            String strOptString = jSONObject.optString(next, "");
                            map2.put(str, strOptString);
                            m2.j("MicroMsg.WebSearch.WebSearchTemplate", "getJsFileMap %s %s %s", Integer.valueOf(iB), str, strOptString);
                        }
                    }
                }
                map.put(Integer.valueOf(iB), map2);
            } catch (Exception e17) {
                m2.n("MicroMsg.WebSearch.WebSearchTemplate", e17, "", new Object[0]);
            }
        }
        return map2;
    }

    @Override // ni4.c
    public String h() {
        return new r6(l(), this.f311607c).o();
    }

    @Override // ni4.c
    public String j() {
        String str = this.f311608d;
        if (TextUtils.isEmpty(str)) {
            return "config.conf";
        }
        return str + "/" + this.f311607c;
    }

    @Override // ni4.c
    public void k() {
        r6 r6VarP = p();
        Properties properties = new Properties();
        if (r6VarP.x()) {
            try {
                InputStream inputStreamD = w6.D(r6VarP);
                try {
                    properties.load(inputStreamD);
                    ai5.b.a(inputStreamD, null);
                } finally {
                }
            } catch (Exception e16) {
                m2.n("MicroMsg.WebSearch.BaseWebSearchTemplate", e16, "", new Object[0]);
            }
        }
        try {
            this.f311610g = Integer.parseInt(properties.getProperty(ProviderConstants.API_COLNAME_FEATURE_VERSION, String.valueOf(1)));
        } catch (Exception unused) {
            this.f311610g = 1;
        }
        this.f311611h = System.currentTimeMillis();
    }

    @Override // ni4.c
    public String l() {
        r6 r6Var = new r6(n(), this.f311606b);
        if (!r6Var.m()) {
            r6Var.H();
        }
        return r6Var.o();
    }
}
