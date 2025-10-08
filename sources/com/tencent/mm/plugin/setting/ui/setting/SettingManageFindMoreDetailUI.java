package com.tencent.mm.plugin.setting.ui.setting;

import android.content.Intent;
import com.tencent.mm.R;
import com.tencent.mm.plugin.secdata.ui.MMSecDataActivity;
import com.tencent.mm.view.recyclerview.WxRecyclerView;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import wq4.jd4;
import wq4.pw2;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001:\u0001\u0004B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0005"}, d2 = {"Lcom/tencent/mm/plugin/setting/ui/setting/SettingManageFindMoreDetailUI;", "Lcom/tencent/mm/plugin/secdata/ui/MMSecDataActivity;", "<init>", "()V", "com/tencent/mm/plugin/setting/ui/setting/q4", "plugin-setting_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes9.dex */
public final class SettingManageFindMoreDetailUI extends MMSecDataActivity {

    /* renamed from: x, reason: collision with root package name */
    public static final q4 f150833x = new q4(null);

    /* renamed from: e, reason: collision with root package name */
    public boolean f150834e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f150835f;

    /* renamed from: g, reason: collision with root package name */
    public boolean f150836g;

    /* renamed from: h, reason: collision with root package name */
    public long f150837h;

    /* renamed from: i, reason: collision with root package name */
    public long f150838i;

    /* renamed from: q, reason: collision with root package name */
    public int f150843q;

    /* renamed from: r, reason: collision with root package name */
    public boolean f150844r;

    /* renamed from: t, reason: collision with root package name */
    public boolean f150846t;

    /* renamed from: u, reason: collision with root package name */
    public boolean f150847u;

    /* renamed from: w, reason: collision with root package name */
    public int f150849w;

    /* renamed from: m, reason: collision with root package name */
    public final Map f150839m = new LinkedHashMap();

    /* renamed from: n, reason: collision with root package name */
    public final Map f150840n = new LinkedHashMap();

    /* renamed from: o, reason: collision with root package name */
    public final Map f150841o = new LinkedHashMap();

    /* renamed from: p, reason: collision with root package name */
    public final Map f150842p = new LinkedHashMap();

    /* renamed from: s, reason: collision with root package name */
    public final boolean f150845s = true;

    /* renamed from: v, reason: collision with root package name */
    public String f150848v = "";

    public static final void L6(SettingManageFindMoreDetailUI settingManageFindMoreDetailUI, boolean z16) {
        settingManageFindMoreDetailUI.getClass();
        d05.z zVar = d05.z.f207384a;
        androidx.lifecycle.c1 c1VarA = zVar.a(settingManageFindMoreDetailUI).a(zp3.k.class);
        kotlin.jvm.internal.o.f(c1VarA, "get(...)");
        boolean z17 = !z16;
        ((zp3.k) c1VarA).J3("ITEM_KEY_IS_NOTIFY", z17);
        androidx.lifecycle.c1 c1VarA2 = zVar.a(settingManageFindMoreDetailUI).a(zp3.k.class);
        kotlin.jvm.internal.o.f(c1VarA2, "get(...)");
        ((zp3.k) c1VarA2).J3("ITEM_KEY_IS_SHOW_NEARBY", z17);
    }

    public final zp3.w M6() {
        zp3.w wVar = new zp3.w("ITEM_KEY_IS_NOTIFY", this.f150835f);
        String string = com.tencent.mm.sdk.platformtools.a3.f181960a.getString(R.string.ish);
        kotlin.jvm.internal.o.f(string, "getString(...)");
        wVar.f446789i = string;
        wVar.c();
        wVar.f446788h = new r4(this);
        wVar.c();
        return wVar;
    }

    public final zp3.w N6() {
        zp3.w wVar = new zp3.w("ITEM_KEY_IS_SHOW", this.f150834e);
        String string = com.tencent.mm.sdk.platformtools.a3.f181960a.getString(R.string.isg);
        kotlin.jvm.internal.o.f(string, "getString(...)");
        wVar.f446789i = string;
        wVar.c();
        wVar.f446788h = new s4(this);
        wVar.c();
        return wVar;
    }

    public final void O6(boolean z16, int i16, String str, String str2, i90.s0 s0Var, String str3) {
        if (com.tencent.mm.sdk.platformtools.x8.K0(str)) {
            str = getContext().getResources().getString(R.string.f48776ik0);
        }
        if (com.tencent.mm.sdk.platformtools.x8.K0(str2)) {
            str2 = getContext().getResources().getString(R.string.ijz);
        }
        yp3.k0.g(this, str, str2, str3, new g5(z16, i16, this, s0Var));
    }

    public final void P6(boolean z16) {
        ((el4.n) ((fl4.v) bv4.n0.c(fl4.v.class))).ma("labs_browse", z16);
        this.f150837h = z16 ? this.f150837h & (-67108865) : this.f150837h | 67108864;
        this.f150840n.put(56, Integer.valueOf(z16 ? 1 : 0));
        if (z16) {
            return;
        }
        com.tencent.mm.sdk.platformtools.r4.I("com.tencent.xin.newLife.internalKV." + new rj.v(rg0.j1.b().h()), 2, null).x("newlife_jump_top_story_show_time", 0);
    }

