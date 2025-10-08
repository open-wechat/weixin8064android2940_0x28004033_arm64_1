package com.tencent.mm.plugin.ipcall.ui;

import android.app.ProgressDialog;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ListAdapter;
import android.widget.ListView;
import com.tencent.mm.R;
import com.tencent.mm.ui.MMActivity;
import java.util.ArrayList;
import java.util.Collections;
import nt0.n8;
import wq4.wh3;

/* loaded from: classes.dex */
public class IPCallMyGiftCardUI extends MMActivity implements com.tencent.mm.modelbase.u0 {

    /* renamed from: e */
    public v2 f134166e;

    /* renamed from: f */
    public ListView f134167f;

    /* renamed from: g */
    public View f134168g;

    /* renamed from: h */
    public ProgressDialog f134169h;

    /* renamed from: i */
    public yy2.d f134170i;

    @Override // com.tencent.mm.ui.MMActivity
    public int getForceOrientation() {
        return 1;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.bm3;
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i16, int i17, Intent intent) {
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        n8.e().a(288, this);
        setMMTitle(R.string.g5i);
        setBackBtn(new r2(this));
        addTextOptionMenu(0, getContext().getString(R.string.g5g), new s2(this));
        this.f134168g = findViewById(R.id.hgs);
        this.f134167f = (ListView) findViewById(R.id.hgt);
        v2 v2Var = new v2(this);
        this.f134166e = v2Var;
        this.f134167f.setAdapter((ListAdapter) v2Var);
        this.f134169h = tw4.e1.P(getContext(), getString(R.string.yv), getString(R.string.g3z), true, true, new t2(this));
        this.f134170i = new yy2.d();
        n8.e().g(this.f134170i);
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        n8.e().s(288, this);
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() {
        super.onResume();
    }

    @Override // com.tencent.mm.hellhoundlib.activities.HellActivity, com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, com.tencent.mm.modelbase.n1 n1Var) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.IPCallMyGiftCardUI", "onSceneEnd>errCode:%d,onSceneEnd>errMsg:%s", Integer.valueOf(i17), str);
        if (n1Var instanceof yy2.d) {
            if (i16 != 0 || i17 != 0) {
                ProgressDialog progressDialog = this.f134169h;
                if (progressDialog != null && progressDialog.isShowing()) {
                    this.f134169h.dismiss();
                }
                View view = this.f134168g;
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(0);
                Collections.reverse(arrayList);
                ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/ipcall/ui/IPCallMyGiftCardUI", "onSceneEnd", "(IILjava/lang/String;Lcom/tencent/mm/modelbase/NetSceneBase;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view.setVisibility(((Integer) arrayList.get(0)).intValue());
                ie0.a.f(view, "com/tencent/mm/plugin/ipcall/ui/IPCallMyGiftCardUI", "onSceneEnd", "(IILjava/lang/String;Lcom/tencent/mm/modelbase/NetSceneBase;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                co.a.makeText(getContext(), getString(R.string.g3w), 0).show();
                return;
            }
            wh3 wh3Var = ((yy2.d) n1Var).f440537e;
            ProgressDialog progressDialog2 = this.f134169h;
            if (progressDialog2 != null && progressDialog2.isShowing()) {
                this.f134169h.dismiss();
            }
            v2 v2Var = this.f134166e;
            v2Var.f134566d = wh3Var.f413387e;
            v2Var.notifyDataSetChanged();
            if (wh3Var.f413387e.size() == 0) {
                View view2 = this.f134168g;
                ArrayList arrayList2 = new ArrayList();
                ThreadLocal threadLocal2 = je0.c.f279565a;
                arrayList2.add(0);
                Collections.reverse(arrayList2);
                ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/ipcall/ui/IPCallMyGiftCardUI", "refreshView", "(Lcom/tencent/mm/protocal/protobuf/GetWCOGiftCardListResponse;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
                ie0.a.f(view2, "com/tencent/mm/plugin/ipcall/ui/IPCallMyGiftCardUI", "refreshView", "(Lcom/tencent/mm/protocal/protobuf/GetWCOGiftCardListResponse;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
        }
    }
}
