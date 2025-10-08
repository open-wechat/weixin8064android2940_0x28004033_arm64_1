package com.tencent.mm.plugin.clean.ui.fileindexui;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.appbrand.appstorage.l0;
import com.tencent.mm.ui.vas.VASActivity;
import ie0.a;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Set;
import je0.c;
import ko1.g1;
import ko1.k1;
import ko1.l1;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import ph5.c0;
import ph5.r0;
import ph5.z;
import rd5.t0;
import rg0.a2;
import vl1.x;

@a2
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0006"}, d2 = {"Lcom/tencent/mm/plugin/clean/ui/fileindexui/CleanCacheSubListUI;", "Lcom/tencent/mm/ui/vas/VASActivity;", "<init>", "()V", "ko1/g1", "ko1/h1", "app_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes8.dex */
public final class CleanCacheSubListUI extends VASActivity {

    /* renamed from: e, reason: collision with root package name */
    public RecyclerView f90291e;

    /* renamed from: f, reason: collision with root package name */
    public g1 f90292f;

    /* renamed from: g, reason: collision with root package name */
    public View f90293g;

    /* renamed from: h, reason: collision with root package name */
    public boolean f90294h;

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void finish() {
        boolean z16;
        ArrayList arrayList;
        if (this.f90294h) {
            g1 g1Var = this.f90292f;
            if (g1Var == null) {
                o.o("adapter");
                throw null;
            }
            boolean[] zArr = g1Var.f292014e;
            int length = zArr.length;
            int i16 = 0;
            while (true) {
                if (i16 >= length) {
                    z16 = true;
                    break;
                } else {
                    if (!zArr[i16]) {
                        z16 = false;
                        break;
                    }
                    i16++;
                }
            }
            g1 g1Var2 = this.f90292f;
            if (g1Var2 == null) {
                o.o("adapter");
                throw null;
            }
            int i17 = 0;
            long j16 = 0;
            for (Object obj : g1Var2.f292013d) {
                int i18 = i17 + 1;
                if (i17 < 0) {
                    c0.p();
                    throw null;
                }
                l0 l0Var = (l0) obj;
                if (g1Var2.f292014e[i17]) {
                    j16 += l0Var.f71857d;
                }
                i17 = i18;
            }
            if (z16) {
                arrayList = null;
            } else {
                g1 g1Var3 = this.f90292f;
                if (g1Var3 == null) {
                    o.o("adapter");
                    throw null;
                }
                arrayList = new ArrayList();
                int i19 = 0;
                for (Object obj2 : g1Var3.f292013d) {
                    int i26 = i19 + 1;
                    if (i19 < 0) {
                        c0.p();
                        throw null;
                    }
                    l0 l0Var2 = (l0) obj2;
                    if (g1Var3.f292014e[i19]) {
                        arrayList.add(l0Var2.f71854a);
                    }
                    i19 = i26;
                }
            }
            g1 g1Var4 = this.f90292f;
            if (g1Var4 == null) {
                o.o("adapter");
                throw null;
            }
            int i27 = 0;
            long j17 = 0;
            for (Object obj3 : g1Var4.f292013d) {
                int i28 = i27 + 1;
                if (i27 < 0) {
                    c0.p();
                    throw null;
                }
                l0 l0Var3 = (l0) obj3;
                if (g1Var4.f292014e[i27]) {
                    if (l0Var3.f71854a.length() > 0) {
                        j17 += l0Var3.f71857d;
                    }
                }
                i27 = i28;
            }
            setResult(-1, new Intent().putExtra("checked", z16).putExtra("checkedSize", j16).putExtra("appIds", arrayList != null ? (String[]) arrayList.toArray(new String[0]) : null).putExtra("appSize", j17));
            Long[] lArr = new Long[2];
            lArr[0] = Long.valueOf(j16);
            lArr[1] = Long.valueOf(arrayList != null ? arrayList.size() : 0L);
            x.q(33, 0L, lArr);
        }
        super.finish();
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.e0m;
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setMMTitle(R.string.n78);
        setBackBtn(new l1(this));
        View viewFindViewById = findViewById(R.id.i3p);
        o.f(viewFindViewById, "findViewById(...)");
        this.f90291e = (RecyclerView) viewFindViewById;
        g1 g1Var = new g1(this);
        this.f90292f = g1Var;
        RecyclerView recyclerView = this.f90291e;
        if (recyclerView == null) {
            o.o("listView");
            throw null;
        }
        recyclerView.setAdapter(g1Var);
        View viewFindViewById2 = findViewById(R.id.iml);
        o.f(viewFindViewById2, "findViewById(...)");
        this.f90293g = viewFindViewById2;
        Intent intent = getIntent();
        long longExtra = intent.getLongExtra("size", 0L);
        boolean booleanExtra = intent.getBooleanExtra("checked", true);
        String[] stringArrayExtra = intent.getStringArrayExtra("appIds");
        Set setY0 = stringArrayExtra != null ? z.y0(stringArrayExtra) : r0.f327433d;
        RecyclerView recyclerView2 = this.f90291e;
        if (recyclerView2 == null) {
            o.o("listView");
            throw null;
        }
        recyclerView2.setVisibility(8);
        View view = this.f90293g;
        if (view == null) {
            o.o("loadingView");
            throw null;
        }
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = c.f279565a;
        arrayList.add(0);
        Collections.reverse(arrayList);
        a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/clean/ui/fileindexui/CleanCacheSubListUI", "loadAppBrandList", "(JZLjava/util/Set;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        a.f(view, "com/tencent/mm/plugin/clean/ui/fileindexui/CleanCacheSubListUI", "loadAppBrandList", "(JZLjava/util/Set;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        String string = getString(R.string.b7m);
        o.f(string, "getString(...)");
        ((t0) t0.f344539d).a(new k1(longExtra, booleanExtra, setY0, string, this));
    }
}
