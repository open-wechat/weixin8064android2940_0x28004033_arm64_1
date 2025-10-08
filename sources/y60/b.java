package y60;

import androidx.recyclerview.widget.t2;
import bv4.n0;
import com.tencent.mm.pluginsdk.ui.otherway.u;
import ej.m;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.internal.o;
import lq1.v;
import oh5.l;
import ph5.c1;

/* loaded from: classes6.dex */
public final class b {

    /* renamed from: a, reason: collision with root package name */
    public final HashMap f430140a;

    /* renamed from: b, reason: collision with root package name */
    public final Map f430141b;

    /* renamed from: c, reason: collision with root package name */
    public int f430142c;

    /* renamed from: d, reason: collision with root package name */
    public final Set f430143d;

    /* renamed from: e, reason: collision with root package name */
    public WeakReference f430144e;

    /* renamed from: f, reason: collision with root package name */
    public final t2 f430145f;

    public b(HashMap commonReportMap, Map itemMap, u uVar) {
        int i16;
        m mVar;
        o.g(commonReportMap, "commonReportMap");
        o.g(itemMap, "itemMap");
        this.f430140a = commonReportMap;
        this.f430141b = itemMap;
        this.f430143d = new LinkedHashSet();
        this.f430145f = new a(this);
        Boolean boolValueOf = (uVar == null || (mVar = uVar.f180586o) == null) ? null : Boolean.valueOf(mVar.f221733i);
        if (o.b(boolValueOf, Boolean.TRUE)) {
            i16 = 2;
        } else if (o.b(boolValueOf, Boolean.FALSE)) {
            i16 = 1;
        } else {
            if (boolValueOf != null) {
                throw new oh5.j();
            }
            i16 = 0;
        }
        commonReportMap.put("yuanbao_user_state", Integer.valueOf(i16));
    }

    public final void a(u uVar, int i16, String str) {
        boolean z16 = uVar.f180582h;
        HashMap map = this.f430140a;
        if (z16) {
            ((kq1.a) ((v) n0.c(v.class))).yc("view_open_another_app", str, map, 35480);
            return;
        }
        HashMap mapH = c1.h(new l("recent_app_index", Integer.valueOf(i16)), new l("recent_app_name", uVar.a()));
        mapH.putAll(map);
        ((kq1.a) ((v) n0.c(v.class))).yc("view_share_sheet_recent_apps", str, mapH, 35480);
    }
}
