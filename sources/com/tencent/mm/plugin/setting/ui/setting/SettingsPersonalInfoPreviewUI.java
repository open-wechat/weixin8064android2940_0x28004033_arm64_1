package com.tencent.mm.plugin.setting.ui.setting;

import android.content.Context;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.ui.MMActivity;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001:\u0002\u0007\bB\u0007\u00a2\u0006\u0004\b\u0005\u0010\u0006R\u0018\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\b\u0003\u0010\u0004\u00a8\u0006\t"}, d2 = {"Lcom/tencent/mm/plugin/setting/ui/setting/SettingsPersonalInfoPreviewUI;", "Lcom/tencent/mm/ui/MMActivity;", "Ls35/k;", "mStatusBarHeightCallback", "Ls35/k;", "<init>", "()V", "com/tencent/mm/plugin/setting/ui/setting/kj", "com/tencent/mm/plugin/setting/ui/setting/lj", "plugin-setting_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes.dex */
public final class SettingsPersonalInfoPreviewUI extends MMActivity {

    /* renamed from: h */
    public static final /* synthetic */ int f151190h = 0;

    /* renamed from: e */
    public final oh5.g f151191e = oh5.h.a(mj.f151826d);

    /* renamed from: f */
    public List f151192f;

    /* renamed from: g */
    public View f151193g;
    private s35.k mStatusBarHeightCallback;

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.clv;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public void initView() {
        super.initView();
        ((com.tencent.mm.feature.avatar.w) ((rt.z) bv4.n0.c(rt.z.class))).aa((ImageView) findViewById(R.id.a_4), nt0.w1.s());
        String str = (String) rg0.j1.u().d().l(4, null);
        if (str != null) {
            TextView textView = (TextView) findViewById(R.id.kbq);
            x90.x xVar = (x90.x) bv4.n0.c(x90.x.class);
            AppCompatActivity context = getContext();
            ((w90.e) xVar).getClass();
            textView.setText(com.tencent.mm.pluginsdk.ui.span.a0.i(context, str));
        }
        TextView textView2 = (TextView) findViewById(R.id.ovg);
        String strD = nt0.w1.d();
        String strS = nt0.w1.s();
        boolean z16 = true;
        if (!(strD == null || strD.length() == 0)) {
            textView2.setText(strD);
        } else if (com.tencent.mm.storage.d3.y3(strS)) {
            textView2.setText(getString(R.string.ium));
        } else {
            textView2.setText(strS);
        }
        TextView textView3 = (TextView) findViewById(R.id.gqj);
        int iJ1 = com.tencent.mm.sdk.platformtools.x8.j1((Integer) rg0.j1.u().d().l(12290, null), 0);
        if (iJ1 == 0) {
            textView3.setText(getString(R.string.iy8));
        } else if (iJ1 == 1) {
            textView3.setText(R.string.j1n);
        } else if (iJ1 == 2) {
            textView3.setText(R.string.j1m);
        }
        TextView textView4 = (TextView) findViewById(R.id.d0t);
        nt0.na naVarA = nt0.na.a();
        String strD2 = naVarA.d();
        if (strD2 == null) {
            strD2 = "";
        }
        String strC = naVarA.c();
        if (strC == null) {
            strC = "";
        }
        textView4.setText(((o53.a) ((p53.u0) bv4.n0.c(p53.u0.class))).ma(strD2) + ' ' + strC);
        TextView textView5 = (TextView) findViewById(R.id.mx0);
        String string = (String) rg0.j1.u().d().l(12291, null);
        if (string == null) {
            string = "";
        }
        x90.x xVar2 = (x90.x) bv4.n0.c(x90.x.class);
        Context context2 = textView5.getContext();
        if (string.length() <= 0) {
            string = getString(R.string.iy8);
        }
        ((w90.e) xVar2).getClass();
        textView5.setText(com.tencent.mm.pluginsdk.ui.span.a0.i(context2, string));
        TextView textView6 = (TextView) findViewById(R.id.kux);
        String str2 = (String) rg0.j1.u().d().l(6, null);
        if (str2 == null || str2.length() <= 0) {
            textView6.setText(getString(R.string.ipy));
        } else {
            textView6.setText(str2);
        }
        TextView textView7 = (TextView) findViewById(R.id.lel);
        Object objL = rg0.j1.u().d().l(9, 0);
        kotlin.jvm.internal.o.e(objL, "null cannot be cast to non-null type kotlin.Int");
        int iIntValue = ((Integer) objL).intValue();
        if (iIntValue != 0) {
            textView7.setText("" + new rj.v(iIntValue));
        } else if (com.tencent.mm.sdk.platformtools.x8.O(((com.tencent.mm.plugin.zero.a) ((eo4.e) rg0.j1.s(eo4.e.class))).b().d("BindQQSwitch"), 1) != 1) {
            View viewFindViewById = textView7.findViewById(R.id.lem);
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(viewFindViewById, arrayList.toArray(), "com/tencent/mm/plugin/setting/ui/setting/SettingsPersonalInfoPreviewUI", "initView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/setting/ui/setting/SettingsPersonalInfoPreviewUI", "initView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        } else {
            textView7.setText(R.string.ipy);
        }
        if (com.tencent.mm.sdk.platformtools.i9.MeSetSecurityQQ.h()) {
            View viewFindViewById2 = textView7.findViewById(R.id.lem);
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList2.add(8);
            Collections.reverse(arrayList2);
            ie0.a.d(viewFindViewById2, arrayList2.toArray(), "com/tencent/mm/plugin/setting/ui/setting/SettingsPersonalInfoPreviewUI", "initView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById2.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(viewFindViewById2, "com/tencent/mm/plugin/setting/ui/setting/SettingsPersonalInfoPreviewUI", "initView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        TextView textView8 = (TextView) findViewById(R.id.j84);
        String str3 = (String) rg0.j1.u().d().l(5, null);
        if (str3 != null && str3.length() != 0) {
            z16 = false;
        }
        if (z16) {
            textView8.setText(R.string.inp);
        } else {
            textView8.setText(str3);
        }
        TextView textView9 = (TextView) findViewById(R.id.a4b);
        textView9.setText(com.tencent.mm.sdk.platformtools.a0.a(textView9.getContext(), tq4.lf.f366626g));
        findViewById(R.id.k34).setOnClickListener(new oj(this));
        findViewById(R.id.ip1).setOnClickListener(new pj(this));
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x00de  */
    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onCreate(android.os.Bundle r6) {
        /*
            r5 = this;
            qo4.l1.f(r5)
            r0 = 1
            r5.customfixStatusbar(r0)
            super.onCreate(r6)
            r6 = 2131296473(0x7f0900d9, float:1.8210864E38)
            android.view.View r6 = r5.findViewById(r6)
            r5.f151193g = r6
            if (r6 == 0) goto L3a
            boolean r6 = s35.m.f351716g
            if (r6 != 0) goto L1a
            goto L3a
        L1a:
            s35.m r6 = s35.m.b(r5)
            com.tencent.mm.plugin.setting.ui.setting.nj r1 = new com.tencent.mm.plugin.setting.ui.setting.nj
            r1.<init>(r5)
            r5.mStatusBarHeightCallback = r1
            r6.d(r1)
            android.view.Window r6 = r5.getWindow()
            android.view.View r6 = r6.getDecorView()
            r6.requestApplyInsets()
            android.view.Window r6 = r5.getWindow()
            s35.n.e(r6)
        L3a:
            android.view.Window r6 = r5.getWindow()
            android.view.View r6 = r6.getDecorView()
            java.lang.String r1 = "getDecorView(...)"
            kotlin.jvm.internal.o.f(r6, r1)
            r1 = 1280(0x500, float:1.794E-42)
            r6.setSystemUiVisibility(r1)
            java.lang.String r6 = ""
            r5.setMMTitle(r6)
            r5.hideActionbarLine()
            android.content.res.Resources r6 = r5.getResources()
            r1 = 2131102423(0x7f060ad7, float:1.7817284E38)
            int r6 = r6.getColor(r1)
            r5.setActionbarColor(r6)
            androidx.appcompat.app.AppCompatActivity r6 = r5.getContext()
            android.content.res.Resources r6 = r6.getResources()
            r1 = 2131099876(0x7f0600e4, float:1.7812118E38)
            int r6 = r6.getColor(r1)
            r5.setActionbarElementColor(r6)
            com.tencent.mm.plugin.setting.ui.setting.qj r6 = new com.tencent.mm.plugin.setting.ui.setting.qj
            r6.<init>(r5)
            r5.setBackBtn(r6)
            r5.supportLightStatusBar()
            kotlin.jvm.internal.c0 r6 = new kotlin.jvm.internal.c0
            r6.<init>()
            r6.f292771d = r0
            r1 = 2131301473(0x7f091461, float:1.8221005E38)
            android.view.View r1 = r5.findViewById(r1)
            java.lang.String r2 = "null cannot be cast to non-null type android.widget.ScrollView"
            kotlin.jvm.internal.o.e(r1, r2)
            android.widget.ScrollView r1 = (android.widget.ScrollView) r1
            com.tencent.mm.plugin.setting.ui.setting.rj r2 = new com.tencent.mm.plugin.setting.ui.setting.rj
            r2.<init>(r5, r6)
            r1.setOnScrollChangeListener(r2)
            r6 = 2131315454(0x7f094afe, float:1.8249362E38)
            android.view.View r6 = r5.findViewById(r6)
            android.widget.TextView r6 = (android.widget.TextView) r6
            if (r6 == 0) goto Le3
            com.tencent.mm.plugin.setting.ui.setting.sj r1 = new com.tencent.mm.plugin.setting.ui.setting.sj
            r1.<init>(r5, r6)
            r6.setOnClickListener(r1)
            oh5.g r1 = r5.f151191e
            r2 = r1
            oh5.n r2 = (oh5.n) r2
            java.lang.Object r2 = r2.getValue()
            java.lang.String r3 = "getValue(...)"
            kotlin.jvm.internal.o.f(r2, r3)
            java.lang.String r2 = (java.lang.String) r2
            int r2 = r2.length()
            r4 = 0
            if (r2 != 0) goto Lc8
            goto Lc9
        Lc8:
            r0 = r4
        Lc9:
            if (r0 != 0) goto Lde
            oh5.n r1 = (oh5.n) r1
            java.lang.Object r0 = r1.getValue()
            kotlin.jvm.internal.o.f(r0, r3)
            java.lang.String r0 = (java.lang.String) r0
            java.lang.String r1 = "http"
            boolean r0 = wk5.i0.w(r0, r1, r4)
            if (r0 != 0) goto Le3
        Lde:
            r0 = 8
            r6.setVisibility(r0)
        Le3:
            r5.initView()
            com.tencent.mm.autogen.events.RcptRecentAddrEvent r6 = new com.tencent.mm.autogen.events.RcptRecentAddrEvent
            r6.<init>()
            dl.np r0 = r6.f51992h
            r1 = -1
            r0.f213687a = r1
            com.tencent.mm.plugin.setting.ui.setting.tj r0 = new com.tencent.mm.plugin.setting.ui.setting.tj
            r0.<init>(r6, r5)
            r6.f181874d = r0
            android.os.Looper r0 = android.os.Looper.getMainLooper()
            r6.b(r0)
            d01.f r6 = new d01.f
            r6.<init>()
            com.tencent.mm.modelbase.s1 r0 = rg0.j1.d()
            r0.g(r6)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.setting.ui.setting.SettingsPersonalInfoPreviewUI.onCreate(android.os.Bundle):void");
    }
}
