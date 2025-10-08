package mh4;

import android.net.Uri;
import android.text.TextUtils;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.vfs.e8;
import com.tencent.mm.vfs.r6;
import com.tencent.mm.vfs.w6;
import com.tencent.mm.vfs.z7;
import java.io.IOException;
import java.util.ArrayList;
import org.json.JSONArray;
import org.json.JSONObject;
import wq4.z64;

/* loaded from: classes9.dex */
public class c {

    /* renamed from: a, reason: collision with root package name */
    public int f305032a;

    /* renamed from: b, reason: collision with root package name */
    public int f305033b;

    /* renamed from: c, reason: collision with root package name */
    public String f305034c;

    /* renamed from: d, reason: collision with root package name */
    public long f305035d;

    /* renamed from: e, reason: collision with root package name */
    public long f305036e;

    /* renamed from: f, reason: collision with root package name */
    public String f305037f;

    /* renamed from: g, reason: collision with root package name */
    public boolean f305038g = false;

    /* renamed from: h, reason: collision with root package name */
    public String f305039h = null;

    public static String a(String str, int i16, int i17, boolean z16) {
        z7 z7Var;
        String str2 = "FTS_BizCacheObj" + i16 + "-" + i17;
        String str3 = str2 + "-" + com.tencent.mm.sdk.platformtools.k2.f(com.tencent.mm.sdk.platformtools.a3.f181960a);
        if (z16) {
            return str3;
        }
        z7 z7VarA = str == null ? null : z7.a(str);
        if (z7VarA == null) {
            z7Var = new z7(null, null, e8.k(str3, false, false), null, null);
        } else {
            boolean zIsEmpty = str3.isEmpty();
            String strK = z7VarA.f199965f;
            if (!zIsEmpty) {
                strK = e8.k(strK + '/' + str3, false, false);
            }
            z7Var = new z7(z7VarA.f199963d, z7VarA.f199964e, strK, z7VarA.f199966g, z7VarA.f199967h);
        }
        com.tencent.mm.vfs.z2 z2VarO = com.tencent.mm.vfs.a3.f199467a.o(z7Var, null);
        return z2VarO.a() ? z2VarO.f199952a.B(z2VarO.f199953b) : false ? str3 : str2;
    }

    public String b() {
        if (this.f305039h == null) {
            this.f305039h = "";
            try {
                JSONArray jSONArrayOptJSONArray = new JSONObject(this.f305034c).optJSONObject("data").optJSONObject("hotwords").optJSONArray("items");
                ArrayList arrayList = new ArrayList();
                for (int i16 = 0; i16 < jSONArrayOptJSONArray.length(); i16++) {
                    arrayList.add(Uri.encode(jSONArrayOptJSONArray.optJSONObject(i16).optString("hotword")));
                }
                this.f305039h = TextUtils.join("|", arrayList);
            } catch (Exception unused) {
            }
        }
        return this.f305039h;
    }

    public boolean c() {
        return (this.f305038g || x8.K0(this.f305034c) || (System.currentTimeMillis() / 1000) - this.f305036e > this.f305035d) ? false : true;
    }

    public void d(String str, int i16, int i17) {
        z64 z64Var = new z64();
        String strA = a(str, i16, i17, false);
        if (!strA.equals(a(str, i16, i17, true))) {
            this.f305038g = true;
        }
        r6 r6Var = new r6(str, strA);
        byte[] bArrO = w6.O(r6Var.o(), 0, (int) r6Var.z());
        if (bArrO != null) {
            try {
                z64Var.parseFrom(bArrO);
                this.f305032a = z64Var.f415765d;
                this.f305034c = z64Var.f415766e;
                this.f305035d = z64Var.f415767f;
                this.f305036e = z64Var.f415768g;
                this.f305037f = z64Var.f415769h;
                this.f305033b = z64Var.f415770i;
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WebSearch.BizCacheObj", "load bizCacheFile %s %d", r6Var.o(), Integer.valueOf(bArrO.length));
            } catch (IOException unused) {
            }
        }
    }
}
