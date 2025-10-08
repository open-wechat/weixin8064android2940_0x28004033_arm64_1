package com.tencent.mm.plugin.surface.test;

import android.os.Bundle;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.plugin.appbrand.jsapi.j0;
import com.tencent.mm.plugin.appbrand.jsapi.ua;
import com.tencent.mm.plugin.appbrand.service.h4;
import com.tencent.mm.ui.MMActivity;
import d34.d;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import kotlin.Metadata;
import oh5.h;
import oh5.l;
import org.json.JSONException;
import ph5.c0;
import ph5.c1;
import ph5.d0;
import pk0.f0;
import q34.a;
import q34.b;
import xr.k;
import yr.n3;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/plugin/surface/test/TestUI;", "Lcom/tencent/mm/ui/MMActivity;", "<init>", "()V", "plugin-surface-app_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes7.dex */
public final class TestUI extends MMActivity {

    /* renamed from: e, reason: collision with root package name */
    public final LinkedList f162545e;

    static {
        ((k) ((n3) n0.c(n3.class))).getClass();
        List<j0> listI = c0.i(new d(), new ua(), ((h4) n0.c(h4.class)).Ab(251));
        ArrayList arrayList = new ArrayList(d0.q(listI, 10));
        for (j0 j0Var : listI) {
            arrayList.add(new l(j0Var.k(), j0Var));
        }
        c1.r(c1.o(arrayList));
    }

    public TestUI() {
        h.a(new a(this));
        this.f162545e = new LinkedList();
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.cxg;
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setMMTitle("Surface Canvas Test");
        setBackBtn(new b(this));
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        Iterator it = this.f162545e.iterator();
        while (it.hasNext()) {
            ((f0) it.next()).e();
        }
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() throws JSONException {
        super.onResume();
        Iterator it = this.f162545e.iterator();
        while (it.hasNext()) {
            ((f0) it.next()).i();
        }
    }
}
