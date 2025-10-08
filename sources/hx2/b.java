package hx2;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.wcdb.core.Database;
import qy1.d;

/* loaded from: classes7.dex */
public class b {

    /* renamed from: a, reason: collision with root package name */
    public String f265584a = "";

    /* renamed from: b, reason: collision with root package name */
    public int f265585b = 0;

    /* renamed from: c, reason: collision with root package name */
    public String f265586c = " ";

    /* renamed from: d, reason: collision with root package name */
    public long f265587d = Database.DictDefaultMatchValue;

    /* renamed from: e, reason: collision with root package name */
    public String f265588e = "";

    /* renamed from: f, reason: collision with root package name */
    public int f265589f = 0;

    public static boolean b(String str, String str2) {
        if (x8.K0(str) || x8.K0(str2)) {
            return false;
        }
        return x8.D0(str.replaceAll(d.g().j("clicfg_android_solitaire_content_equal_white_list_regex", "(\\.|\u3002|,|\uff0c|:|\uff1a|;|\uff1b|\u3001|-|\\s)", true, true), "").replace(" ", "").toLowerCase(), str2.replaceAll(d.g().j("clicfg_android_solitaire_content_equal_white_list_regex", "(\\.|\u3002|,|\uff0c|:|\uff1a|;|\uff1b|\u3001|-|\\s)", true, true), "").replace(" ", "").toLowerCase());
    }

    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public b clone() {
        b bVar;
        Exception e16;
        try {
            bVar = new b();
        } catch (Exception e17) {
            bVar = null;
            e16 = e17;
        }
        try {
            bVar.f265584a = this.f265584a;
            bVar.f265585b = this.f265585b;
            bVar.f265586c = this.f265586c;
            bVar.f265587d = this.f265587d;
            bVar.f265588e = this.f265588e;
            bVar.f265589f = this.f265589f;
        } catch (Exception e18) {
            e16 = e18;
            m2.j("MicroMsg.groupsolitaire.GroupSolitatireItem", "clone() Exception:%s %s", e16.getClass(), e16.getMessage());
            return bVar;
        }
        return bVar;
    }

    public boolean equals(Object obj) {
        b bVar = (b) obj;
        if (x8.D0(this.f265584a, bVar.f265584a)) {
            return x8.D0(this.f265588e.trim(), bVar.f265588e.trim());
        }
        if (x8.D0(this.f265588e.trim(), bVar.f265588e.trim())) {
            return true;
        }
        return b(this.f265588e.trim(), bVar.f265588e.trim());
    }

    public int hashCode() {
        if (x8.K0(this.f265588e) || x8.K0(this.f265588e.trim())) {
            return 0;
        }
        return this.f265588e.trim().replaceAll(d.g().j("clicfg_android_solitaire_content_equal_white_list_regex", "(\\.|\u3002|,|\uff0c|:|\uff1a|;|\uff1b|\u3001|-|\\s)", true, true), "").replace(" ", "").toLowerCase().hashCode();
    }

    public String toString() {
        return "GroupSolitatireItem{username='" + this.f265584a + "', asheader=" + this.f265585b + ", separator='" + this.f265586c + "', createtime=" + this.f265587d + ", content='" + this.f265588e + "', orderNum='" + this.f265589f + "'}";
    }
}
