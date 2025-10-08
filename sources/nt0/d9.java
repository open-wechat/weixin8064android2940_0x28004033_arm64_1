package nt0;

import android.content.SharedPreferences;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes7.dex */
public class d9 {

    /* renamed from: b */
    public static d9 f314174b;

    /* renamed from: a */
    public c9 f314175a;

    public static d9 e() {
        synchronized (d9.class) {
            if (f314174b == null) {
                f314174b = new d9();
            }
        }
        return f314174b;
    }

    public b9 a() {
        b9 b9Var = b9.NO_INIT;
        try {
            String str = (String) n8.b().q().l(4097, "");
            String str2 = (String) n8.b().q().l(6, "");
            boolean z16 = (w1.q() & 131072) == 0;
            w1.q();
            if (str == null || str.length() <= 0) {
                str = null;
            }
            if (str2 == null || str2.length() <= 0) {
                str2 = null;
            }
            return (str == null && str2 == null) ? b9Var : (str == null || str2 != null) ? z16 ? b9.SUCC : b9.SUCC_UNLOAD : b9.SET_MOBILE;
        } catch (Exception unused) {
            return b9Var;
        }
    }

    public void b(int i16, int i17) {
        SharedPreferences sharedPreferencesE = n8.b().E("banner");
        if (sharedPreferencesE == null) {
            return;
        }
        SharedPreferences.Editor editorEdit = sharedPreferencesE.edit();
        if (i17 == 1) {
            editorEdit.remove("CurrentType").remove("CurrentShowType").remove("CurrentData").commit();
        } else if (i17 == 2) {
            editorEdit.remove("CurrentType").remove("CurrentShowType").remove("CurrentData").commit();
            ArrayList arrayList = (ArrayList) c("HistoryInfo");
            if (!arrayList.contains(Integer.valueOf(i16))) {
                arrayList.add(Integer.valueOf(i16));
            }
            f("HistoryInfo", arrayList);
        } else if (i17 == 3 && i16 == 3) {
            editorEdit.remove("CurrentType").remove("CurrentShowType").remove("CurrentData").commit();
        }
        c9 c9Var = this.f314175a;
        if (c9Var != null) {
            ((com.tencent.mm.ui.conversation.banner.r) c9Var).a();
        }
    }

    public final List c(String str) {
        SharedPreferences sharedPreferencesE = n8.b().E("banner");
        if (sharedPreferencesE == null) {
            return null;
        }
        int i16 = sharedPreferencesE.getInt(str + "ArraySize", 0);
        ArrayList arrayList = new ArrayList(i16);
        for (int i17 = 0; i17 < i16; i17++) {
            arrayList.add(Integer.valueOf(sharedPreferencesE.getInt(str + i17, 0)));
        }
        return arrayList;
    }

    public a9 d() {
        SharedPreferences sharedPreferencesE = n8.b().E("banner");
        if (sharedPreferencesE == null) {
            return null;
        }
        int i16 = sharedPreferencesE.getInt("CurrentType", -1);
        int i17 = sharedPreferencesE.getInt("CurrentShowType", -1);
        String string = sharedPreferencesE.getString("CurrentData", "");
        if (i16 != -1) {
            b9 b9Var = b9.SUCC;
            if (i16 == 1) {
                b9 b9VarA = a();
                if (b9VarA == b9Var || b9VarA == b9.SUCC_UNLOAD || ot0.v.aa().a()) {
                    if (ot0.v.aa().a()) {
                        com.tencent.mm.sdk.platformtools.m2.j("MicorMsg.MainFrameBannerStorage", "has abtest case. ignore bind bind contacts banner.", null);
                    } else {
                        com.tencent.mm.sdk.platformtools.m2.j("MicorMsg.MainFrameBannerStorage", "already Bind the Mobile", null);
                    }
                }
            } else if (i16 != 2) {
                if (i16 == 3) {
                    com.tencent.mm.sdk.platformtools.m2.j("MicorMsg.MainFrameBannerStorage", "avatar already existed", null);
                    return null;
                }
                if (i16 == 11 || i16 == 10000 || i16 == 57005) {
                    return null;
                }
            } else if (a() == b9Var || ot0.v.aa().a()) {
                if (ot0.v.aa().a()) {
                    com.tencent.mm.sdk.platformtools.m2.j("MicorMsg.MainFrameBannerStorage", "has abtest case. ignore bind upload contacts banner.", null);
                } else {
                    com.tencent.mm.sdk.platformtools.m2.j("MicorMsg.MainFrameBannerStorage", "already upload the contacts", null);
                }
                return null;
            }
            return new a9(i16, i17, string);
        }
        return null;
    }

    public final boolean f(String str, List list) {
        SharedPreferences sharedPreferencesE = n8.b().E("banner");
        if (sharedPreferencesE == null) {
            return false;
        }
        SharedPreferences.Editor editorEdit = sharedPreferencesE.edit();
        editorEdit.putInt(str + "ArraySize", list.size());
        for (int i16 = 0; i16 < list.size(); i16++) {
            editorEdit.putInt(str + i16, ((Integer) list.get(i16)).intValue());
        }
        return editorEdit.commit();
    }

    public boolean g(a9 a9Var) {
        SharedPreferences sharedPreferencesE;
        if (a9Var == null) {
            return false;
        }
        int i16 = a9Var.f314085a;
        if (i16 == 10000) {
            SharedPreferences sharedPreferencesE2 = n8.b().E("banner");
            if (sharedPreferencesE2 != null) {
                sharedPreferencesE2.edit().clear().commit();
            }
            c9 c9Var = this.f314175a;
            if (c9Var != null) {
                ((com.tencent.mm.ui.conversation.banner.r) c9Var).a();
            }
            return true;
        }
        if (i16 == 57005 || (sharedPreferencesE = n8.b().E("banner")) == null) {
            return false;
        }
        SharedPreferences.Editor editorEdit = sharedPreferencesE.edit();
        a9 a9VarD = d();
        boolean zContains = true ^ ((ArrayList) c("HistoryInfo")).contains(Integer.valueOf(i16));
        if (a9VarD != null && a9VarD.f314086b == 2) {
            List listC = c("HistoryInfo");
            int i17 = a9VarD.f314085a;
            ArrayList arrayList = (ArrayList) listC;
            if (!arrayList.contains(Integer.valueOf(i17))) {
                arrayList.add(Integer.valueOf(i17));
            }
            f("HistoryInfo", arrayList);
        }
        if (zContains) {
            editorEdit.putInt("CurrentType", i16).putInt("CurrentShowType", a9Var.f314086b).putString("CurrentData", a9Var.f314087c).commit();
        }
        c9 c9Var2 = this.f314175a;
        if (c9Var2 != null) {
            ((com.tencent.mm.ui.conversation.banner.r) c9Var2).a();
        }
        return zContains;
    }
}
