package com.tencent.mm.plugin.sns.ui;

import android.os.Bundle;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.ui.MMActivity;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import wq4.xd0;

/* loaded from: classes4.dex */
public abstract class n1 implements z4, s04.b {

    /* renamed from: b */
    public xd0 f159992b;

    /* renamed from: d */
    public final MMActivity f159994d;

    /* renamed from: a */
    public ArrayList f159991a = new ArrayList();

    /* renamed from: c */
    public int f159993c = 0;

    /* renamed from: e */
    public m1 f159995e = null;

    /* renamed from: f */
    public final HashMap f159996f = new HashMap();

    public n1(MMActivity mMActivity) {
        this.f159994d = mMActivity;
        SnsMethodCalculate.markStartTimeMs("initComponent", "com.tencent.mm.plugin.sns.ui.BaseWidget");
        HashSet hashSet = new HashSet();
        n(hashSet);
        Iterator it = hashSet.iterator();
        while (it.hasNext()) {
            s04.a aVar = (s04.a) it.next();
            this.f159996f.put(aVar.getClass().getSimpleName(), aVar);
        }
        SnsMethodCalculate.markEndTimeMs("initComponent", "com.tencent.mm.plugin.sns.ui.BaseWidget");
    }

    @Override // com.tencent.mm.plugin.sns.ui.z4
    public boolean e() {
        SnsMethodCalculate.markStartTimeMs("handleronDestroy", "com.tencent.mm.plugin.sns.ui.BaseWidget");
        Iterator it = this.f159996f.entrySet().iterator();
        while (it.hasNext()) {
            ((s04.a) ((Map.Entry) it.next()).getValue()).i();
        }
        SnsMethodCalculate.markEndTimeMs("handleronDestroy", "com.tencent.mm.plugin.sns.ui.BaseWidget");
        return false;
    }

    @Override // com.tencent.mm.plugin.sns.ui.z4
    public void i(Bundle bundle) {
        SnsMethodCalculate.markStartTimeMs("handlerOnCreate", "com.tencent.mm.plugin.sns.ui.BaseWidget");
        Iterator it = this.f159996f.entrySet().iterator();
        while (it.hasNext()) {
            ((s04.a) ((Map.Entry) it.next()).getValue()).h(bundle);
        }
        SnsMethodCalculate.markEndTimeMs("handlerOnCreate", "com.tencent.mm.plugin.sns.ui.BaseWidget");
    }

    public s04.a k(Class cls) {
        SnsMethodCalculate.markStartTimeMs("component", "com.tencent.mm.plugin.sns.ui.BaseWidget");
        s04.a aVar = (s04.a) this.f159996f.get(cls.getSimpleName());
        SnsMethodCalculate.markEndTimeMs("component", "com.tencent.mm.plugin.sns.ui.BaseWidget");
        return aVar;
    }

    public boolean l() {
        SnsMethodCalculate.markStartTimeMs("isNeedSetCommitBlockCallback", "com.tencent.mm.plugin.sns.ui.BaseWidget");
        SnsMethodCalculate.markEndTimeMs("isNeedSetCommitBlockCallback", "com.tencent.mm.plugin.sns.ui.BaseWidget");
        return false;
    }

    public void m(com.tencent.mm.plugin.sns.model.h8 h8Var) {
        SnsMethodCalculate.markStartTimeMs("packageGroupInfo", "com.tencent.mm.plugin.sns.ui.BaseWidget");
        h8Var.W(this.f159993c);
        h8Var.z(this.f159991a);
        SnsMethodCalculate.markEndTimeMs("packageGroupInfo", "com.tencent.mm.plugin.sns.ui.BaseWidget");
    }

    public void n(HashSet hashSet) {
        SnsMethodCalculate.markStartTimeMs("registerComponent", "com.tencent.mm.plugin.sns.ui.BaseWidget");
        SnsMethodCalculate.markEndTimeMs("registerComponent", "com.tencent.mm.plugin.sns.ui.BaseWidget");
    }
}
