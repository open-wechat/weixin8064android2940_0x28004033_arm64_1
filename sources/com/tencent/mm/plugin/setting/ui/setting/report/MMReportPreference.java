package com.tencent.mm.plugin.setting.ui.setting.report;

import bv4.n0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.base.preference.MMPreference;
import com.tencent.mm.ui.base.preference.Preference;
import com.tencent.mm.ui.base.preference.h0;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import kq1.a;
import lq1.v;
import ph5.c0;
import tp3.i;
import tp3.p;
import tp3.q;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b&\u0018\u00002\u00020\u0001:\u0001\u0004B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0005"}, d2 = {"Lcom/tencent/mm/plugin/setting/ui/setting/report/MMReportPreference;", "Lcom/tencent/mm/ui/base/preference/MMPreference;", "<init>", "()V", "tp3/q", "plugin-setting_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes9.dex */
public abstract class MMReportPreference extends MMPreference {

    /* renamed from: e */
    public static final List f151978e;

    static {
        new q(null);
        f151978e = c0.i(p.class, i.class);
    }

    @Override // com.tencent.mm.ui.base.preference.MMPreference
    public void dispatchClick(h0 h0Var, Preference preference) {
        super.dispatchClick(h0Var, preference);
        p pVar = (p) component(p.class);
        if (preference == null) {
            pVar.getClass();
            return;
        }
        Map mapJ3 = pVar.J3(preference);
        mapJ3.put("view_id", preference.f186190q);
        if (m2.k()) {
            Objects.toString(h0Var);
            mapJ3.toString();
        }
        ((a) ((v) n0.c(v.class))).lc("view_clk", mapJ3, 33328);
    }

    @Override // com.tencent.mm.ui.base.preference.MMPreference, com.tencent.mm.plugin.mvvmbase.BaseMvvmActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.component.UIComponentActivity
    public void superImportUIComponents(HashSet set) {
        o.g(set, "set");
        super.superImportUIComponents(set);
        set.addAll(f151978e);
    }
}
