package r94;

import android.content.Context;
import com.tencent.mm.plugin.finder.extension.reddot.ra;
import com.tencent.mm.sdk.platformtools.a3;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.o;
import v94.p;
import wq4.kr2;

/* loaded from: classes9.dex */
public final class b {

    /* renamed from: a, reason: collision with root package name */
    public int f343646a;

    /* renamed from: b, reason: collision with root package name */
    public ra f343647b;

    /* renamed from: c, reason: collision with root package name */
    public kr2 f343648c;

    /* renamed from: d, reason: collision with root package name */
    public ra f343649d;

    /* renamed from: e, reason: collision with root package name */
    public int f343650e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f343651f;

    public final Map a() {
        ra raVar = this.f343647b;
        kr2 kr2Var = this.f343648c;
        if (raVar == null || kr2Var == null) {
            return null;
        }
        p pVar = p.f380460a;
        HashMap map = new HashMap();
        Context context = a3.f181960a;
        o.f(context, "getContext(...)");
        map.put("my_finder_username", np2.c.e(context));
        pVar.a(map, raVar);
        map.put("show_path", kr2Var.f403377i);
        map.put("show_type", Integer.valueOf(kr2Var.f403372d));
        map.put("show_parent_path", kr2Var.f403378m);
        return map;
    }

    public final Map b() {
        ra raVar = this.f343649d;
        int i16 = this.f343650e;
        if (raVar == null || i16 <= 0) {
            return null;
        }
        p pVar = p.f380460a;
        HashMap map = new HashMap();
        Context context = a3.f181960a;
        o.f(context, "getContext(...)");
        map.put("my_finder_username", np2.c.e(context));
        pVar.a(map, raVar);
        map.put("message_num", Integer.valueOf(i16));
        return map;
    }

    public String toString() {
        StringBuilder sb6 = new StringBuilder("{category:");
        sb6.append(this.f343646a);
        sb6.append(" isBubbleShowInTab:");
        sb6.append(this.f343651f);
        sb6.append(" hasContentRedDot:");
        sb6.append((this.f343647b == null || this.f343648c == null) ? false : true);
        sb6.append(" hasNumRedDot:");
        sb6.append(this.f343649d != null && this.f343650e > 0);
        sb6.append(" contentRedDot:");
        sb6.append(a());
        sb6.append(" numRedDot:");
        sb6.append(b());
        sb6.append('}');
        return sb6.toString();
    }
}
