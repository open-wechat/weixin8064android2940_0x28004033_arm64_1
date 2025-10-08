package com.tencent.mm.plugin.setting.ui.setting;

import android.os.Bundle;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.widget.MMNeat7extView;
import com.tencent.mm.ui.widget.MMRoundCornerImageView;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import kotlin.Metadata;
import wq4.ni6;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001:\u0001\u0004B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0005"}, d2 = {"Lcom/tencent/mm/plugin/setting/ui/setting/SettingsDelAuthUI;", "Lcom/tencent/mm/ui/MMActivity;", "<init>", "()V", "com/tencent/mm/plugin/setting/ui/setting/pa", "plugin-setting_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes4.dex */
public final class SettingsDelAuthUI extends MMActivity {

    /* renamed from: e, reason: collision with root package name */
    public pa f150984e;

    /* renamed from: f, reason: collision with root package name */
    public ni6 f150985f;

    /* renamed from: g, reason: collision with root package name */
    public com.tencent.mm.ui.widget.dialog.r3 f150986g;

    /* renamed from: h, reason: collision with root package name */
    public final oh5.g f150987h = oh5.h.a(new ua(this));

    public final ip3.b K6() {
        return (ip3.b) ((oh5.n) this.f150987h).getValue();
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.clb;
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) throws Exception {
        String str;
        super.onCreate(bundle);
        String str2 = "";
        setMMTitle("");
        hideActionbarLine();
        setBackBtn(new qa(this));
        RecyclerView settingsAuthItemAuthRecyclerview = K6().f271864g;
        kotlin.jvm.internal.o.f(settingsAuthItemAuthRecyclerview, "settingsAuthItemAuthRecyclerview");
        this.f150984e = new pa(this, settingsAuthItemAuthRecyclerview);
        RecyclerView recyclerView = K6().f271864g;
        recyclerView.setAdapter(this.f150984e);
        recyclerView.setLayoutManager(new LinearLayoutManager(recyclerView.getContext()));
        recyclerView.setItemAnimator(null);
        androidx.recyclerview.widget.i0 i0Var = new androidx.recyclerview.widget.i0(recyclerView.getContext(), 1);
        i0Var.h(recyclerView.getResources().getDrawable(R.drawable.afv));
        recyclerView.N(i0Var);
        AppCompatActivity context = getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        ((q7) d05.z.f207384a.a(context).a(q7.class)).f151925d = new sa(this);
        K6().f271862e.setOnClickListener(new ta(this));
        com.tencent.mm.ui.oj.o0(K6().f271863f.getPaint(), 0.8f);
        com.tencent.mm.ui.oj.o0(K6().f271862e.getPaint(), 0.8f);
        byte[] byteArrayExtra = getIntent().getByteArrayExtra("key_user_auth_app");
        if (byteArrayExtra != null) {
            ni6 ni6Var = new ni6();
            ni6Var.parseFrom(byteArrayExtra);
            this.f150985f = ni6Var;
        }
        StringBuilder sb6 = new StringBuilder("initUserAuthAppInfo appId: ");
        ni6 ni6Var2 = this.f150985f;
        sb6.append(ni6Var2 != null ? ni6Var2.f405677d : null);
        sb6.append(", appName: ");
        ni6 ni6Var3 = this.f150985f;
        sb6.append(ni6Var3 != null ? ni6Var3.f405678e : null);
        sb6.append(", appType: ");
        ni6 ni6Var4 = this.f150985f;
        sb6.append(ni6Var4 != null ? Integer.valueOf(ni6Var4.f405679f) : null);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SettingsDelAuthUI", sb6.toString(), null);
        MMNeat7extView mMNeat7extView = K6().f271860c;
        ni6 ni6Var5 = this.f150985f;
        String str3 = ni6Var5 != null ? ni6Var5.f405678e : null;
        if (str3 == null) {
            str3 = "";
        }
        mMNeat7extView.b(str3);
        TextView textView = K6().f271861d;
        ni6 ni6Var6 = this.f150985f;
        if (ni6Var6 != null && (str = ni6Var6.f405682i) != null) {
            str2 = str;
        }
        textView.setText(str2);
        int iB = (((is4.a.B(getContext()) - (getContext().getResources().getDimensionPixelSize(R.dimen.f36526d7) * 2)) - getContext().getResources().getDimensionPixelSize(R.dimen.f36518cz)) - getContext().getResources().getDimensionPixelSize(R.dimen.f36550dv)) - getContext().getResources().getDimensionPixelSize(R.dimen.f36462bl);
        int i16 = iB / 2;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SettingsDelAuthUI", "computeViewWidth appName: %s, appType: %s, content: %s", Integer.valueOf(i16), Integer.valueOf(i16), Integer.valueOf(iB));
        MMNeat7extView settingsAuthAppName = K6().f271860c;
        kotlin.jvm.internal.o.f(settingsAuthAppName, "settingsAuthAppName");
        TextView settingsAuthAppType = K6().f271861d;
        kotlin.jvm.internal.o.f(settingsAuthAppType, "settingsAuthAppType");
        lp3.k0.a(settingsAuthAppName, settingsAuthAppType, iB, i16, i16, false);
        MMRoundCornerImageView mMRoundCornerImageView = K6().f271859b;
        ni6 ni6Var7 = this.f150985f;
        if (((ni6Var7 != null ? ni6Var7.f405679f : 0) & 1) != 0) {
            mMRoundCornerImageView.setRadius(mMRoundCornerImageView.getResources().getDimensionPixelSize(R.dimen.j_));
        } else {
            mMRoundCornerImageView.setRadius(mMRoundCornerImageView.getResources().getDimensionPixelSize(R.dimen.f36490c9));
        }
        wt0.b bVar = wt0.d0.f417016a;
        ni6 ni6Var8 = this.f150985f;
        bVar.a(mMRoundCornerImageView, ni6Var8 != null ? ni6Var8.f405685o : null, R.color.f35383ad, null);
        ni6 ni6Var9 = this.f150985f;
        String str4 = ni6Var9 != null ? ni6Var9.f405686p : null;
        if (str4 == null || str4.length() == 0) {
            K6().f271863f.setText(getResources().getString(R.string.ipi));
        } else {
            TextView textView2 = K6().f271863f;
            ni6 ni6Var10 = this.f150985f;
            textView2.setText(ni6Var10 != null ? ni6Var10.f405686p : null);
        }
        ni6 ni6Var11 = this.f150985f;
        List arrayList = ni6Var11 != null ? ni6Var11.f405680g : null;
        if (arrayList == null) {
            arrayList = new ArrayList();
        }
        pa paVar = this.f150984e;
        if (paVar != null) {
            List listA = lp3.j0.a(arrayList);
            ArrayList arrayList2 = (ArrayList) paVar.f151902f;
            arrayList2.clear();
            arrayList2.addAll(listA);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SettingsDelAuthUI", "setAuthScopeList final size: " + arrayList2.size() + ", originSize: " + arrayList.size(), null);
            paVar.f151901e.setVisibility(arrayList2.isEmpty() ^ true ? 0 : 8);
            paVar.notifyDataSetChanged();
        }
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        AppCompatActivity context = getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        ((q7) d05.z.f207384a.a(context).a(q7.class)).f151925d = null;
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        setActionbarColor(getResources().getColor(R.color.f35332c));
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.component.UIComponentActivity
    public void superImportUIComponents(HashSet set) {
        kotlin.jvm.internal.o.g(set, "set");
        super.superImportUIComponents(set);
        set.add(q7.class);
    }
}
