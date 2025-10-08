package com.tencent.mm.plugin.offline.ui;

import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.component.UIComponent;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Objects;
import org.json.JSONObject;
import wq4.hg0;

/* loaded from: classes4.dex */
public final class z3 extends UIComponent implements ht4.x0 {

    /* renamed from: d, reason: collision with root package name */
    public hg0 f143966d;

    /* renamed from: e, reason: collision with root package name */
    public final oh5.g f143967e;

    /* renamed from: f, reason: collision with root package name */
    public final oh5.g f143968f;

    /* renamed from: g, reason: collision with root package name */
    public final oh5.g f143969g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z3(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
        this.f143967e = oh5.h.a(new v3(this));
        this.f143968f = oh5.h.a(new x3(this));
        this.f143969g = oh5.h.a(new u3(this));
    }

    public final OfflineAlertView B3() {
        Object value = ((oh5.n) this.f143967e).getValue();
        kotlin.jvm.internal.o.f(value, "getValue(...)");
        return (OfflineAlertView) value;
    }

    public final void C3() {
        String str = (String) rg0.j1.u().d().m(com.tencent.mm.storage.y2.USERINFO_WALLET_OFFLINE_ENABLECODEPAGE_STRING_SYNC, null);
        if (str == null || str.length() == 0) {
            this.f143966d = null;
            return;
        }
        try {
            this.f143966d = nd3.l.L(new JSONObject(str));
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.WalletOfflineEnableUIC", e16, "", new Object[0]);
        }
    }

    public final void D3() {
        hg0 hg0Var = this.f143966d;
        if (hg0Var != null) {
            if (!(hg0Var != null && hg0Var.f400772d == 0)) {
                if (B3().d(9)) {
                    if (B3().f143689d == 9) {
                        B3().a();
                    }
                    ViewGroup viewGroup = (ViewGroup) ((oh5.n) this.f143969g).getValue();
                    if (viewGroup != null) {
                        viewGroup.setVisibility(4);
                    }
                    final OfflineAlertView offlineAlertViewB3 = B3();
                    Object value = ((oh5.n) this.f143968f).getValue();
                    kotlin.jvm.internal.o.f(value, "getValue(...)");
                    final ViewGroup viewGroup2 = (ViewGroup) value;
                    hg0 hg0Var2 = this.f143966d;
                    y3 y3Var = new y3(this);
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.OfflineAlertView", "showEnableTokenAlert", null);
                    offlineAlertViewB3.f143689d = 9;
                    offlineAlertViewB3.f143692g = false;
                    offlineAlertViewB3.setVisibility(0);
                    offlineAlertViewB3.f143691f.removeAllViews();
                    final View viewInflate = LayoutInflater.from(offlineAlertViewB3.getContext()).inflate(R.layout.d7j, offlineAlertViewB3.f143691f, false);
                    offlineAlertViewB3.f143691f.addView(viewInflate);
                    View viewFindViewById = viewInflate.findViewById(R.id.kiq);
                    if (viewFindViewById != null) {
                        ArrayList arrayList = new ArrayList();
                        ThreadLocal threadLocal = je0.c.f279565a;
                        arrayList.add(8);
                        Collections.reverse(arrayList);
                        ie0.a.d(viewFindViewById, arrayList.toArray(), "com/tencent/mm/plugin/offline/ui/OfflineAlertView", "showEnableTokenAlert", "(Landroid/view/View;Lcom/tencent/mm/protocal/protobuf/EnableCodePage;Landroid/view/View$OnClickListener;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                        viewFindViewById.setVisibility(((Integer) arrayList.get(0)).intValue());
                        ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/offline/ui/OfflineAlertView", "showEnableTokenAlert", "(Landroid/view/View;Lcom/tencent/mm/protocal/protobuf/EnableCodePage;Landroid/view/View$OnClickListener;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    }
                    WeImageView weImageView = (WeImageView) viewInflate.findViewById(R.id.h7n);
                    TextView textView = (TextView) viewInflate.findViewById(R.id.f39674s7);
                    Button button = (Button) viewInflate.findViewById(R.id.h5h);
                    weImageView.setImageResource(R.raw.pay_safe);
                    if (!x8.K0(hg0Var2.f400774f)) {
                        textView.setText(hg0Var2.f400774f);
                    }
                    if (!x8.K0(hg0Var2.f400775g)) {
                        button.setText(hg0Var2.f400775g);
                    }
                    ((ViewGroup) viewInflate.findViewById(R.id.m9c)).setVisibility(8);
                    button.setOnClickListener(new s(offlineAlertViewB3, y3Var));
                    viewGroup2.post(new Runnable() { // from class: com.tencent.mm.plugin.offline.ui.OfflineAlertView$$a
                        @Override // java.lang.Runnable
                        public final void run() {
                            int i16 = OfflineAlertView.f143688n;
                            OfflineAlertView offlineAlertView = offlineAlertViewB3;
                            offlineAlertView.getClass();
                            View view = viewGroup2;
                            Integer numValueOf = Integer.valueOf(view.getHeight());
                            View view2 = viewInflate;
                            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.OfflineAlertView", "qrCodeView.getHeight%s %s", numValueOf, Integer.valueOf(view2.getMeasuredHeight()));
                            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) view2.getLayoutParams();
                            if (view2.getMeasuredHeight() > view.getHeight()) {
                                layoutParams.height = view2.getMeasuredHeight();
                                view2.setLayoutParams(layoutParams);
                            } else if (view.getHeight() > 0) {
                                layoutParams.height = view.getHeight();
                                view2.setLayoutParams(layoutParams);
                            }
                            z zVar = offlineAlertView.f143693h;
                            if (zVar != null) {
                                ((i1) zVar).a();
                            }
                        }
                    });
                    return;
                }
                return;
            }
        }
        if (B3().f143689d == 9) {
            B3().a();
        }
    }

    @Override // ht4.x0
    public void g(int i16, ht4.y0 y0Var, Object obj) {
        if (kotlin.jvm.internal.o.b(y0Var, rg0.j1.u().d())) {
            Objects.toString(obj);
            if (obj == com.tencent.mm.storage.y2.USERINFO_WALLET_OFFLINE_ENABLECODEPAGE_STRING_SYNC) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletOfflineEnableUIC", "update enableCodePage changed", null);
                ah0.v.V(new w3(this));
            }
        }
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onActivityResult(int i16, int i17, Intent intent) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletOfflineEnableUIC", "onActivityResult: " + i16 + ", " + i17, null);
        if (i16 == 256 && i17 == -1) {
            nd3.l lVar = new nd3.l("" + ((int) (System.currentTimeMillis() / 1000)), 0, 0);
            AppCompatActivity activity = getActivity();
            kotlin.jvm.internal.o.e(activity, "null cannot be cast to non-null type com.tencent.mm.plugin.offline.ui.WalletOfflineCoinPurseUI");
            ((WalletOfflineCoinPurseUI) activity).doSceneProgress(lVar, false);
        }
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public void onCreate(Bundle bundle) {
        C3();
        D3();
        rg0.j1.u().d().a(this);
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onDestroy() {
        rg0.j1.u().d().e(this);
    }
}
