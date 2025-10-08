package pt0;

import android.content.SharedPreferences;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import nt0.n8;

/* loaded from: classes7.dex */
public abstract class a {

    /* renamed from: a, reason: collision with root package name */
    public final List f330578a = new ArrayList();

    /* renamed from: b, reason: collision with root package name */
    public final String f330579b = e();

    /* renamed from: c, reason: collision with root package name */
    public final String[] f330580c = d();

    public void a(g gVar) {
        List list = this.f330578a;
        if (((ArrayList) list).contains(gVar)) {
            return;
        }
        ((ArrayList) list).add(gVar);
    }

    public void b(String str) {
        SharedPreferences sharedPreferencesE = n8.b().E("banner");
        if (sharedPreferencesE == null) {
            return;
        }
        SharedPreferences.Editor editorEdit = sharedPreferencesE.edit();
        StringBuilder sb6 = new StringBuilder();
        String str2 = this.f330579b;
        sb6.append(str2);
        sb6.append(str);
        editorEdit.remove(sb6.toString()).commit();
        String[] strArr = this.f330580c;
        if (strArr != null) {
            for (String str3 : strArr) {
                if (str3 != null) {
                    sharedPreferencesE.edit().remove(str2 + str3 + str).commit();
                }
            }
        }
        Iterator it = ((ArrayList) this.f330578a).iterator();
        while (it.hasNext()) {
            ((g) it.next()).b();
        }
    }

    public String c(String str, String str2) {
        SharedPreferences sharedPreferencesE = n8.b().E("banner");
        if (sharedPreferencesE == null || str2 == null) {
            return null;
        }
        return sharedPreferencesE.getString(this.f330579b + str2 + str, null);
    }

    public String[] d() {
        return null;
    }

    public abstract String e();

    public boolean f(String str) {
        SharedPreferences sharedPreferencesE = n8.b().E("banner");
        if (sharedPreferencesE == null) {
            return false;
        }
        StringBuilder sb6 = new StringBuilder();
        sb6.append(this.f330579b);
        sb6.append(str);
        return sharedPreferencesE.getBoolean(sb6.toString(), false);
    }

    public void g(String str, boolean z16, String[] strArr) {
        SharedPreferences sharedPreferencesE = n8.b().E("banner");
        if (sharedPreferencesE == null) {
            return;
        }
        Arrays.toString(strArr);
        SharedPreferences.Editor editorEdit = sharedPreferencesE.edit();
        StringBuilder sb6 = new StringBuilder();
        String str2 = this.f330579b;
        sb6.append(str2);
        sb6.append(str);
        editorEdit.putBoolean(sb6.toString(), z16).commit();
        String[] strArr2 = this.f330580c;
        if (strArr2 != null && strArr != null && strArr2.length == strArr.length) {
            int i16 = 0;
            for (String str3 : strArr2) {
                if (str3 != null) {
                    String str4 = strArr[i16];
                    if (str4 == null) {
                        str4 = "";
                    }
                    sharedPreferencesE.edit().putString(str2 + str3 + str, str4).commit();
                }
                i16++;
            }
        }
        Iterator it = ((ArrayList) this.f330578a).iterator();
        while (it.hasNext()) {
            ((g) it.next()).a(z16);
        }
    }
}
