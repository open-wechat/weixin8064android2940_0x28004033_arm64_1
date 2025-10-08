package com.tencent.mm.plugin.setting.ui.setting;

import android.os.Bundle;
import android.widget.GridView;
import com.tencent.mm.R;
import com.tencent.mm.ui.MMActivity;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes8.dex */
public class SettingsSelectBgUI extends MMActivity implements com.tencent.mm.modelbase.u0 {

    /* renamed from: p */
    public static final /* synthetic */ int f151245p = 0;

    /* renamed from: e */
    public int f151246e;

    /* renamed from: f */
    public zk f151247f;

    /* renamed from: g */
    public GridView f151248g;

    /* renamed from: h */
    public dx.o f151249h;

    /* renamed from: m */
    public boolean f151251m;

    /* renamed from: n */
    public String f151252n;

    /* renamed from: i */
    public final List f151250i = new ArrayList();

    /* renamed from: o */
    public final com.tencent.mm.sdk.platformtools.e4 f151253o = new com.tencent.mm.sdk.platformtools.e4(new vk(this), true);

    public static void K6(SettingsSelectBgUI settingsSelectBgUI, int i16) {
        settingsSelectBgUI.getClass();
        rg0.j1.u().d().w(66820, Integer.valueOf(i16));
        com.tencent.mm.plugin.report.service.g0.INSTANCE.c(10198, Integer.valueOf(i16));
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SettingsSelectBgUI", "set chating bg id:%d", Integer.valueOf(i16));
        if (settingsSelectBgUI.f151251m) {
            rg0.j1.u().d().w(12311, Integer.valueOf(i16));
            ((cx.c) ((dx.n) bv4.n0.c(dx.n.class))).getClass();
            mv0.r0.fa().e0(1);
            return;
        }
        ((cx.c) ((dx.n) bv4.n0.c(dx.n.class))).getClass();
        mv0.b bVarAa = mv0.r0.aa();
        mv0.a aVarE0 = bVarAa.e0(settingsSelectBgUI.f151252n);
        if (aVarE0 != null) {
            aVarE0.f307163b = i16;
            bVarAa.s0(aVarE0);
        } else {
            mv0.a aVar = new mv0.a();
            aVar.f307162a = settingsSelectBgUI.f151252n;
            aVar.f307163b = i16;
            bVarAa.q0(aVar);
        }
    }

    public final void L6(List list) {
        if (list.size() <= 0) {
            this.f151249h = null;
        } else {
            this.f151249h = (dx.o) list.remove(0);
            rg0.j1.d().g((com.tencent.mm.modelbase.n1) this.f151249h);
        }
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.clz;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public void initView() {
        setMMTitle(R.string.iq9);
        hideActionbarLine();
        setBackBtn(new wk(this));
        this.f151251m = getIntent().getBooleanExtra("isApplyToAll", true);
        this.f151252n = getIntent().getStringExtra(gl.d4.COL_USERNAME);
        this.f151253o.c(20L, 20L);
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.f151246e = is4.a.f(getContext(), R.dimen.bn);
        initView();
        rg0.j1.d().a(com.tencent.mm.plugin.appbrand.jsapi.audio.e0.CTRL_INDEX, this);
        rg0.j1.d().a(160, this);
        if (rg0.j1.u().l()) {
            ((cx.c) ((dx.n) bv4.n0.c(dx.n.class))).getClass();
            rg0.j1.d().g(new mv0.g0(1));
        }
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        if (this.f151249h != null) {
            rg0.j1.d().d((com.tencent.mm.modelbase.n1) this.f151249h);
            ((cx.c) ((dx.n) bv4.n0.c(dx.n.class))).getClass();
            mv0.r0.fa().S0(((mv0.f0) this.f151249h).f307225f, 1);
        }
        ArrayList arrayList = (ArrayList) this.f151250i;
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            dx.o oVar = (dx.o) it.next();
            ((cx.c) ((dx.n) bv4.n0.c(dx.n.class))).getClass();
            mv0.r0.fa().S0(((mv0.f0) oVar).f307225f, 1);
        }
        arrayList.clear();
        rg0.j1.d().s(com.tencent.mm.plugin.appbrand.jsapi.audio.e0.CTRL_INDEX, this);
        rg0.j1.d().s(160, this);
        this.f151247f.c();
        ((cx.c) ((dx.n) bv4.n0.c(dx.n.class))).getClass();
        mv0.r0.fa().remove(this.f151247f);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.tencent.mm.hellhoundlib.activities.HellActivity, com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, com.tencent.mm.modelbase.n1 n1Var) {
        if ((n1Var instanceof com.tencent.mm.modelbase.r1) && ((com.tencent.mm.modelbase.r1) n1Var).w() == 1) {
            int type = n1Var.getType();
            if ((type == 159 || type == 160) && type == 160) {
                L6(this.f151250i);
            }
        }
    }
}
