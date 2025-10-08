package a15;

import android.app.Activity;
import android.view.MenuItem;
import com.tencent.mm.R;
import com.tencent.mm.component.api.jumper.UICustomParam;
import com.tencent.mm.plugin.recordvideo.jumper.RecordConfigProvider;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.HashMap;
import java.util.Map;
import tw4.t4;

/* loaded from: classes6.dex */
public final class k0 implements t4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ p35.h f630d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ a1 f631e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ p35.j f632f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Activity f633g;

    public k0(p35.h hVar, a1 a1Var, p35.j jVar, Activity activity) {
        this.f630d = hVar;
        this.f631e = a1Var;
        this.f632f = jVar;
        this.f633g = activity;
    }

    @Override // tw4.t4
    public final void onMMMenuItemSelected(MenuItem menuItem, int i16) {
        String str = this.f630d.f324116k2;
        if (str == null) {
            m2.e(a1.f577r, "image is null", null);
            return;
        }
        int itemId = menuItem.getItemId();
        a1 a1Var = this.f631e;
        if (itemId != 4) {
            if (itemId != 8) {
                return;
            }
            m2.j(a1.f577r, "saveToLocal onClick", null);
            a1Var.getClass();
            n70.b0 b0Var = (n70.b0) bv4.n0.c(n70.b0.class);
            Activity activity = this.f633g;
            ((m70.g) b0Var).ma(activity, new w0(activity, str, a1Var, this.f632f), new x0(activity));
            return;
        }
        m2.j(a1.f577r, "edit onClick", null);
        Activity activity2 = this.f633g;
        a1Var.getClass();
        RecordConfigProvider recordConfigProviderB = RecordConfigProvider.b(str, "");
        UICustomParam uICustomParam = new UICustomParam((go.a) null);
        Map map = uICustomParam.f61692h;
        Boolean bool = Boolean.TRUE;
        HashMap map2 = (HashMap) map;
        map2.put("plugin_filter", bool);
        map2.put("plugin_poi", bool);
        map2.put("plugin_tip", bool);
        map2.put("plugin_menu", bool);
        recordConfigProviderB.f146463o = uICustomParam;
        ri3.e.f346385a.a(recordConfigProviderB);
        gi3.i.f247264a.f(activity2, 4, R.anim.f34723e0, -1, recordConfigProviderB, 1, 2);
    }
}
