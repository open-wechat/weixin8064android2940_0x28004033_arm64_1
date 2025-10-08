package com.tencent.mm.plugin.brandservice.ui;

import android.app.ProgressDialog;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import bk1.a0;
import bk1.f0;
import ck1.a2;
import ck1.b2;
import ck1.z1;
import com.tencent.mm.R;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.o;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.protobuf.f;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x3;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.base.preference.CheckBoxPreference;
import com.tencent.mm.ui.base.preference.MMPreference;
import com.tencent.mm.ui.base.preference.Preference;
import com.tencent.mm.ui.base.preference.h0;
import com.tencent.mm.ui.base.preference.r;
import ie0.a;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedList;
import je0.c;
import rg0.j1;
import tw4.e1;
import wq4.b44;
import wq4.z34;

/* loaded from: classes9.dex */
public class ReceiveTemplateMsgMgrUI extends MMPreference implements u0 {

    /* renamed from: i, reason: collision with root package name */
    public static LinkedList f88602i;

    /* renamed from: e, reason: collision with root package name */
    public r f88603e;

    /* renamed from: f, reason: collision with root package name */
    public String f88604f;

    /* renamed from: g, reason: collision with root package name */
    public boolean f88605g = false;

    /* renamed from: h, reason: collision with root package name */
    public ProgressDialog f88606h;

