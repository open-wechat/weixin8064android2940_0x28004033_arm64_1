package kg0;

import android.text.TextUtils;
import com.tencent.mm.sdk.platformtools.z;
import com.tencent.mm.vfs.a3;
import com.tencent.mm.vfs.e8;
import com.tencent.mm.vfs.z2;
import com.tencent.mm.vfs.z7;

/* loaded from: classes6.dex */
public class a {

    /* renamed from: a */
    public String f289147a;

    /* renamed from: b */
    public String f289148b;

    /* renamed from: c */
    public String f289149c;

    /* renamed from: d */
    public String f289150d;

    public String a() {
        return this.f289149c + "_" + this.f289150d + "_" + this.f289148b;
    }

    public String b() {
        if (TextUtils.isEmpty(c())) {
            return "";
        }
        z7 z7VarA = z7.a(c());
        String str = z7VarA.f199965f;
        if (str != null) {
            String strK = e8.k(str, false, false);
            if (!str.equals(strK)) {
                z7VarA = new z7(z7VarA.f199963d, z7VarA.f199964e, strK, z7VarA.f199966g, z7VarA.f199967h);
            }
        }
        z2 z2VarO = a3.f199467a.o(z7VarA, null);
        if (!(z2VarO.a() ? z2VarO.f199952a.B(z2VarO.f199953b) : false)) {
            return "";
        }
        String str2 = z7VarA.f199965f;
        int iLastIndexOf = str2.lastIndexOf("/");
        return iLastIndexOf < 0 ? str2 : str2.substring(iLastIndexOf + 1);
    }

    public String c() {
        return g.f289156b + "/" + a();
    }

    public boolean d() {
        if (TextUtils.isEmpty(this.f289150d)) {
            return false;
        }
        return (TextUtils.isEmpty(this.f289149c) || TextUtils.isEmpty(this.f289148b) || !((Long.parseLong(z.f182622g.replace("0x", ""), 16) > Long.parseLong(this.f289150d.replace("0x", ""), 16) ? 1 : (Long.parseLong(z.f182622g.replace("0x", ""), 16) == Long.parseLong(this.f289150d.replace("0x", ""), 16) ? 0 : -1)) >= 0)) ? false : true;
    }

    public String toString() {
        return "BaseModel{url='" + this.f289147a + "', md5='" + this.f289148b + "', moduleName='" + this.f289149c + "', minVersion='" + this.f289150d + "'}";
    }
}
