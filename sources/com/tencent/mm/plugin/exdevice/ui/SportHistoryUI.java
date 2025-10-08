package com.tencent.mm.plugin.exdevice.ui;

import android.os.Bundle;
import android.util.DisplayMetrics;
import android.view.Display;
import android.view.View;
import android.view.WindowManager;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.tencent.mm.R;
import com.tencent.mm.plugin.secdata.ui.MMSecDataActivity;
import com.tencent.mm.view.recyclerview.WxRecyclerAdapter;
import com.tencent.mm.view.recyclerview.WxRecyclerView;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedList;
import kotlin.Metadata;
import wq4.c06;
import wq4.n70;
import wq4.ue3;
import wq4.ve3;

@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u00012\u00020\u0002:\u0002\u0005\u0006B\u0007\u00a2\u0006\u0004\b\u0003\u0010\u0004\u00a8\u0006\u0007"}, d2 = {"Lcom/tencent/mm/plugin/exdevice/ui/SportHistoryUI;", "Lcom/tencent/mm/plugin/secdata/ui/MMSecDataActivity;", "Lcom/tencent/mm/modelbase/u0;", "<init>", "()V", "com/tencent/mm/plugin/exdevice/ui/f7", "com/tencent/mm/plugin/exdevice/ui/n7", "feature-exdevice_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes7.dex */
public final class SportHistoryUI extends MMSecDataActivity implements com.tencent.mm.modelbase.u0 {

    /* renamed from: e, reason: collision with root package name */
    public WxRecyclerView f93843e;

    /* renamed from: f, reason: collision with root package name */
    public tv1.m f93844f;

    /* renamed from: g, reason: collision with root package name */
    public final ArrayList f93845g = new ArrayList();

    /* renamed from: h, reason: collision with root package name */
    public String f93846h = "";

