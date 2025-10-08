package com.tencent.mm.plugin.webwx.ui;

import android.app.ProgressDialog;
import android.os.Bundle;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.c2;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.StatusNotifyFunctionEvent;
import com.tencent.mm.autogen.events.UpdateExtDeviceEvent;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.r2;
import com.tencent.mm.storage.y2;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.component.UIComponent;
import com.tencent.mm.view.recyclerview.WxLinearLayoutManager;
import java.util.ArrayList;
import java.util.Set;
import kotlin.Metadata;
import nt0.i8;
import nt0.n8;
import nt0.w1;
import q51.x1;
import rg0.j1;
import wq4.pw2;

@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0017\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u0004B\u0007\u00a2\u0006\u0004\b\u0005\u0010\u0006\u00a8\u0006\u0007"}, d2 = {"Lcom/tencent/mm/plugin/webwx/ui/LoginDeviceListUI;", "Lcom/tencent/mm/ui/MMActivity;", "Lcom/tencent/mm/modelbase/u0;", "Lnt0/i8;", "Lcom/tencent/mm/plugin/webwx/ui/r;", "<init>", "()V", "app_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes7.dex */
public class LoginDeviceListUI extends MMActivity implements u0, i8, r {

    /* renamed from: e */
    public boolean f177790e;

    /* renamed from: f */
    public int f177791f;

    /* renamed from: h */
    public ProgressDialog f177793h;

    /* renamed from: m */
    public final LoginDeviceListUI$iUpdateExtDeviceListener$1 f177795m;

    /* renamed from: n */
    public final IListener f177796n;

    /* renamed from: g */
    public final oh5.g f177792g = oh5.h.a(new n(this));

    /* renamed from: i */
    public final ArrayList f177794i = new ArrayList();

    /* JADX WARN: Type inference failed for: r1v0, types: [com.tencent.mm.plugin.webwx.ui.LoginDeviceListUI$iUpdateExtDeviceListener$1] */
    public LoginDeviceListUI() {
        final com.tencent.mm.app.b0 b0Var = com.tencent.mm.app.b0.f50648d;
        this.f177795m = new IListener<UpdateExtDeviceEvent>(b0Var) { // from class: com.tencent.mm.plugin.webwx.ui.LoginDeviceListUI$iUpdateExtDeviceListener$1
            {
                this.__eventId = 190808156;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                UpdateExtDeviceEvent event = (UpdateExtDeviceEvent) iEvent;
                kotlin.jvm.internal.o.g(event, "event");
                m2.j("MicroMsg.LoginDeviceListUI", "UpdateExtDeviceEvent", null);
                LoginDeviceListUI loginDeviceListUI = this.f177797d;
                loginDeviceListUI.f177794i.clear();
                loginDeviceListUI.f177794i.addAll(q53.i.N());
                loginDeviceListUI.notifyDataSetChanged();
                return false;
            }
        };
        this.f177796n = new IListener<StatusNotifyFunctionEvent>(b0Var) { // from class: com.tencent.mm.plugin.webwx.ui.LoginDeviceListUI$statusNotifyFunctionListener$1
            {
                this.__eventId = 1510396759;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                StatusNotifyFunctionEvent event = (StatusNotifyFunctionEvent) iEvent;
                kotlin.jvm.internal.o.g(event, "event");
                if (event.f52208g.f214507a != 8) {
                    return false;
                }
                this.f177798d.finish();
                return false;
            }
        };
    }

    public final RecyclerView K6() {
        Object value = ((oh5.n) this.f177792g).getValue();
        kotlin.jvm.internal.o.f(value, "getValue(...)");
        return (RecyclerView) value;
    }

    @Override // nt0.i8
    public void Q() {
        if (!n8.b().G()) {
            finish();
        } else if (q53.i.O()) {
            notifyDataSetChanged();
        }
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void finish() {
        super.finish();
        overridePendingTransition(R.anim.p, R.anim.dd);
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.bsy;
    }

    @Override // com.tencent.mm.ui.component.glocom.GloUIComponentActivity, com.tencent.mm.ui.component.UIComponentActivity
    public Set importUIComponents() {
        Set<Class<? extends UIComponent>> setImportUIComponents = super.importUIComponents();
        if (setImportUIComponents == null) {
            return null;
        }
        Set setU0 = ph5.n0.U0(setImportUIComponents);
        setU0.add(zk4.g.class);
        return setU0;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public void initView() {
        setMMTitle(R.string.ghx);
        setBackBtn(new o(this), R.raw.actionbar_icon_close_black);
        hideActionbarLine();
        ArrayList arrayList = this.f177794i;
        arrayList.addAll(q53.i.N());
        K6().setAdapter(new m(arrayList, arrayList.size() == 1 ? 0 : -1, this));
        WxLinearLayoutManager wxLinearLayoutManager = new WxLinearLayoutManager(getContext());
        wxLinearLayoutManager.Q(1);
        K6().setLayoutManager(wxLinearLayoutManager);
        r2 r2VarD = j1.u().d();
        y2 y2Var = y2.USERINFO_MULTI_DEVICE_NEW_EDUCATION_SHOWN_BOOLEAN_SYNC;
        if (r2VarD.o(y2Var, false)) {
            return;
        }
        ((TextView) findViewById(R.id.mz9)).setVisibility(0);
        j1.u().d().x(y2Var, Boolean.TRUE);
    }

    public void notifyDataSetChanged() {
        c2 adapter = K6().getAdapter();
        if (adapter != null) {
            adapter.notifyDataSetChanged();
        }
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (getIntent() != null) {
            this.f177791f = getIntent().getIntExtra("intent.key.online_version", 0);
        }
        initView();
        overridePendingTransition(R.anim.df, R.anim.p);
        n8.e().a(281, this);
        n8.e().a(c61.w.CTRL_INDEX, this);
        n8.e().a(x1.CTRL_INDEX, this);
        alive();
        n8.b().a(this);
        this.f177796n.alive();
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        overridePendingTransition(R.anim.p, R.anim.dd);
        n8.e().s(281, this);
        n8.e().s(c61.w.CTRL_INDEX, this);
        n8.e().s(x1.CTRL_INDEX, this);
        n8.b().H(this);
        dead();
        this.f177796n.dead();
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        if (this.f177790e && j1.a()) {
            pw2 pw2Var = new pw2();
            pw2Var.f407714d = 27;
            pw2Var.f407715e = w1.L() ? 1 : 2;
            ((lv0.b0) n8.b().x()).f(new s53.h0(23, pw2Var));
            this.f177790e = false;
        }
    }

    @Override // com.tencent.mm.hellhoundlib.activities.HellActivity, com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, n1 scene) {
        kotlin.jvm.internal.o.g(scene, "scene");
        ProgressDialog progressDialog = this.f177793h;
        if (progressDialog != null) {
            progressDialog.dismiss();
        }
        this.f177793h = null;
        if (scene.getType() == 281) {
            if (i16 != 0 || i17 != 0) {
                co.a.makeText(this, R.string.l7y, 1).show();
            }
            finish();
            return;
        }
        if (scene.getType() == 526) {
            ArrayList arrayList = this.f177794i;
            arrayList.clear();
            arrayList.addAll(q53.i.N());
            notifyDataSetChanged();
        }
    }
}
