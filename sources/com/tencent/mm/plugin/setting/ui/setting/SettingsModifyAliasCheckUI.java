package com.tencent.mm.plugin.setting.ui.setting;

import android.os.Bundle;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.ui.MMWizardActivity;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import wq4.lx;

/* loaded from: classes6.dex */
public class SettingsModifyAliasCheckUI extends MMWizardActivity {

    /* renamed from: f, reason: collision with root package name */
    public LinearLayout f151125f;

    /* renamed from: g, reason: collision with root package name */
    public List f151126g = null;

    /* renamed from: h, reason: collision with root package name */
    public final List f151127h = new ArrayList();

    /* renamed from: i, reason: collision with root package name */
    public boolean f151128i = false;

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.f45457cl4;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public void initView() {
        setMMTitle("");
        hideActionbarLine();
        setActionbarColor(getResources().getColor(R.color.aaw));
        setBackBtn(new dg(this));
        this.f151125f = (LinearLayout) findViewById(R.id.mpy);
        ((TextView) findViewById(R.id.mpz)).setOnClickListener(new eg(this));
        List list = hp3.j.f264300e;
        this.f151126g = list;
        if (list == null || list.isEmpty()) {
            this.f151128i = false;
            this.f151125f.removeAllViews();
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SettingsModifyAliasCheckUI", "conditions %s", Integer.valueOf(this.f151126g.size()));
        this.f151125f.removeAllViews();
        this.f151128i = true;
        for (int i16 = 0; i16 < this.f151126g.size(); i16++) {
            View viewInflate = View.inflate(this, R.layout.clq, null);
            ((ArrayList) this.f151127h).add(viewInflate);
            TextView textView = (TextView) viewInflate.findViewById(R.id.jpk);
            TextView textView2 = (TextView) viewInflate.findViewById(R.id.jpi);
            TextView textView3 = (TextView) viewInflate.findViewById(R.id.jpj);
            textView.setText(((lx) this.f151126g.get(i16)).f404487d);
            if (!com.tencent.mm.sdk.platformtools.x8.K0(((lx) this.f151126g.get(i16)).f404488e)) {
                textView2.setText(((lx) this.f151126g.get(i16)).f404488e);
                textView2.setVisibility(0);
            }
            textView3.setText(((lx) this.f151126g.get(i16)).f404489f);
            if (((lx) this.f151126g.get(i16)).f404490g) {
                textView3.setTextColor(getResources().getColor(R.color.f36036su));
            } else {
                textView3.setTextColor(getResources().getColor(R.color.f36314a31));
            }
            if (i16 % 2 == 0) {
                View viewFindViewById = viewInflate.findViewById(R.id.jpl);
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(0);
                Collections.reverse(arrayList);
                ie0.a.d(viewFindViewById, arrayList.toArray(), "com/tencent/mm/plugin/setting/ui/setting/SettingsModifyAliasCheckUI", "showConditions", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                viewFindViewById.setVisibility(((Integer) arrayList.get(0)).intValue());
                ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/setting/ui/setting/SettingsModifyAliasCheckUI", "showConditions", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                View viewFindViewById2 = viewInflate.findViewById(R.id.jph);
                ArrayList arrayList2 = new ArrayList();
                arrayList2.add(0);
                Collections.reverse(arrayList2);
                ie0.a.d(viewFindViewById2, arrayList2.toArray(), "com/tencent/mm/plugin/setting/ui/setting/SettingsModifyAliasCheckUI", "showConditions", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                viewFindViewById2.setVisibility(((Integer) arrayList2.get(0)).intValue());
                ie0.a.f(viewFindViewById2, "com/tencent/mm/plugin/setting/ui/setting/SettingsModifyAliasCheckUI", "showConditions", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            } else {
                View viewFindViewById3 = viewInflate.findViewById(R.id.jph);
                ArrayList arrayList3 = new ArrayList();
                ThreadLocal threadLocal2 = je0.c.f279565a;
                arrayList3.add(0);
                Collections.reverse(arrayList3);
                ie0.a.d(viewFindViewById3, arrayList3.toArray(), "com/tencent/mm/plugin/setting/ui/setting/SettingsModifyAliasCheckUI", "showConditions", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                viewFindViewById3.setVisibility(((Integer) arrayList3.get(0)).intValue());
                ie0.a.f(viewFindViewById3, "com/tencent/mm/plugin/setting/ui/setting/SettingsModifyAliasCheckUI", "showConditions", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
            this.f151125f.addView(viewInflate, new LinearLayout.LayoutParams(-1, -2));
            this.f151128i = this.f151128i && ((lx) this.f151126g.get(i16)).f404490g;
        }
    }

    @Override // com.tencent.mm.ui.MMWizardActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        initView();
        if (((com.tencent.mm.plugin.zero.a) ((eo4.e) rg0.j1.s(eo4.e.class))).b().b("EnableModAlias", 0) == 0) {
            finish();
        }
    }
}