    public final void Q6(boolean z16, long j16) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SettingManageFindMoreDetailUI", "switch ext change : open = " + z16 + " item value = " + j16, null);
        this.f150838i = z16 ? this.f150838i & (~j16) : this.f150838i | j16;
        this.f150839m.put(Long.valueOf(j16), Long.valueOf(z16 ? 0L : j16));
    }

    public final void R6(boolean z16, long j16, int i16) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SettingManageFindMoreDetailUI", "switch ext change : open = " + z16 + " item value = " + j16 + " functionId = " + i16, null);
        this.f150837h = z16 ? (~j16) & this.f150837h : j16 | this.f150837h;
        this.f150840n.put(Integer.valueOf(i16), Integer.valueOf(z16 ? 1 : 2));
    }

    public final void S6(boolean z16, int i16) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SettingManageFindMoreDetailUI", "switch plugin flag, open %s, flag %d", Boolean.valueOf(z16), Integer.valueOf(i16));
        this.f150843q = !z16 ? this.f150843q | i16 : this.f150843q & (~i16);
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void finish() {
        Intent intent = new Intent(getIntent());
        intent.putExtra("is_show_in_findmore", this.f150834e);
        intent.putExtra("is_new_notify", this.f150835f);
        intent.putExtra("is_show_nearby", this.f150836g);
        setResult(-1, intent);
        super.finish();
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.clm;
    }

    @Override // com.tencent.mm.ui.vas.VASActivity
    public boolean isContentAtTop() {
        return !((WxRecyclerView) findViewById(R.id.gvd)).canScrollVertically(-1);
    }

    /* JADX WARN: Removed duplicated region for block: B:86:0x033f A[PHI: r7
  0x033f: PHI (r7v27 java.lang.String) = (r7v25 java.lang.String), (r7v36 java.lang.String) binds: [B:43:0x0239, B:85:0x033d] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0343  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0361  */
    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onCreate(android.os.Bundle r21) {
        /*
            Method dump skipped, instructions count: 1088
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.setting.ui.setting.SettingManageFindMoreDetailUI.onCreate(android.os.Bundle):void");
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SettingManageFindMoreDetailUI", "oplog extstatus:" + this.f150837h + ",pluginFlag:" + this.f150843q + ",discoveryCtrlFlag:" + this.f150838i, null);
        rg0.j1.u().d().w(147457, Long.valueOf(this.f150837h));
        rg0.j1.u().d().w(34, Integer.valueOf(this.f150843q));
        rg0.j1.u().d().w(147458, Long.valueOf(this.f150838i));
        LinkedHashMap linkedHashMap = (LinkedHashMap) this.f150840n;
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            int iIntValue = ((Number) entry.getKey()).intValue();
            int iIntValue2 = ((Number) entry.getValue()).intValue();
            pw2 pw2Var = new pw2();
            pw2Var.f407714d = iIntValue;
            pw2Var.f407715e = iIntValue2;
            ((lv0.b0) ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).Ma()).f(new s53.h0(23, pw2Var));
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SettingManageFindMoreDetailUI", "switch  " + iIntValue + ' ' + iIntValue2, null);
        }
        linkedHashMap.clear();
        LinkedHashMap linkedHashMap2 = (LinkedHashMap) this.f150839m;
        for (Map.Entry entry2 : linkedHashMap2.entrySet()) {
            long jLongValue = ((Number) entry2.getKey()).longValue();
            long jLongValue2 = ((Number) entry2.getValue()).longValue();
            jd4 jd4Var = new jd4();
            jd4Var.f402289d = jLongValue;
            jd4Var.f402290e = jLongValue2;
            ((lv0.b0) ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).Ma()).f(new s53.h0(75, jd4Var));
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SettingManageFindMoreDetailUI", "switchDiscoveryState switch " + jLongValue + ' ' + jLongValue2, null);
        }
        linkedHashMap2.clear();
        ((lv0.b0) ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).Ma()).f(new lv0.t(2048, "", "", 0, "", "", "", 0, 0, 0, "", "", "", this.f150843q, "", 0, "", 0));
        LinkedHashMap linkedHashMap3 = (LinkedHashMap) this.f150842p;
        Iterator it = linkedHashMap3.keySet().iterator();
        while (it.hasNext()) {
            int iIntValue3 = ((Number) it.next()).intValue();
            Map map = this.f150841o;
            if (map.containsKey(Integer.valueOf(iIntValue3))) {
                if (!kotlin.jvm.internal.o.b(((LinkedHashMap) map).get(Integer.valueOf(iIntValue3)), linkedHashMap3.get(Integer.valueOf(iIntValue3)))) {
                    com.tencent.mm.plugin.report.service.g0.INSTANCE.c(15185, Integer.valueOf(iIntValue3), linkedHashMap3.get(Integer.valueOf(iIntValue3)), 1);
                    if (iIntValue3 == 0) {
                        Integer num = (Integer) linkedHashMap3.get(Integer.valueOf(iIntValue3));
                        if (num != null && num.intValue() == 0) {
                            rg0.j1.u().d().x(com.tencent.mm.storage.y2.USERINFO_SNS_ENTRY_SWITCH_INT, -1);
                        } else {
                            Integer num2 = (Integer) linkedHashMap3.get(Integer.valueOf(iIntValue3));
                            if (num2 != null && num2.intValue() == 1) {
                                rg0.j1.u().d().x(com.tencent.mm.storage.y2.USERINFO_SNS_ENTRY_SWITCH_INT, 1);
                            }
                        }
                    }
                }
            }
        }
    }

    @Override // com.tencent.mm.plugin.secdata.ui.MMSecDataActivity, com.tencent.mm.plugin.mvvmbase.BaseMvvmActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.component.UIComponentActivity
    public void superImportUIComponents(HashSet set) {
        kotlin.jvm.internal.o.g(set, "set");
        super.superImportUIComponents(set);
        set.add(zp3.k.class);
        set.add(a.class);
        set.add(op3.k.class);
    }
}
