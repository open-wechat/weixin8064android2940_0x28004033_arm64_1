package dw;

import com.tencent.mm.sdk.platformtools.m2;
import gl.ba;
import ht4.i0;
import ht4.l0;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import rg0.b0;
import rg0.j1;
import wq4.e6;

/* loaded from: classes4.dex */
public class e extends l0 {

    /* renamed from: f, reason: collision with root package name */
    public static final String[] f216550f = {l0.getCreateSQLs(ba.f248561s, "SignedAgreementInfo")};

    /* renamed from: g, reason: collision with root package name */
    public static volatile e f216551g = null;

    /* renamed from: d, reason: collision with root package name */
    public final i0 f216552d;

    /* renamed from: e, reason: collision with root package name */
    public final Map f216553e;

    public e(i0 i0Var) {
        super(i0Var, ba.f248561s, "SignedAgreementInfo", f216550f);
        this.f216553e = new HashMap(8);
        this.f216552d = i0Var;
    }

    public static e G0() {
        if (f216551g == null) {
            synchronized (e.class) {
                if (f216551g == null) {
                    HashMap map = new HashMap();
                    map.put(248253436, new e$$a());
                    b0 b0VarU = j1.u();
                    b0VarU.c(b0VarU.f345459f.f427745b, map, false);
                    f216551g = new e(b0VarU.f345459f);
                }
            }
        }
        return f216551g;
    }

    public void O0(String str, List list) {
        boolean zInsert;
        if (list == null || list.isEmpty()) {
            m2.s("MicroMsg.SignedAgreementInfoStorage", "[+] try to store null or empty infos, skip rest logic. self_username: %s", str);
            return;
        }
        synchronized (this.f216553e) {
            TreeMap treeMap = new TreeMap();
            List<e6> list2 = (List) ((HashMap) this.f216553e).get(str);
            if (list2 != null) {
                for (e6 e6Var : list2) {
                    treeMap.put(Integer.valueOf(e6Var.f397958d), e6Var);
                }
            }
            long jB = -4;
            try {
                jB = this.f216552d.b(Thread.currentThread().getId());
                for (int i16 = 0; i16 < list.size(); i16++) {
                    e6 e6Var2 = (e6) list.get(i16);
                    ba baVar = new ba();
                    baVar.field_key = str + "_" + e6Var2.f397958d;
                    baVar.field_selfUsername = str;
                    baVar.field_id = e6Var2.f397958d;
                    if (super.get(baVar, "key")) {
                        int i17 = e6Var2.f397959e;
                        int i18 = baVar.field_signedVersion;
                        if (i17 >= i18) {
                            baVar.field_signedVersion = i17;
                            zInsert = super.update(baVar, new String[0]);
                        } else {
                            m2.s("MicroMsg.SignedAgreementInfoStorage", "[!] cannot update signed version to lower one. old_ver: %s, new_ver: %s", Integer.valueOf(i18), Integer.valueOf(e6Var2.f397959e));
                            zInsert = false;
                        }
                    } else {
                        baVar.field_signedVersion = e6Var2.f397959e;
                        zInsert = super.insert(baVar);
                    }
                    if (zInsert) {
                        m2.j("MicroMsg.SignedAgreementInfoStorage", "[+] store agreement %s successfully, update cache now. self_username: %s", Integer.valueOf(e6Var2.f397958d), str);
                        treeMap.put(Integer.valueOf(e6Var2.f397958d), e6Var2);
                    } else {
                        m2.e("MicroMsg.SignedAgreementInfoStorage", "[-] store agreement %s failed. self_username: %s", Integer.valueOf(e6Var2.f397958d), str);
                    }
                }
                this.f216552d.h(jB);
                ((HashMap) this.f216553e).put(str, new ArrayList(treeMap.values()));
            } catch (Throwable th6) {
                this.f216552d.h(jB);
                throw th6;
            }
        }
    }

    public void x0(String str) {
        ba baVar = new ba();
        baVar.field_selfUsername = str;
        if (!super.delete(baVar, "selfUsername")) {
            m2.e("MicroMsg.SignedAgreementInfoStorage", "[-] fail to clear signed agreement infos. self_username: %s", str);
        } else {
            m2.j("MicroMsg.SignedAgreementInfoStorage", "[+] clear signed agreement infos successfully. self_username: %s", str);
            ((HashMap) this.f216553e).remove(str);
        }
    }
}
