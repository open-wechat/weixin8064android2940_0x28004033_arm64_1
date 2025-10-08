package mx3;

import android.content.Context;
import android.view.ViewGroup;
import com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.a2;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.plugin.sns.ui.sa;
import com.tencent.mm.sdk.platformtools.c4;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.Collection;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;

/* loaded from: classes4.dex */
public class m1 {

    /* renamed from: a */
    public List f307598a;

    /* renamed from: b */
    public final Context f307599b;

    /* renamed from: c */
    public final ViewGroup f307600c;

    /* renamed from: d */
    public LinkedHashMap f307601d;

    public m1(List list, Context context, int i16, ViewGroup viewGroup) {
        this.f307598a = list;
        this.f307599b = context;
        this.f307600c = viewGroup;
    }

    public Collection a() {
        SnsMethodCalculate.markStartTimeMs("getAllComp", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.CompRenderer");
        LinkedHashMap linkedHashMap = this.f307601d;
        Collection collectionValues = linkedHashMap == null ? Collections.EMPTY_LIST : linkedHashMap.values();
        SnsMethodCalculate.markEndTimeMs("getAllComp", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.CompRenderer");
        return collectionValues;
    }

    public void b() {
        SnsMethodCalculate.markStartTimeMs("layout", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.CompRenderer");
        List list = this.f307598a;
        if (list == null || list.isEmpty()) {
            SnsMethodCalculate.markEndTimeMs("layout", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.CompRenderer");
            return;
        }
        if (this.f307601d == null) {
            this.f307601d = new LinkedHashMap();
        }
        for (int i16 = 0; i16 < this.f307598a.size(); i16++) {
            nx3.d0 d0Var = (nx3.d0) this.f307598a.get(i16);
            a2 a2VarA = (a2) this.f307601d.get(d0Var.f315124d);
            ViewGroup viewGroup = this.f307600c;
            if (a2VarA != null) {
                a2VarA.E(d0Var);
            } else {
                a2VarA = sa.a(this.f307599b, d0Var, viewGroup, 0);
                this.f307601d.put(d0Var.f315124d, a2VarA);
            }
            try {
                if (viewGroup != a2VarA.v().getParent()) {
                    if (viewGroup.getChildCount() > i16) {
                        viewGroup.addView(a2VarA.v(), i16);
                        a2VarA.f();
                    } else {
                        viewGroup.addView(a2VarA.v());
                        a2VarA.f();
                    }
                }
            } catch (Exception e16) {
                String str = d0Var.f315124d;
                boolean z16 = x8.f182599a;
                m2.e("CompRenderer", "component may have same id %s,%s", str, c4.c(e16));
            }
        }
        SnsMethodCalculate.markEndTimeMs("layout", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.CompRenderer");
    }

    public void c(List list) {
        SnsMethodCalculate.markStartTimeMs("notify", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.CompRenderer");
        if (list != null && !list.equals(this.f307598a)) {
            this.f307598a = list;
            b();
        }
        SnsMethodCalculate.markEndTimeMs("notify", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.CompRenderer");
    }

    public void d(a2 a2Var) {
        SnsMethodCalculate.markStartTimeMs("removeView", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.CompRenderer");
        try {
            this.f307601d.remove(a2Var.x());
            this.f307600c.removeView(a2Var.o());
        } catch (Throwable th6) {
            m2.e("CompRenderer", "removeView, exp" + th6.toString(), null);
        }
        SnsMethodCalculate.markEndTimeMs("removeView", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.CompRenderer");
    }
}
