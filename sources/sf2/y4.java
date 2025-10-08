package sf2;

import android.content.Context;
import com.tencent.mm.protocal.protobuf.FinderJumpInfo;
import com.tencent.mm.protocal.protobuf.MiniAppInfo;
import java.util.LinkedList;
import wq4.w26;
import wq4.wd2;

/* loaded from: classes2.dex */
public final class y4 {

    /* renamed from: i, reason: collision with root package name */
    public static final w4 f355686i = new w4(null);

    /* renamed from: a, reason: collision with root package name */
    public final String f355687a;

    /* renamed from: b, reason: collision with root package name */
    public final String f355688b;

    /* renamed from: c, reason: collision with root package name */
    public final String f355689c;

    /* renamed from: d, reason: collision with root package name */
    public final String f355690d;

    /* renamed from: e, reason: collision with root package name */
    public final z4 f355691e;

    /* renamed from: f, reason: collision with root package name */
    public final String f355692f;

    /* renamed from: g, reason: collision with root package name */
    public final int f355693g;

    /* renamed from: h, reason: collision with root package name */
    public final String f355694h;

    public y4(String title, String productID, String appID, String pagePath, z4 source, String str, int i16, String extInfo) {
        kotlin.jvm.internal.o.g(title, "title");
        kotlin.jvm.internal.o.g(productID, "productID");
        kotlin.jvm.internal.o.g(appID, "appID");
        kotlin.jvm.internal.o.g(pagePath, "pagePath");
        kotlin.jvm.internal.o.g(source, "source");
        kotlin.jvm.internal.o.g(extInfo, "extInfo");
        this.f355687a = title;
        this.f355688b = productID;
        this.f355689c = appID;
        this.f355690d = pagePath;
        this.f355691e = source;
        this.f355692f = str;
        this.f355693g = i16;
        this.f355694h = extInfo;
    }

    public final FinderJumpInfo a(Context context) {
        kotlin.jvm.internal.o.g(context, "context");
        lf0.g gVar = new lf0.g();
        String str = this.f355688b;
        gVar.h("product_id", str);
        FinderJumpInfo finderJumpInfo = new FinderJumpInfo();
        finderJumpInfo.setJumpinfo_type(1);
        int i16 = this.f355693g;
        if (i16 == 0) {
            i16 = 1;
        }
        finderJumpInfo.setBusiness_type(i16);
        finderJumpInfo.setBusiness_category(1);
        String string = this.f355692f;
        if (string == null || string.length() == 0) {
            dl2.c0 c0Var = dl2.c0.f214813a;
            wd2 wd2Var = (wd2) dl2.c0.f214819g.getCustom(3);
            string = wd2Var != null ? wd2Var.getString(1) : null;
        }
        finderJumpInfo.setIcon_url(string);
        finderJumpInfo.setWording(this.f355687a);
        MiniAppInfo miniAppInfo = new MiniAppInfo();
        miniAppInfo.setApp_id(this.f355689c);
        miniAppInfo.setPath(this.f355690d);
        miniAppInfo.setFetch_info_id(str);
        finderJumpInfo.setMini_app_info(miniAppInfo);
        finderJumpInfo.setExt_info(gVar.toString());
        byte[] bytes = this.f355694h.getBytes(wk5.c.f393260a);
        kotlin.jvm.internal.o.f(bytes, "getBytes(...)");
        finderJumpInfo.setExt_buff(com.tencent.mm.protobuf.g.b(bytes));
        finderJumpInfo.setSource(1);
        if (x4.f355652a[this.f355691e.ordinal()] == 1) {
            LinkedList<w26> style = finderJumpInfo.getStyle();
            w26 w26Var = new w26();
            w26Var.set(1, 1);
            w26Var.set(2, 0);
            w26Var.set(0, 1);
            style.add(w26Var);
            LinkedList<w26> style2 = finderJumpInfo.getStyle();
            w26 w26Var2 = new w26();
            w26Var2.set(1, 6);
            w26Var2.set(2, 2);
            w26Var2.set(0, 1);
            style2.add(w26Var2);
        }
        return finderJumpInfo;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof y4)) {
            return false;
        }
        y4 y4Var = (y4) obj;
        return kotlin.jvm.internal.o.b(this.f355687a, y4Var.f355687a) && kotlin.jvm.internal.o.b(this.f355688b, y4Var.f355688b) && kotlin.jvm.internal.o.b(this.f355689c, y4Var.f355689c) && kotlin.jvm.internal.o.b(this.f355690d, y4Var.f355690d) && this.f355691e == y4Var.f355691e && kotlin.jvm.internal.o.b(this.f355692f, y4Var.f355692f) && this.f355693g == y4Var.f355693g && kotlin.jvm.internal.o.b(this.f355694h, y4Var.f355694h);
    }

    public int hashCode() {
        int iHashCode = ((((((((this.f355687a.hashCode() * 31) + this.f355688b.hashCode()) * 31) + this.f355689c.hashCode()) * 31) + this.f355690d.hashCode()) * 31) + this.f355691e.hashCode()) * 31;
        String str = this.f355692f;
        return ((((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + Integer.hashCode(this.f355693g)) * 31) + this.f355694h.hashCode();
    }

    public String toString() {
        return "FinderSelectProductInfo(title=" + this.f355687a + ", productID=" + this.f355688b + ", appID=" + this.f355689c + ", pagePath=" + this.f355690d + ", source=" + this.f355691e + ", iconUrl=" + this.f355692f + ", busienssType=" + this.f355693g + ", extInfo=" + this.f355694h + ')';
    }
}
