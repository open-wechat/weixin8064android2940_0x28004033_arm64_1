package q22;

import android.content.Context;
import android.content.Intent;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.MMFragmentActivity;
import d05.z;
import java.util.Arrays;
import kotlin.jvm.internal.o;
import oq4.l;
import pp2.l8;
import tq4.nf;
import wq4.a72;
import wq4.kw5;

/* loaded from: classes2.dex */
public final class d {

    /* renamed from: a, reason: collision with root package name */
    public static final d f332549a = new d();

    public final void a(Context context, a72 location, boolean z16, int i16) {
        o.g(context, "context");
        o.g(location, "location");
        if (!x8.K0(location.getString(5))) {
            String MM_NEAR_LIFE_URI = nf.f366638a;
            o.f(MM_NEAR_LIFE_URI, "MM_NEAR_LIFE_URI");
            String str = String.format(MM_NEAR_LIFE_URI, Arrays.copyOf(new Object[]{location.getString(5)}, 1));
            o.f(str, "format(...)");
            Intent intent = new Intent();
            intent.putExtra("rawUrl", str);
            l.j(context, "webview", ".ui.tools.WebViewUI", intent, null);
            return;
        }
        Intent intent2 = new Intent();
        intent2.putExtra("map_view_type", 7);
        intent2.putExtra("kwebmap_slat", Double.valueOf(location.getFloat(1)));
        intent2.putExtra("kwebmap_lng", Double.valueOf(location.getFloat(0)));
        intent2.putExtra("kwebmap_scale", i16);
        String string = location.getString(3);
        if (x8.K0(string)) {
            string = location.getString(2);
        }
        intent2.putExtra("kPoiName", string);
        intent2.putExtra("Kwebmap_locaion", location.getString(4));
        intent2.putExtra("kShowshare", z16);
        l.j(context, oa.b.LOCATION, ".ui.RedirectUI", intent2, null);
    }

    public final void b(Context context, kw5 location, boolean z16, boolean z17, int i16) {
        o.g(context, "context");
        o.g(location, "location");
        a72 a72Var = new a72();
        a72Var.set(0, Float.valueOf(location.getFloat(0)));
        a72Var.set(1, Float.valueOf(location.getFloat(1)));
        a72Var.set(2, location.getString(2));
        a72Var.set(3, location.getString(3));
        a72Var.set(4, location.getString(4));
        a72Var.set(5, z16 ? "" : location.getString(5));
        a72Var.set(6, Integer.valueOf(location.getInteger(6)));
        a72Var.set(9, location.getString(15));
        a(context, a72Var, z17, i16);
    }

    public final void c(Context context, Intent intent, int i16, kw5 location, boolean z16, int i17, boolean z17, boolean z18) {
        o.g(context, "context");
        o.g(location, "location");
        if (intent == null) {
            intent = new Intent();
        }
        intent.putExtra("map_view_type", i16);
        intent.putExtra("kwebmap_slat", location.getFloat(1));
        intent.putExtra("kwebmap_lng", location.getFloat(0));
        intent.putExtra("kPoiid", location.getString(5));
        intent.putExtra("KIsFromPoiList", location.getBoolean(16));
        if (z18) {
            intent.putExtra("key_enable_flutter_poi", z18);
        }
        String string = location.getString(3);
        if (x8.K0(string)) {
            string = location.getString(2);
            if (x8.K0(location.getString(4))) {
                i17 = 9;
            }
        }
        intent.putExtra("kPoiName", string);
        intent.putExtra("Kwebmap_locaion", location.getString(4));
        intent.putExtra("kwebmap_scale", i17);
        intent.putExtra("kShowshare", z16);
        intent.putExtra("key_drawer_allow_no_poiid", true);
        intent.putExtra("key_drawer_expend", z17);
        if (intent.getSerializableExtra("key_from_type") == null) {
            intent.putExtra("key_from_type", l8.f329502f);
        }
        jz jzVar = context instanceof MMFragmentActivity ? (jz) z.f207384a.a((AppCompatActivity) context).a(jz.class) : null;
        String string2 = jzVar != null ? jzVar.J3().getString(1) : null;
        if (!x8.K0(string2)) {
            intent.putExtra("key_context_id", string2);
        }
        l.j(context, oa.b.LOCATION, ".ui.RedirectUI", intent, null);
    }
}