    public static final LinkedList L6(SportHistoryUI sportHistoryUI, n70 n70Var) {
        boolean z16;
        sportHistoryUI.getClass();
        LinkedList linkedList = new LinkedList();
        LinkedList sportrecord = n70Var.f405446f;
        kotlin.jvm.internal.o.f(sportrecord, "sportrecord");
        Iterator it = sportrecord.iterator();
        LinkedList linkedList2 = null;
        String str = null;
        String str2 = null;
        LinkedList linkedList3 = null;
        boolean z17 = false;
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            c06 c06Var = (c06) it.next();
            int i16 = c06Var.f396044o;
            if (i16 == 0) {
                if (str == null || !kotlin.jvm.internal.o.b(str, c06Var.f396036d)) {
                    if (linkedList2 != null && (linkedList2.isEmpty() ^ true)) {
                        if (linkedList2 != null) {
                            linkedList.add(linkedList2);
                        }
                        linkedList2 = new LinkedList();
                    }
                    if (linkedList3 != null && (linkedList3.isEmpty() ^ true)) {
                        kotlin.jvm.internal.o.d(linkedList3);
                        linkedList.add(linkedList3);
                    }
                    linkedList3 = new LinkedList();
                    str = c06Var.f396036d;
                }
                if (linkedList3 != null) {
                    linkedList3.add(c06Var);
                }
                if (kotlin.jvm.internal.o.b(c06Var.f396036d, "21f9d636b41b25be")) {
                    z17 = true;
                }
            } else if (i16 == 1) {
                if (str2 == null || !kotlin.jvm.internal.o.b(str2, c06Var.f396037e)) {
                    if (linkedList3 != null && (linkedList3.isEmpty() ^ true)) {
                        if (linkedList3 != null) {
                            linkedList.add(linkedList3);
                        }
                        linkedList3 = new LinkedList();
                    }
                    if (linkedList2 != null && (linkedList2.isEmpty() ^ true)) {
                        kotlin.jvm.internal.o.d(linkedList2);
                        linkedList.add(linkedList2);
                    }
                    linkedList2 = new LinkedList();
                    str2 = c06Var.f396037e;
                }
                if (linkedList2 != null) {
                    linkedList2.add(c06Var);
                }
            }
        }
        if (linkedList2 != null && (linkedList2.isEmpty() ^ true)) {
            kotlin.jvm.internal.o.d(linkedList2);
            linkedList.add(linkedList2);
        }
        if (linkedList3 != null && (linkedList3.isEmpty() ^ true)) {
            kotlin.jvm.internal.o.d(linkedList3);
            linkedList.add(linkedList3);
        }
        LinkedList linkedList4 = new LinkedList();
        if (!z17) {
            LinkedList linkedList5 = n70Var.f405450m;
            if (linkedList5 != null && !linkedList5.isEmpty()) {
                z16 = false;
            }
            if (!z16) {
                c06 c06Var2 = new c06();
                c06Var2.f396036d = "21f9d636b41b25be";
                c06Var2.f396044o = 0;
                c06Var2.f396039g = null;
                linkedList4.add(c06Var2);
                linkedList.add(linkedList4);
            }
        }
        return linkedList;
    }

    public static final void M6(SportHistoryUI sportHistoryUI, TextView textView, float f16) {
        AppCompatActivity context = sportHistoryUI.getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        Object systemService = context.getSystemService("window");
        kotlin.jvm.internal.o.e(systemService, "null cannot be cast to non-null type android.view.WindowManager");
        DisplayMetrics displayMetrics = new DisplayMetrics();
        Display defaultDisplay = ((WindowManager) systemService).getDefaultDisplay();
        if (defaultDisplay != null) {
            defaultDisplay.getMetrics(displayMetrics);
        }
        textView.setTextSize(1, (f16 * displayMetrics.density) / context.getResources().getDisplayMetrics().density);
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.cvd;
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setMMTitle(R.string.c56);
        setBackBtn(new o7(this));
        WxRecyclerView wxRecyclerView = (WxRecyclerView) findViewById(R.id.lqa);
        this.f93843e = wxRecyclerView;
        if (wxRecyclerView != null) {
            wxRecyclerView.setLayoutManager(new LinearLayoutManager(this, 1, false));
        }
        WxRecyclerView wxRecyclerView2 = this.f93843e;
        if (wxRecyclerView2 != null) {
            wxRecyclerView2.setAdapter(new WxRecyclerAdapter(new c75.s() { // from class: com.tencent.mm.plugin.exdevice.ui.SportHistoryUI$buildItemConverts$1
                @Override // c75.s
                public c75.r getItemConvert(int type) {
                    return new n7(this.this$0);
                }
            }, this.f93845g, false));
        }
        WxRecyclerView wxRecyclerView3 = this.f93843e;
        if (wxRecyclerView3 != null) {
            wxRecyclerView3.N(new p7(this));
        }
        WxRecyclerView wxRecyclerView4 = this.f93843e;
        if (wxRecyclerView4 != null) {
            s65.a1.g(wxRecyclerView4, new q7(this));
        }
        rg0.j1.d().a(4835, this);
        ue3 ue3Var = new ue3();
        String stringExtra = getIntent().getStringExtra(gl.d4.COL_USERNAME);
        if (stringExtra == null) {
            stringExtra = "";
        }
        this.f93846h = stringExtra;
        ue3Var.f411563d = stringExtra;
        this.f93844f = new tv1.m(ue3Var);
        rg0.j1.d().g(this.f93844f);
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        tv1.m mVar = this.f93844f;
        if (mVar != null) {
            rg0.j1.d().d(mVar);
        }
        rg0.j1.d().s(4835, this);
        super.onDestroy();
    }

    @Override // com.tencent.mm.hellhoundlib.activities.HellActivity, com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, com.tencent.mm.modelbase.n1 n1Var) {
        androidx.recyclerview.widget.c2 adapter;
        ve3 ve3Var;
        LinkedList linkedList;
        if (i16 == 0 && i17 == 0) {
            tv1.m mVar = this.f93844f;
            if (mVar != null && (ve3Var = mVar.f367200f) != null && (linkedList = ve3Var.f412452d) != null) {
                int i18 = 0;
                for (Object obj : linkedList) {
                    int i19 = i18 + 1;
                    if (i18 < 0) {
                        ph5.c0.p();
                        throw null;
                    }
                    n70 n70Var = (n70) obj;
                    ArrayList arrayList = this.f93845g;
                    kotlin.jvm.internal.o.d(n70Var);
                    arrayList.add(new f7(this, i18, n70Var));
                    i18 = i19;
                }
            }
            WxRecyclerView wxRecyclerView = this.f93843e;
            if (wxRecyclerView != null && (adapter = wxRecyclerView.getAdapter()) != null) {
                adapter.notifyDataSetChanged();
            }
        }
        View viewFindViewById = findViewById(R.id.ilt);
        ArrayList arrayList2 = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList2.add(8);
        Collections.reverse(arrayList2);
        ie0.a.d(viewFindViewById, arrayList2.toArray(), "com/tencent/mm/plugin/exdevice/ui/SportHistoryUI", "onSceneEnd", "(IILjava/lang/String;Lcom/tencent/mm/modelbase/NetSceneBase;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewFindViewById.setVisibility(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/exdevice/ui/SportHistoryUI", "onSceneEnd", "(IILjava/lang/String;Lcom/tencent/mm/modelbase/NetSceneBase;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        this.f93844f = null;
    }
}