    public final void M6(boolean z16) {
        View viewFindViewById = findViewById(R.id.llp);
        View viewFindViewById2 = findViewById(R.id.llq);
        if (viewFindViewById != null) {
            if (z16) {
                ((TextView) viewFindViewById).setVisibility(0);
                if (viewFindViewById2 != null) {
                    ArrayList arrayList = new ArrayList();
                    ThreadLocal threadLocal = c.f279565a;
                    arrayList.add(8);
                    Collections.reverse(arrayList);
                    a.d(viewFindViewById2, arrayList.toArray(), "com/tencent/mm/plugin/brandservice/ui/ReceiveTemplateMsgMgrUI", "setEmptyTipsVisibility", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    viewFindViewById2.setVisibility(((Integer) arrayList.get(0)).intValue());
                    a.f(viewFindViewById2, "com/tencent/mm/plugin/brandservice/ui/ReceiveTemplateMsgMgrUI", "setEmptyTipsVisibility", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    return;
                }
                return;
            }
            ((TextView) viewFindViewById).setVisibility(8);
            if (viewFindViewById2 != null) {
                ArrayList arrayList2 = new ArrayList();
                ThreadLocal threadLocal2 = c.f279565a;
                arrayList2.add(0);
                Collections.reverse(arrayList2);
                a.d(viewFindViewById2, arrayList2.toArray(), "com/tencent/mm/plugin/brandservice/ui/ReceiveTemplateMsgMgrUI", "setEmptyTipsVisibility", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                viewFindViewById2.setVisibility(((Integer) arrayList2.get(0)).intValue());
                a.f(viewFindViewById2, "com/tencent/mm/plugin/brandservice/ui/ReceiveTemplateMsgMgrUI", "setEmptyTipsVisibility", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
        }
    }

    @Override // com.tencent.mm.ui.base.preference.MMPreference
    public int getHeaderResourceId() {
        return R.layout.cce;
    }

    @Override // com.tencent.mm.ui.base.preference.MMPreference, com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.ccf;
    }

    @Override // com.tencent.mm.ui.base.preference.MMPreference
    public int getResourceId() {
        return R.xml.f50432bg;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public void initView() {
        setMMTitle(R.string.bge);
        this.f88603e = getPreferenceScreen();
        String stringExtra = getIntent().getStringExtra("enterprise_biz_name");
        this.f88604f = stringExtra;
        if (x8.K0(stringExtra)) {
            m2.e("MicroMsg.brandservice.ReceiveTemplateMsgMgrUI", "bizName is null", null);
            finish();
        } else {
            setBackBtn(new z1(this));
            a0 a0Var = new a0(this.f88604f);
            j1.d().g(a0Var);
            this.f88606h = e1.P(this, getString(R.string.f46545yv), getString(R.string.hsf), true, true, new a2(this, a0Var));
        }
    }

    @Override // com.tencent.mm.ui.base.preference.MMPreference, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        j1.d().a(1031, this);
        j1.d().a(i51.c.CTRL_INDEX, this);
        initView();
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        j1.d().s(1031, this);
        j1.d().s(i51.c.CTRL_INDEX, this);
        super.onDestroy();
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onPause() {
        if (this.f88605g) {
            this.f88605g = false;
            j1.d().g(new f0(this.f88604f, f88602i));
        }
        super.onPause();
    }

    @Override // com.tencent.mm.ui.base.preference.MMPreference
    public boolean onPreferenceTreeClick(r rVar, Preference preference) {
        if (f88602i == null) {
            m2.s("MicroMsg.brandservice.ReceiveTemplateMsgMgrUI", "mRecvOptions == null", null);
            return false;
        }
        String str = preference.f186190q;
        if (x8.K0(str)) {
            m2.e("MicroMsg.brandservice.ReceiveTemplateMsgMgrUI", "key is null", null);
            return false;
        }
        Iterator it = f88602i.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            z34 z34Var = (z34) it.next();
            String str2 = z34Var.f415720d;
            if (str2 == null) {
                str2 = "";
            }
            if (str.equals(str2)) {
                this.f88605g = true;
                if (((CheckBoxPreference) preference).V()) {
                    z34Var.f415722f = 0;
                } else {
                    z34Var.f415722f = 1;
                }
            }
        }
        if (this.f88605g) {
            x3.i(new b2(this), 4000L);
        }
        return false;
    }

    @Override // com.tencent.mm.hellhoundlib.activities.HellActivity, com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, n1 n1Var) {
        f fVar;
        if (n1Var == null) {
            m2.e("MicroMsg.brandservice.ReceiveTemplateMsgMgrUI", "onSceneEnd: [%d], [%d], [%s], scene is null", Integer.valueOf(i16), Integer.valueOf(i17), str);
            return;
        }
        m2.j("MicroMsg.brandservice.ReceiveTemplateMsgMgrUI", "onSceneEnd: [%d], [%d], [%s], sceneType[%d]", Integer.valueOf(i16), Integer.valueOf(i17), str, Integer.valueOf(n1Var.getType()));
        if (n1Var.getType() != 1031) {
            if (n1Var.getType() == 1030) {
                if (i16 == 0 && i17 == 0) {
                    return;
                }
                Context context = a3.f181960a;
                co.a.makeText(context, context.getString(R.string.hsd), 0).show();
                return;
            }
            return;
        }
        ProgressDialog progressDialog = this.f88606h;
        if (progressDialog != null && progressDialog.isShowing()) {
            this.f88606h.dismiss();
            this.f88606h = null;
        }
        if (i16 != 0 || i17 != 0) {
            Context context2 = a3.f181960a;
            co.a.makeText(context2, context2.getString(R.string.hsc), 1).show();
            M6(true);
            return;
        }
        o oVar = ((a0) n1Var).f16589e;
        LinkedList linkedList = ((oVar == null || (fVar = oVar.f66621b.f66604a) == null) ? null : (b44) fVar).f395302d;
        f88602i = linkedList;
        ((h0) this.f88603e).t();
        if (linkedList == null || linkedList.size() <= 0) {
            m2.e("MicroMsg.brandservice.ReceiveTemplateMsgMgrUI", "recvOption is empty", null);
            M6(true);
            return;
        }
        M6(false);
        linkedList.size();
        Iterator it = linkedList.iterator();
        while (it.hasNext()) {
            z34 z34Var = (z34) it.next();
            CheckBoxPreference checkBoxPreference = new CheckBoxPreference(this);
            checkBoxPreference.f186195v = false;
            checkBoxPreference.J(z34Var.f415720d);
            checkBoxPreference.S(z34Var.f415721e);
            checkBoxPreference.K = z34Var.f415722f == 0;
            ((h0) this.f88603e).d(checkBoxPreference, -1);
        }
        ((h0) this.f88603e).notifyDataSetChanged();
    }
}
