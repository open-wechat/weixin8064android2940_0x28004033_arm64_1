package vp4;

import android.content.Context;
import android.graphics.Rect;
import com.eclipsesource.mmv8.Platform;
import com.tencent.mm.sdk.platformtools.da;
import com.tencent.mm.sdk.platformtools.j;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import nt0.n8;

/* loaded from: classes10.dex */
public class b {

    /* renamed from: a, reason: collision with root package name */
    public final String f385374a;

    /* renamed from: b, reason: collision with root package name */
    public final String f385375b;

    /* renamed from: c, reason: collision with root package name */
    public final String f385376c;

    /* renamed from: d, reason: collision with root package name */
    public final boolean f385377d;

    /* renamed from: e, reason: collision with root package name */
    public final boolean f385378e;

    /* renamed from: f, reason: collision with root package name */
    public String f385379f;

    /* renamed from: g, reason: collision with root package name */
    public String f385380g;

    /* renamed from: h, reason: collision with root package name */
    public String f385381h;

    /* renamed from: i, reason: collision with root package name */
    public Map f385382i;

    public b(String str, String str2, String str3, boolean z16, boolean z17) {
        this.f385374a = str;
        this.f385375b = str2;
        this.f385376c = str3;
        this.f385377d = z16;
        this.f385378e = z17;
    }

    public static void a() {
        n8.b().q().w(8193, "");
        n8.b().q().w(8449, 0L);
    }

    public static String b(String str) {
        int iIndexOf = str.indexOf("tips/");
        a aVar = a.DOWNLOAD;
        a aVar2 = a.ASSET;
        a aVar3 = iIndexOf == 0 ? aVar2 : str.indexOf("weixin://") == 0 ? aVar : a.ERROR;
        if (aVar3 == aVar2) {
            return str;
        }
        if (aVar3 != aVar) {
            return null;
        }
        int iLastIndexOf = str.lastIndexOf("/");
        String strSubstring = (iLastIndexOf < 0 || iLastIndexOf >= str.length() + (-1)) ? null : str.substring(iLastIndexOf + 1);
        if (strSubstring == null) {
            return null;
        }
        return py2.a.a() + strSubstring;
    }

    public static ArrayList c(Context context, String str) {
        HashSet hashSet;
        Map mapC;
        if (str != null && str.length() >= 0) {
            String strG = j.g(context);
            if (strG == null) {
                hashSet = null;
            } else {
                hashSet = new HashSet();
                hashSet.add(strG);
                String strF = j.f(context);
                if (strF != null) {
                    String[] strArrSplit = strF.split("_");
                    String str2 = (strArrSplit == null || strArrSplit.length < 2) ? null : strArrSplit[0];
                    hashSet.add(str2 + "_L");
                    hashSet.add(str2 + "_P");
                }
            }
            if (hashSet == null || hashSet.size() <= 0 || (mapC = da.c(str, "tips", null)) == null) {
                return null;
            }
            ArrayList arrayList = new ArrayList();
            int i16 = 0;
            while (true) {
                StringBuilder sb6 = new StringBuilder(".tips.tip");
                sb6.append(i16 > 0 ? Integer.valueOf(i16) : "");
                String string = sb6.toString();
                if (mapC.get(string) == null) {
                    break;
                }
                String str3 = (String) mapC.get(string + ".$id");
                String str4 = (String) mapC.get(string + ".$platform");
                if (str4.equals(Platform.ANDROID)) {
                    b bVar = new b(str3, str4, (String) mapC.get(string + ".$device"), x8.t1(Boolean.valueOf((String) mapC.get(string + ".$enableclose"))), x8.t1(Boolean.valueOf((String) mapC.get(string + ".$transparentclose"))));
                    int iO = x8.O((String) mapC.get(string + ".title.$x"), 0);
                    int iO2 = x8.O((String) mapC.get(string + ".title.$y"), 0);
                    int iO3 = x8.O((String) mapC.get(string + ".title.$width"), 0);
                    int iO4 = x8.O((String) mapC.get(string + ".title.$font"), 0);
                    x8.L((String) mapC.get(string + ".title.$color"), 0);
                    new Rect(iO, iO2, iO3 + iO, iO4 + iO2);
                    int iO5 = x8.O((String) mapC.get(string + ".description.$x"), 0);
                    int iO6 = x8.O((String) mapC.get(string + ".description.$y"), 0);
                    int iO7 = x8.O((String) mapC.get(string + ".description.$width"), 0);
                    int iO8 = x8.O((String) mapC.get(string + ".description.$font"), 0);
                    x8.L((String) mapC.get(string + ".description.$color"), 0);
                    new Rect(iO5, iO6, iO7 + iO5, iO8 + iO6);
                    bVar.f385381h = (String) mapC.get(string + ".url");
                    bVar.f385379f = (String) mapC.get(string + ".time.start");
                    bVar.f385380g = (String) mapC.get(string + ".time.end");
                    HashMap map = new HashMap();
                    int i17 = 0;
                    while (true) {
                        StringBuilder sb7 = new StringBuilder();
                        sb7.append(string);
                        sb7.append(".images.image");
                        sb7.append(i17 > 0 ? Integer.valueOf(i17) : "");
                        String string2 = sb7.toString();
                        String str5 = (String) mapC.get(string2);
                        if (str5 == null) {
                            break;
                        }
                        String str6 = (String) mapC.get(string2 + ".$type");
                        if (hashSet.contains(str6)) {
                            map.put(str6, str5);
                        }
                        i17++;
                    }
                    if (map.size() > 0) {
                        bVar.f385382i = map;
                    }
                    arrayList.add(bVar);
                }
                i16++;
            }
            arrayList.size();
            if (arrayList.size() > 0) {
                return arrayList;
            }
        }
        return null;
    }

    public final String toString() {
        StringBuilder sb6 = new StringBuilder("ad.id=");
        sb6.append(this.f385374a);
        sb6.append(", platform=");
        sb6.append(this.f385375b);
        sb6.append(", device=");
        sb6.append(this.f385376c);
        sb6.append(this.f385377d ? ", closable" : "");
        sb6.append(this.f385378e ? ", trans-closable" : "");
        return sb6.toString();
    }
}
