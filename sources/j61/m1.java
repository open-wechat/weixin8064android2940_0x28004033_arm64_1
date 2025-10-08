package j61;

import com.tencent.mm.plugin.appbrand.page.u2;
import com.tencent.mm.plugin.appbrand.t8;
import com.tencent.mm.plugin.lite.LiteAppCenter;
import com.tencent.thumbplayer.tmediacodec.util.MimeTypes;
import java.util.LinkedList;

/* loaded from: classes8.dex */
public class m1 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ t8 f277539d;

    /* renamed from: e */
    public final /* synthetic */ int f277540e;

    /* renamed from: f */
    public final /* synthetic */ int f277541f;

    /* renamed from: g */
    public final /* synthetic */ String f277542g;

    /* renamed from: h */
    public final /* synthetic */ String f277543h;

    /* renamed from: i */
    public final /* synthetic */ String f277544i;

    /* renamed from: m */
    public final /* synthetic */ String f277545m;

    /* renamed from: n */
    public final /* synthetic */ n1 f277546n;

    public m1(n1 n1Var, t8 t8Var, int i16, int i17, String str, String str2, String str3, String str4) {
        this.f277546n = n1Var;
        this.f277539d = t8Var;
        this.f277540e = i16;
        this.f277541f = i17;
        this.f277542g = str;
        this.f277543h = str2;
        this.f277544i = str3;
        this.f277545m = str4;
    }

    @Override // java.lang.Runnable
    public void run() {
        int iL;
        int iL2;
        t8 t8Var = this.f277539d;
        u2 currentPage = t8Var.getRuntime().d0().getCurrentPage();
        boolean z16 = currentPage instanceof com.tencent.mm.plugin.appbrand.page.x1;
        n1 n1Var = this.f277546n;
        int i16 = this.f277540e;
        if (!z16) {
            t8Var.a(i16, n1Var.o("fail:not TabBar page"));
            return;
        }
        qe1.t tabBar = ((com.tencent.mm.plugin.appbrand.page.x1) currentPage).getTabBar();
        String str = this.f277544i;
        String str2 = this.f277545m;
        tabBar.getClass();
        try {
            iL = zc1.z.l(str);
        } catch (Exception unused) {
            iL = 0;
        }
        try {
            iL2 = zc1.z.l(str2);
        } catch (Exception unused2) {
            iL2 = -1;
        }
        int i17 = 0;
        while (true) {
            LinkedList linkedList = tabBar.f336059i;
            if (i17 >= linkedList.size()) {
                tabBar.e(new qe1.b(tabBar));
                t8Var.a(i16, n1Var.o("ok"));
                return;
            }
            if (i17 == this.f277541f) {
                qe1.r rVar = (qe1.r) linkedList.get(i17);
                rVar.f336049f = false;
                rVar.f336050g = "";
                rVar.f336051h = 0;
                rVar.f336052i = -1;
                String str3 = this.f277542g;
                if ("redDot".equals(str3)) {
                    ((qe1.r) linkedList.get(i17)).f336049f = true;
                } else if (MimeTypes.BASE_TYPE_TEXT.equals(str3)) {
                    ((qe1.r) linkedList.get(i17)).f336050g = this.f277543h;
                    ((qe1.r) linkedList.get(i17)).f336051h = iL;
                    ((qe1.r) linkedList.get(i17)).f336052i = iL2;
                } else if (LiteAppCenter.FRAMEWORK_TYPE_NONE.equals(str3)) {
                    ((qe1.r) linkedList.get(i17)).f336049f = false;
                    ((qe1.r) linkedList.get(i17)).f336050g = "";
                }
            }
            i17++;
        }
    }
}
