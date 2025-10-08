package xx2;

import ah0.v;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.sdk.storage.mvvm.MvvmStorage;
import com.tencent.mm.storage.y2;
import java.nio.charset.Charset;
import java.util.ArrayList;
import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import lt4.d0;
import lt4.i0;
import rg0.j1;
import wk5.n0;

@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u0007B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\u0004\b\u0005\u0010\u0006\u00a8\u0006\b"}, d2 = {"Lxx2/j;", "Lcom/tencent/mm/sdk/storage/mvvm/MvvmStorage;", "Lxx2/b;", "Ljt4/b;", "dbProvider", "<init>", "(Ljt4/b;)V", "xx2/f", "plugin-hashinfo_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes7.dex */
public final class j extends MvvmStorage<b> {

    /* renamed from: o */
    public static final String f428222o = j1.u().h() + "HashInfo.db";

    /* renamed from: h */
    public String f428223h;

    /* renamed from: i */
    public String f428224i;

    /* renamed from: m */
    public String f428225m;

    /* renamed from: n */
    public final f f428226n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(jt4.b dbProvider) {
        super(dbProvider);
        o.g(dbProvider, "dbProvider");
        this.f428223h = "";
        this.f428224i = "";
        this.f428225m = "";
        v.K("HashUserNameMapStorage_INIT", true, new c(this, dbProvider));
        this.f428226n = new f();
    }

    public static final b M3(j jVar, String str) {
        jVar.getClass();
        if (str == null || n0.K(str)) {
            return null;
        }
        i0 TABLE = yx2.a.f440239h;
        o.f(TABLE, "TABLE");
        lt4.a USERNAME = yx2.a.f440240i;
        o.f(USERNAME, "USERNAME");
        d0 d0VarI = TABLE.i();
        x8.n(str);
        o.f(str, "escapeSqlValue(...)");
        d0VarI.f300465d = USERNAME.j(str);
        return (b) d0VarI.a().o(jVar.f182664g.L2(), b.class);
    }

    public final String L3(String str, String str2) {
        byte[] bytes;
        try {
            Mac mac = Mac.getInstance("HmacSHA256");
            Charset charset = wk5.c.f393260a;
            byte[] bytes2 = str2.getBytes(charset);
            o.f(bytes2, "getBytes(...)");
            mac.init(new SecretKeySpec(bytes2, "HmacSHA256"));
            if (str != null) {
                bytes = str.getBytes(charset);
                o.f(bytes, "getBytes(...)");
            } else {
                bytes = null;
            }
            String strL = x8.l(mac.doFinal(bytes));
            o.f(strL, "encodeHexString(...)");
            return strL;
        } catch (Throwable unused) {
            return "";
        }
    }

    public final String N3() {
        String strR3;
        String str = this.f428224i;
        if (str == null || n0.K(str)) {
            String strV = j1.u().d().v(y2.USERINFO_ACCOUNT_SALT_STRING_SYNC, null);
            if (strV == null || n0.K(strV)) {
                m2.s("MicroMsg.HashInfo.HashUserNameMapStorage", "ACC_SALT is empty", null);
                strR3 = "";
            } else {
                o.d(strV);
                strR3 = R3(strV, "64ad9fafb003525bbc9f8fb1a3cd271e8efc2002c3a3d23806ad66e165325d4e");
            }
            this.f428224i = strR3;
        }
        return this.f428224i;
    }

    public final String O3() {
        String strR3;
        String str = this.f428223h;
        if (str == null || n0.K(str)) {
            String strV = j1.u().d().v(y2.USERINFO_ACCOUNT_SALT_STRING_SYNC, null);
            if (strV == null || n0.K(strV)) {
                m2.s("MicroMsg.HashInfo.HashUserNameMapStorage", "ACC_SALT is empty", null);
                strR3 = "";
            } else {
                o.d(strV);
                strR3 = R3(strV, "765272c5645917a2578092a523cd2a37ccf0b352d16d9744d5b5bd4668e71c4a");
            }
            this.f428223h = strR3;
        }
        return this.f428223h;
    }

    public final String P3() {
        String str = this.f428225m;
        if (str == null || n0.K(str)) {
            this.f428225m = R3("5feceb66ffc86f38d952786c6d696c79c2dbc239dd4e91b46729d73a27fb57e9", "f0390fff96a5ab7168f9e9a6f8e9f4f4bdd87d2be99f7d27faf19dfc0725e875");
        }
        return this.f428225m;
    }

    public final String Q3(String hashUserName, int i16) {
        lt4.a HASHUSERNAME;
        if (hashUserName == null || n0.K(hashUserName)) {
            return null;
        }
        f fVar = this.f428226n;
        fVar.getClass();
        o.g(hashUserName, "hashUserName");
        b bVarA = fVar.a(new d(i16, hashUserName));
        if (bVarA == null) {
            i0 TABLE = yx2.a.f440239h;
            o.f(TABLE, "TABLE");
            if (i16 == 1) {
                HASHUSERNAME = yx2.a.f440241m;
                o.f(HASHUSERNAME, "HASHUSERNAME");
            } else if (i16 != 3) {
                HASHUSERNAME = yx2.a.f440242n;
                o.f(HASHUSERNAME, "COMMHASHUSERNAME");
            } else {
                HASHUSERNAME = yx2.a.f440243o;
                o.f(HASHUSERNAME, "HARDCODEHASHUSERNAME");
            }
            d0 d0VarI = TABLE.i();
            x8.n(hashUserName);
            d0VarI.f300465d = HASHUSERNAME.j(hashUserName);
            bVarA = (b) d0VarI.a().o(this.f182664g.L2(), b.class);
            if (bVarA != null) {
                fVar.b(bVarA);
            }
        }
        if (bVarA != null) {
            return bVarA.field_UserName;
        }
        return null;
    }

    public final String R3(String str, String str2) {
        ArrayList arrayList = new ArrayList(str.length());
        int i16 = 0;
        int i17 = 0;
        while (i16 < str.length()) {
            arrayList.add(Character.valueOf((char) (str2.charAt(i17) ^ str.charAt(i16))));
            i16++;
            i17++;
        }
        return ph5.n0.e0(arrayList, "", null, null, 0, null, i.f428221d, 30, null);
    }

    public final void o2(String userName) {
        o.g(userName, "userName");
        String strO3 = O3();
        if ((strO3 == null || strO3.length() == 0) || n0.K(userName)) {
            return;
        }
        v.K("MicroMsg.HashInfo.HashUserNameMapStorage", true, new h(this, userName));
    }
}
