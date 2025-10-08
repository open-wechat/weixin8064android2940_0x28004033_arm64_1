package com.tencent.mm.plugin.luckymoney.ui;

import android.content.Intent;
import android.os.Bundle;
import android.view.KeyEvent;
import com.tencent.mm.R;
import com.tencent.mm.ui.MMActivity;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;

/* loaded from: classes10.dex */
public abstract class LuckyMoneyBaseUI extends MMActivity implements w95.f, com.tencent.mm.wallet_core.model.s {

    /* renamed from: e */
    public com.tencent.mm.plugin.luckymoney.model.e4 f137284e = null;

    /* renamed from: f */
    public boolean f137285f = true;

    /* renamed from: g */
    public final LinkedList f137286g = new LinkedList();

    public void K6() {
        if (getSupportActionBar() != null) {
            getSupportActionBar().o();
        }
    }

    public void L6() {
        if (getSupportActionBar() != null) {
            getSupportActionBar().L();
            setActionbarColor(getResources().getColor(R.color.wx));
        }
    }

    public void addSceneEndListener(int i16) {
        this.f137284e.c(i16);
    }

    public void doSceneProgress(com.tencent.mm.modelbase.n1 n1Var, boolean z16) {
        this.f137284e.d(n1Var, z16);
    }

    public void forceCancel() {
        this.f137284e.e();
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i16, int i17, Intent intent) {
        super.onActivityResult(i16, i17, intent);
        Iterator it = ((List) this.f137286g.clone()).iterator();
        while (it.hasNext()) {
            com.tencent.mm.wallet_core.model.p0 p0Var = ((com.tencent.mm.wallet_core.model.n0) ((com.tencent.mm.wallet_core.model.u) it.next())).f200593a;
            p0Var.f200615k.dead();
            p0Var.f200616l.dead();
        }
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        fixStatusbar(true);
        super.onCreate(bundle);
        com.tencent.mm.plugin.luckymoney.model.e4 e4Var = new com.tencent.mm.plugin.luckymoney.model.e4(this, this);
        this.f137284e = e4Var;
        e4Var.c(1554);
        this.f137284e.c(1575);
        this.f137284e.c(1668);
        this.f137284e.c(1581);
        this.f137284e.c(1685);
        this.f137284e.c(1585);
        this.f137284e.c(1514);
        this.f137284e.c(1682);
        this.f137284e.c(1612);
        this.f137284e.c(1643);
        this.f137284e.c(1558);
        this.f137284e.c(2715);
        this.f137284e.c(4605);
        this.f137284e.c(4915);
        this.f137284e.c(4536);
        this.f137284e.c(5148);
        this.f137284e.c(4395);
        this.f137284e.c(2832);
        this.f137284e.c(1647);
        this.f137284e.c(4373);
        this.f137284e.c(4595);
        this.f137284e.c(4339);
        this.f137284e.c(4717);
        this.f137284e.c(4878);
        setActionbarColor(getResources().getColor(R.color.wx));
        if (this.f137285f) {
            setActionbarElementColor(getResources().getColor(R.color.x3));
        }
        getLayoutId();
        Iterator it = ((List) this.f137286g.clone()).iterator();
        while (it.hasNext()) {
            ((com.tencent.mm.wallet_core.model.u) it.next()).getClass();
        }
        com.tencent.mm.wallet_core.ui.b0.c(getClass().getSimpleName());
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        this.f137284e.f(1554);
        this.f137284e.f(1575);
        this.f137284e.f(1668);
        this.f137284e.f(1581);
        this.f137284e.f(1685);
        this.f137284e.f(1585);
        this.f137284e.f(1514);
        this.f137284e.f(1682);
        this.f137284e.f(1612);
        this.f137284e.f(1643);
        this.f137284e.f(1558);
        this.f137284e.f(2715);
        this.f137284e.f(4605);
        this.f137284e.f(4915);
        this.f137284e.f(4536);
        this.f137284e.f(5148);
        this.f137284e.f(4395);
        this.f137284e.f(2832);
        this.f137284e.f(1647);
        this.f137284e.f(4373);
        this.f137284e.f(4595);
        this.f137284e.f(4339);
        this.f137284e.f(4717);
        this.f137284e.f(4878);
        LinkedList linkedList = this.f137286g;
        Iterator it = ((List) linkedList.clone()).iterator();
        while (it.hasNext()) {
            com.tencent.mm.wallet_core.model.p0 p0Var = ((com.tencent.mm.wallet_core.model.n0) ((com.tencent.mm.wallet_core.model.u) it.next())).f200593a;
            p0Var.f200615k.dead();
            p0Var.f200616l.dead();
        }
        linkedList.clear();
        super.onDestroy();
        com.tencent.mm.wallet_core.ui.b0.d(getClass().getSimpleName());
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.component.UIComponentActivity, android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyUp(int i16, KeyEvent keyEvent) {
        if (i16 == 4) {
            com.tencent.mm.plugin.luckymoney.model.e4 e4Var = this.f137284e;
            if (e4Var != null) {
                if ((e4Var.f136585g.isEmpty() && e4Var.f136584f.isEmpty()) ? false : true) {
                    this.f137284e.e();
                }
            }
            if (getContentView().getVisibility() == 8 || getContentView().getVisibility() == 4) {
                finish();
            }
        }
        return super.onKeyUp(i16, keyEvent);
    }

    @Override // w95.f
    public void onSceneEnd(int i16, int i17, String str, com.tencent.mm.modelbase.n1 n1Var, boolean z16) {
        if (onSceneEnd(i16, i17, str, n1Var)) {
            return;
        }
        if (i16 == 0 && i17 == 0) {
            return;
        }
        tw4.e1.S(this, str);
        finish();
    }

    public abstract boolean onSceneEnd(int i16, int i17, String str, com.tencent.mm.modelbase.n1 n1Var);

    @Override // com.tencent.mm.wallet_core.model.s
    public void register(com.tencent.mm.wallet_core.model.u uVar) {
        LinkedList linkedList = this.f137286g;
        if (linkedList.contains(uVar)) {
            return;
        }
        linkedList.add(uVar);
    }

    public void removeSceneEndListener(int i16) {
        this.f137284e.f(i16);
    }

    public void doSceneProgress(com.tencent.mm.modelbase.n1 n1Var) {
        this.f137284e.d(n1Var, true);
    }
}
