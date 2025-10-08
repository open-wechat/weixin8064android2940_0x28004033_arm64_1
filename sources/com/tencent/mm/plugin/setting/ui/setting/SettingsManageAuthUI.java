package com.tencent.mm.plugin.setting.ui.setting;

import android.app.ProgressDialog;
import android.os.Bundle;
import android.view.View;
import android.widget.ListAdapter;
import android.widget.ListView;
import com.tencent.mm.R;
import com.tencent.mm.ui.MMActivity;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import wq4.lg3;
import wq4.ni6;

/* loaded from: classes4.dex */
public class SettingsManageAuthUI extends MMActivity implements com.tencent.mm.modelbase.u0 {

    /* renamed from: e */
    public ListView f151096e;

    /* renamed from: f */
    public View f151097f;

    /* renamed from: g */
    public df f151098g;

    /* renamed from: h */
    public ProgressDialog f151099h;

    /* renamed from: i */
    public final List f151100i = new ArrayList();

    /* renamed from: m */
    public boolean f151101m;

    /* renamed from: n */
    public byte[] f151102n;

    public final void K6() {
        removeAllOptionMenu();
        if (((ArrayList) this.f151100i).isEmpty()) {
            View view = this.f151097f;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(0);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/setting/ui/setting/SettingsManageAuthUI", "refreshOptionMenu", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/setting/ui/setting/SettingsManageAuthUI", "refreshOptionMenu", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            return;
        }
        View view2 = this.f151097f;
        ArrayList arrayList2 = new ArrayList();
        ThreadLocal threadLocal2 = je0.c.f279565a;
        arrayList2.add(8);
        Collections.reverse(arrayList2);
        ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/setting/ui/setting/SettingsManageAuthUI", "refreshOptionMenu", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(view2, "com/tencent/mm/plugin/setting/ui/setting/SettingsManageAuthUI", "refreshOptionMenu", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        if (this.f151101m) {
            addTextOptionMenu(700, getString(R.string.v5), new ye(this));
        } else {
            addTextOptionMenu(700, getString(R.string.w0), new ze(this));
        }
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.cll;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public void initView() {
        this.f151096e = (ListView) findViewById(R.id.a8a);
        this.f151097f = findViewById(R.id.a8_);
        df dfVar = new df(this, null);
        this.f151098g = dfVar;
        this.f151096e.setAdapter((ListAdapter) dfVar);
        this.f151096e.setOnScrollListener(new ve(this));
        this.f151096e.setOnItemClickListener(new we(this));
        K6();
        setMMTitle(R.string.ipn);
        setBackBtn(new xe(this));
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        initView();
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        rg0.j1.d().s(1146, this);
        rg0.j1.d().s(1127, this);
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        rg0.j1.d().a(1146, this);
        rg0.j1.d().a(1127, this);
        rg0.j1.d().g(new lp3.c0(null));
    }

    @Override // com.tencent.mm.hellhoundlib.activities.HellActivity, com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, com.tencent.mm.modelbase.n1 n1Var) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SettingsManageAuthUI", "errType %d, errCode %d, errMsg %s", Integer.valueOf(i16), Integer.valueOf(i17), str);
        ProgressDialog progressDialog = this.f151099h;
        if (progressDialog != null) {
            progressDialog.dismiss();
        }
        if (i16 != 0 || i17 != 0) {
            tw4.e1.S(this, str);
            return;
        }
        int type = n1Var.getType();
        List list = this.f151100i;
        if (type == 1146) {
            lp3.c0 c0Var = (lp3.c0) n1Var;
            this.f151102n = c0Var.K();
            if (!(c0Var.f299082f != null)) {
                ((ArrayList) list).clear();
            }
            lg3 lg3Var = c0Var.f299081e;
            ((ArrayList) list).addAll(lg3Var != null ? lg3Var.f404042e : Collections.emptyList());
            df dfVar = this.f151098g;
            dfVar.f151496d = list;
            dfVar.notifyDataSetChanged();
            K6();
            return;
        }
        if (n1Var.getType() == 1127) {
            String str2 = ((lp3.w) n1Var).f299164e;
            if (com.tencent.mm.sdk.platformtools.x8.K0(str2)) {
                return;
            }
            ArrayList arrayList = (ArrayList) list;
            if (!arrayList.isEmpty()) {
                Iterator it = arrayList.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    } else if (((ni6) it.next()).f405677d.equals(str2)) {
                        it.remove();
                        break;
                    }
                }
            }
            this.f151098g.notifyDataSetChanged();
        }
    }
}
