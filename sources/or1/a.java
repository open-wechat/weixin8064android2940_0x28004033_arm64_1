package or1;

import iw1.d0;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import oy1.e;
import ym5.l;

/* loaded from: classes12.dex */
public class a {

    /* renamed from: r, reason: collision with root package name */
    public static int f321469r;

    /* renamed from: s, reason: collision with root package name */
    public static List f321470s;

    /* renamed from: a, reason: collision with root package name */
    public final int f321471a;

    /* renamed from: b, reason: collision with root package name */
    public final String f321472b;

    /* renamed from: c, reason: collision with root package name */
    public final String f321473c;

    /* renamed from: d, reason: collision with root package name */
    public final String f321474d;

    /* renamed from: e, reason: collision with root package name */
    public final boolean f321475e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f321476f;

    /* renamed from: g, reason: collision with root package name */
    public final boolean f321477g;

    /* renamed from: h, reason: collision with root package name */
    public final boolean f321478h;

    /* renamed from: i, reason: collision with root package name */
    public boolean f321479i;

    /* renamed from: k, reason: collision with root package name */
    public final String f321481k;

    /* renamed from: l, reason: collision with root package name */
    public int f321482l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f321483m;

    /* renamed from: n, reason: collision with root package name */
    public boolean f321484n;

    /* renamed from: q, reason: collision with root package name */
    public final int f321487q;

    /* renamed from: j, reason: collision with root package name */
    public int f321480j = -1;

    /* renamed from: o, reason: collision with root package name */
    public String f321485o = "";

    /* renamed from: p, reason: collision with root package name */
    public String f321486p = "";

    /* JADX WARN: Removed duplicated region for block: B:40:0x00fa  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public a(java.lang.String r8) throws android.content.pm.PackageManager.NameNotFoundException {
        /*
            Method dump skipped, instructions count: 374
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: or1.a.<init>(java.lang.Object):void");
    }

    public String a() {
        return this.f321484n ? "mutil_task" : !l.e(this.f321485o) ? this.f321485o : "";
    }

    public String b() {
        return this.f321484n ? "mutil_task" : !l.e(this.f321486p) ? this.f321486p : "";
    }

    public final boolean c(String str) {
        if (l.e(str)) {
            return false;
        }
        if (f321470s == null) {
            f321470s = new ArrayList(4);
            String strFa = e.Hb().Fa(d0.clicfg_data_report_4tab_page_config, "MainUI|MvvmAddressUIFragment|FindMoreFriendsUI|MoreTabUI", true);
            if (!l.e(strFa)) {
                for (String str2 : strFa.split("\\|")) {
                    if (!((ArrayList) f321470s).contains(str2)) {
                        ((ArrayList) f321470s).add(str2);
                    }
                }
            }
        }
        Iterator it = ((ArrayList) f321470s).iterator();
        while (it.hasNext()) {
            if (l.c(str, (String) it.next())) {
                return true;
            }
        }
        return false;
    }

    public boolean d(a aVar) {
        return aVar != null && l.c(aVar.f321473c, this.f321473c) && l.c(aVar.f321474d, this.f321474d) && aVar.f321471a == this.f321471a;
    }

    public String toString() {
        return "SubstitutePage{pageHash=" + this.f321471a + ", simplePageName='" + this.f321473c + "', canonicalPageName='" + this.f321474d + "', stackDeep='" + this.f321480j + "', isSubPage=" + this.f321476f + "', isParentPage=" + this.f321475e + "', isFlutterPage=" + this.f321479i + "', isSubPage=" + this.f321476f + "', is4TabOfLauncherUI=" + this.f321477g + "', title=" + this.f321481k + "', taskId=" + this.f321482l + "', isBackground=" + this.f321483m + "', isMutilTask=" + this.f321484n + "', origEnterMethod=" + this.f321486p + "', currEnterMethod=" + this.f321485o + "', isChattingUIFragment=" + this.f321478h + '}';
    }

    public a(int i16, String str, String str2) {
        this.f321471a = i16;
        this.f321473c = str;
        this.f321472b = str + "_" + i16;
        this.f321474d = str2;
        boolean zC = c(str);
        this.f321477g = zC;
        boolean zC2 = l.c(str2, "com.tencent.mm.ui.chatting.ChattingUIFragment");
        this.f321478h = zC2;
        this.f321476f = (!l.c(str2, "androidx.fragment.app.Fragment") || zC2 || zC) ? false : true;
        this.f321475e = l.c(str2, "androidx.fragment.app.FragmentActivity");
        this.f321479i = l.c(str, "MMFlutterViewActivity");
    }
}
