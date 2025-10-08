package ws1;

import android.content.Context;
import android.content.SharedPreferences;
import android.util.Base64;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes9.dex */
public class l {

    /* renamed from: a, reason: collision with root package name */
    public int f416879a;

    /* renamed from: b, reason: collision with root package name */
    public String f416880b;

    /* renamed from: c, reason: collision with root package name */
    public int f416881c;

    /* renamed from: d, reason: collision with root package name */
    public String f416882d;

    /* renamed from: e, reason: collision with root package name */
    public String f416883e;

    /* renamed from: f, reason: collision with root package name */
    public String f416884f;

    /* renamed from: g, reason: collision with root package name */
    public List f416885g;

    /* renamed from: h, reason: collision with root package name */
    public long f416886h;

    /* renamed from: i, reason: collision with root package name */
    public String f416887i;

    /* renamed from: j, reason: collision with root package name */
    public int f416888j;

    /* renamed from: k, reason: collision with root package name */
    public String f416889k;

    /* renamed from: l, reason: collision with root package name */
    public String f416890l;

    /* renamed from: m, reason: collision with root package name */
    public String f416891m;

    /* renamed from: n, reason: collision with root package name */
    public String f416892n;

    /* renamed from: o, reason: collision with root package name */
    public String f416893o;

    /* renamed from: p, reason: collision with root package name */
    public String f416894p;

    /* renamed from: q, reason: collision with root package name */
    public int f416895q;

    /* renamed from: r, reason: collision with root package name */
    public String f416896r;

    public static void a(Context context, String str) {
        if (x8.K0(str)) {
            return;
        }
        SharedPreferences sharedPreferences = context.getSharedPreferences("search_history_href", 0);
        sharedPreferences.edit().putString("search_history_list", sharedPreferences.getString("search_history_list", "").replace(Base64.encodeToString(str.getBytes(), 0) + ";", "")).commit();
    }

    public static List b(Context context) {
        ArrayList arrayList = new ArrayList();
        String string = context.getSharedPreferences("search_history_href", 0).getString("search_history_list", "");
        if (x8.K0(string)) {
            return arrayList;
        }
        int i16 = 0;
        for (String str : string.split(";")) {
            if (!x8.K0(str)) {
                l lVar = new l();
                lVar.f416879a = 2;
                lVar.f416880b = new String(Base64.decode(str, 0));
                i16++;
                lVar.f416888j = i16;
                arrayList.add(lVar);
            }
        }
        if (!x8.L0(arrayList)) {
            l lVar2 = new l();
            lVar2.f416879a = 1;
            arrayList.add(0, lVar2);
        }
        return arrayList;
    }

    public boolean equals(Object obj) {
        String str;
        return (!(obj instanceof l) || (str = ((l) obj).f416880b) == null) ? super.equals(obj) : str.equals(this.f416880b);
    }
}
