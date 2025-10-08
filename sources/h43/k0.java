package h43;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.r4;
import java.util.ArrayList;
import java.util.concurrent.ExecutionException;
import nt0.n8;
import pp2.f5;
import rg0.j1;

@cv4.b
/* loaded from: classes7.dex */
public class k0 extends bv4.w implements t40.e {

    /* renamed from: d */
    public z f259019d;

    /* renamed from: e */
    public a0 f259020e;

    public static k0 aa() {
        return (k0) bv4.n0.c(k0.class);
    }

    public static z da() {
        j1.b().c();
        if (aa().f259019d == null) {
            aa().f259019d = new z(n8.b().t());
        }
        return aa().f259019d;
    }

    public static a0 fa() throws ExecutionException, InterruptedException {
        if (aa().f259020e == null) {
            aa().f259020e = new a0();
            if (ma()) {
                m2.j("MicroMsg.SubCoreMassSend", "Enable MassSend image migration", null);
                f0.c(false);
            }
        }
        return aa().f259020e;
    }

    public static boolean ma() {
        boolean zEquals = "1".equals(((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).Ia("clicfg_masssend_image_migration_enabled", "0"));
        r4 r4VarG = r4.G();
        String str = "masssend_image_migration_enabled_" + j1.b().h();
        if (zEquals && !r4VarG.getBoolean(str, false)) {
            r4.G().C(str, true);
        }
        return zEquals;
    }

    public void ga(Context activity) {
        fa().getClass();
        Intent intent = new Intent();
        intent.putExtra("BIZ_SCENE", 7);
        ArrayList<Integer> arrayList = new ArrayList<>();
        arrayList.add(5);
        intent.putIntegerArrayListExtra("TAB_LIST", arrayList);
        intent.putExtra("IS_SHOW_MENU_SEARCH", true);
        intent.putExtra("IS_SHOW_MENU_POST", true);
        ((Activity) activity).overridePendingTransition(R.anim.df, R.anim.p);
        ((f5) bv4.n0.c(f5.class)).getClass();
        kotlin.jvm.internal.o.g(activity, "activity");
        ((com.tencent.mm.plugin.finder.assist.j0) bv4.n0.c(com.tencent.mm.plugin.finder.assist.j0.class)).Qb(activity, intent, 10);
    }
}
