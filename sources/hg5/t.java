package hg5;

import android.content.SharedPreferences;
import com.tencent.xweb.d2;
import com.tencent.xweb.e2;
import gg5.t0;
import gg5.v0;
import gg5.w3;
import gg5.x3;
import gg5.y3;
import java.io.File;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import org.xwalk.core.XWalkEnvironment;

/* loaded from: classes6.dex */
public class t extends v0 {

    /* renamed from: f */
    public final Object f261542f = new Object();

    /* renamed from: g */
    public final r f261543g = new r();

    /* renamed from: h */
    public final Map f261544h = new HashMap();

    /* renamed from: i */
    public int f261545i = 0;

    /* renamed from: j */
    public int f261546j = 0;

    /* renamed from: k */
    public int f261547k = 0;

    /* renamed from: l */
    public int f261548l = 0;

    /* renamed from: m */
    public int f261549m = 0;

    /* renamed from: n */
    public boolean f261550n = false;

    /* renamed from: o */
    public String f261551o = "";

    /* renamed from: p */
    public o f261552p = null;

    /* renamed from: q */
    public String f261553q = "0";

    /* renamed from: r */
    public final String f261554r = y3.b();

    /* renamed from: s */
    public final dg5.m f261555s = new dg5.m();

    /* JADX WARN: Removed duplicated region for block: B:294:0x0287  */
    @Override // gg5.v0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object d(java.lang.Object[] r19) {
        /*
            Method dump skipped, instructions count: 800
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: hg5.t.d(java.lang.Object[]):java.lang.Object");
    }

    @Override // gg5.v0
    public void g(Object obj) {
        Integer num = (Integer) obj;
        if (num.intValue() == -3) {
            o(5, num.intValue());
            return;
        }
        int iIntValue = num.intValue();
        dg5.m mVar = this.f261555s;
        if (iIntValue == -4) {
            mVar.f211244a = num.intValue();
            dg5.o.a(mVar);
            o(5, num.intValue());
            return;
        }
        if ("6".equals(this.f261553q)) {
            w3.a("XWalkPluginUpdaterChecker", "check type is only install embed plugin, skip download");
            o(5, 0);
            return;
        }
        w3.a("XWalkPluginUpdaterChecker", "doFetchPluginUpdateConfig start");
        if (!gg5.z.b()) {
            w3.a("XWalkPluginUpdaterChecker", "doFetchPluginUpdateConfig network not available");
            mVar.f211244a = -2;
            dg5.o.a(mVar);
            o(5, -2);
            return;
        }
        if (!p(2, 1, null)) {
            w3.a("XWalkPluginUpdaterChecker", "status change to fetch config failed");
            mVar.f211244a = -1;
            dg5.o.a(mVar);
            o(5, -1);
            return;
        }
        eg5.r rVar = new eg5.r();
        rVar.f221265a = this.f261554r;
        rVar.f221266b = XWalkEnvironment.f321769c.getDir("xwalkconfig", 0).getAbsolutePath() + File.separator + "pluginUpdateConfig.xml";
        eg5.u.k(rVar, new q(this));
    }

    @Override // gg5.v0
    public void h() {
        p(1, 1, null);
    }

    public final boolean k() {
        String str = this.f261551o;
        return (str == null || str.isEmpty() || this.f261552p == null) ? false : true;
    }

    public void l(String str, int i16) {
        w3.a("XWalkPluginUpdaterChecker", "onNotifyResult: " + str + " install retCode: " + i16);
        synchronized (this.f261542f) {
            if (this.f261543g.f261537a == 5) {
                return;
            }
            boolean z16 = true;
            if (i16 == -3) {
                this.f261546j++;
            } else if (i16 == -1) {
                this.f261547k++;
            } else if (i16 == -2) {
                this.f261548l++;
            } else if (i16 == 0) {
                this.f261549m++;
            }
            ((s) ((HashMap) this.f261544h).get(str)).f261541c = true;
            Iterator it = ((HashMap) this.f261544h).entrySet().iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                s sVar = (s) ((Map.Entry) it.next()).getValue();
                if (sVar != null && !sVar.f261541c) {
                    z16 = false;
                    break;
                }
            }
            int i17 = this.f261543g.f261537a;
            if (z16) {
                ((HashMap) this.f261544h).clear();
                r rVar = this.f261543g;
                rVar.f261537a = 5;
                int i18 = this.f261547k;
                if (i18 > 0 && this.f261548l == 0) {
                    rVar.f261538b = -10;
                } else if (i18 == 0 && this.f261548l > 0) {
                    rVar.f261538b = -11;
                } else if (i18 > 0 || this.f261548l > 0) {
                    rVar.f261538b = -9;
                }
            }
            r rVar2 = this.f261543g;
            m(i17, rVar2.f261537a, rVar2.f261538b);
        }
    }

    public final void m(int i16, int i17, int i18) {
        if (i17 <= i16) {
            w3.a("XWalkPluginUpdaterChecker", "status not changed, return");
            return;
        }
        w3.a("XWalkPluginUpdaterChecker", "change status from " + i16 + " to " + i17 + ", errcode:" + i18);
        if (k()) {
            if (i16 == 0 && i17 == 1) {
                this.f261552p.a();
            } else if (i16 != 0 && i17 == 5) {
                this.f261552p.c(i18);
            }
        }
        if (i17 == 5) {
            t0.t(15718, this.f261543g.f261538b + "," + this.f261545i + "," + this.f261546j + "," + this.f261547k + "," + this.f261548l + "," + this.f261549m);
            SharedPreferences sharedPreferencesH = x3.h("xwalk_plugin_update_info");
            if (sharedPreferencesH != null) {
                SharedPreferences.Editor editorEdit = sharedPreferencesH.edit();
                editorEdit.remove("nUpdatingProcessId");
                editorEdit.commit();
                w3.a("XWalkPluginUpdater", "plugin update progress finish");
            }
            this.f261550n = true;
        }
    }

    public void n(HashMap map, String str, o oVar) {
        if (map != null) {
            String str2 = (String) map.get("UpdaterCheckType");
            this.f261553q = str2;
            if (str2 == null || str2.isEmpty()) {
                w3.f("XWalkPluginUpdaterChecker", "setParams, not set type, use default type: timer");
                this.f261553q = "0";
            }
        }
        this.f261551o = str;
        this.f261552p = oVar;
        String str3 = this.f261553q;
        dg5.m mVar = this.f261555s;
        mVar.f211245b = str3;
        mVar.f211246c = k() ? this.f261551o : "";
        mVar.f211248e = this.f261554r;
        w3.a("XWalkPluginUpdaterChecker", "create XWalkPluginUpdaterChecker, singlePlugin:" + this.f261551o + ", notifyType:" + this.f261553q + " [0:timer/1:notify/2:force/4:embed/5:config/6:embedPlugin/7:auto]");
    }

    public final boolean o(int i16, int i17) {
        return p(i16, i17, null);
    }

    public final boolean p(int i16, int i17, Map map) {
        int i18;
        int i19;
        int i26;
        synchronized (this.f261542f) {
            r rVar = this.f261543g;
            i18 = rVar.f261537a;
            if (i16 > i18) {
                rVar.f261537a = i16;
                if (i17 != 1) {
                    rVar.f261538b = i17;
                }
                if (i16 == 4) {
                    if (((HashMap) this.f261544h).size() == 0) {
                        this.f261543g.f261537a = 5;
                    } else {
                        Iterator it = ((HashMap) this.f261544h).entrySet().iterator();
                        while (it.hasNext()) {
                            s sVar = (s) ((Map.Entry) it.next()).getValue();
                            if (sVar != null && !sVar.f261541c) {
                                v0 v0Var = sVar.f261539a;
                                v0Var.f247081d.set(true);
                                v0Var.f247079b.cancel(true);
                            }
                        }
                    }
                } else if (i16 == 3 && map != null) {
                    for (Map.Entry entry : map.entrySet()) {
                        String str = (String) entry.getKey();
                        s sVar2 = (s) entry.getValue();
                        ((HashMap) this.f261544h).put(str, sVar2);
                        int i27 = sVar2.f261540b;
                        if (i27 == 1) {
                            ((d2) sVar2.f261539a).e(new Void[0]);
                        } else if (i27 == 2) {
                            ((e2) sVar2.f261539a).e(new Void[0]);
                        } else {
                            ((HashMap) this.f261544h).remove(str);
                        }
                    }
                    this.f261545i = ((HashMap) this.f261544h).size();
                }
            }
            r rVar2 = this.f261543g;
            i19 = rVar2.f261537a;
            i26 = rVar2.f261538b;
        }
        m(i18, i19, i26);
        return i19 > i18;
    }
}
