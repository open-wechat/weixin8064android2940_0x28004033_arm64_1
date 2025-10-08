package com.tencent.mm.plugin.account.ui;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.oj;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import kotlin.Metadata;

@tw4.a(3)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001:\u0001\u0004B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0005"}, d2 = {"Lcom/tencent/mm/plugin/account/ui/GateWayMobileUI;", "Lcom/tencent/mm/ui/MMActivity;", "<init>", "()V", "com/tencent/mm/plugin/account/ui/l1", "plugin-account_release"}, k = 1, mv = {1, 9, 0})
@p55.d(0)
/* loaded from: classes4.dex */
public final class GateWayMobileUI extends MMActivity {

    /* renamed from: o, reason: collision with root package name */
    public static final l1 f69032o = new l1(null);

    /* renamed from: e, reason: collision with root package name */
    public final oh5.g f69033e = oh5.h.a(new o1(this));

    /* renamed from: f, reason: collision with root package name */
    public final oh5.g f69034f = oh5.h.a(new n1(this));

    /* renamed from: g, reason: collision with root package name */
    public final oh5.g f69035g = oh5.h.a(new y1(this));

    /* renamed from: h, reason: collision with root package name */
    public final oh5.g f69036h = oh5.h.a(new m1(this));

    /* renamed from: i, reason: collision with root package name */
    public boolean f69037i;

    /* renamed from: m, reason: collision with root package name */
    public boolean f69038m;

    /* renamed from: n, reason: collision with root package name */
    public com.tencent.mm.ui.widget.dialog.o3 f69039n;

    public final List K6() {
        int iIntValue = ((Number) ((oh5.n) this.f69036h).getValue()).intValue();
        String string = iIntValue != 1 ? iIntValue != 2 ? iIntValue != 3 ? "" : getString(R.string.mso) : getString(R.string.msp) : getString(R.string.msq);
        kotlin.jvm.internal.o.d(string);
        return ph5.c0.k(string);
    }

    public final void L6() {
        kotlinx.coroutines.l.d(us4.m.b(this), kotlinx.coroutines.p1.f293214a, null, new a2(this, com.tencent.mm.ui.widget.dialog.r3.g(this, getString(R.string.ggc), false, 0, null), null), 2, null);
    }

    public final void M6(String str) {
        Intent intent = new Intent();
        intent.setClass(this, RegByMobileRegAIOUI.class);
        intent.putExtra("KForceMobileNum", str);
        intent.putExtra("KForceMobileMsgId", (String) ((oh5.n) this.f69035g).getValue());
        intent.putExtras(getIntent());
        ArrayList arrayList = new ArrayList();
        arrayList.add(intent);
        Collections.reverse(arrayList);
        ie0.a.d(this, arrayList.toArray(), "com/tencent/mm/plugin/account/ui/GateWayMobileUI", "toReg", "(Ljava/lang/String;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        startActivity((Intent) arrayList.get(0));
        ie0.a.f(this, "com/tencent/mm/plugin/account/ui/GateWayMobileUI", "toReg", "(Ljava/lang/String;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.dup;
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        TextView textView = (TextView) findViewById(R.id.rqf);
        textView.setText(getString(R.string.msv, (String) ((oh5.n) this.f69034f).getValue()));
        oj.p0(textView.getPaint());
        ((Button) findViewById(R.id.rqd)).setOnClickListener(new p1(this));
        ((Button) findViewById(R.id.rqe)).setOnClickListener(new q1(this));
        setBackBtn(new r1(this), R.raw.actionbar_icon_close_black);
        setMMTitle("");
        setActionbarColor(getResources().getColor(R.color.aaw));
        hideActionbarLine();
        if (eo.h.c(23)) {
            getWindow().setStatusBarColor(getResources().getColor(R.color.aaw));
            updataStatusBarIcon(oj.C());
        }
    }
}
