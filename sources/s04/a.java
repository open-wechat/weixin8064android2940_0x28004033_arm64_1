package s04;

import android.os.Bundle;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.plugin.sns.ui.n1;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.MMActivity;
import java.util.ArrayList;
import kotlin.jvm.internal.o;

/* loaded from: classes4.dex */
public abstract class a {

    /* renamed from: a */
    public final b f351375a;

    /* renamed from: b */
    public final String f351376b;

    /* renamed from: c */
    public boolean f351377c;

    public a(b pcContext) {
        o.g(pcContext, "pcContext");
        this.f351375a = pcContext;
        this.f351376b = d();
    }

    public final a a(Class clazz) {
        SnsMethodCalculate.markStartTimeMs("component", "com.tencent.mm.plugin.sns.ui.widget.component.BasicWidgetComponent");
        o.g(clazz, "clazz");
        a aVarK = ((n1) this.f351375a).k(clazz);
        SnsMethodCalculate.markEndTimeMs("component", "com.tencent.mm.plugin.sns.ui.widget.component.BasicWidgetComponent");
        return aVarK;
    }

    public ArrayList b() {
        SnsMethodCalculate.markStartTimeMs("dependComponents", "com.tencent.mm.plugin.sns.ui.widget.component.BasicWidgetComponent");
        ArrayList arrayList = new ArrayList();
        SnsMethodCalculate.markEndTimeMs("dependComponents", "com.tencent.mm.plugin.sns.ui.widget.component.BasicWidgetComponent");
        return arrayList;
    }

    public final MMActivity c() {
        SnsMethodCalculate.markStartTimeMs("getContext", "com.tencent.mm.plugin.sns.ui.widget.component.BasicWidgetComponent");
        n1 n1Var = (n1) this.f351375a;
        n1Var.getClass();
        SnsMethodCalculate.markStartTimeMs("getContext", "com.tencent.mm.plugin.sns.ui.BaseWidget");
        SnsMethodCalculate.markEndTimeMs("getContext", "com.tencent.mm.plugin.sns.ui.BaseWidget");
        MMActivity mMActivity = n1Var.f159994d;
        o.e(mMActivity, "null cannot be cast to non-null type com.tencent.mm.ui.MMActivity");
        SnsMethodCalculate.markEndTimeMs("getContext", "com.tencent.mm.plugin.sns.ui.widget.component.BasicWidgetComponent");
        return mMActivity;
    }

    public abstract String d();

    public final void e(String msg) {
        SnsMethodCalculate.markStartTimeMs("logE", "com.tencent.mm.plugin.sns.ui.widget.component.BasicWidgetComponent");
        o.g(msg, "msg");
        m2.e(this.f351376b, hashCode() + " >> " + msg, null);
        SnsMethodCalculate.markEndTimeMs("logE", "com.tencent.mm.plugin.sns.ui.widget.component.BasicWidgetComponent");
    }

    public final void f(String msg) {
        SnsMethodCalculate.markStartTimeMs("logI", "com.tencent.mm.plugin.sns.ui.widget.component.BasicWidgetComponent");
        o.g(msg, "msg");
        m2.j(this.f351376b, hashCode() + " >> " + msg, null);
        SnsMethodCalculate.markEndTimeMs("logI", "com.tencent.mm.plugin.sns.ui.widget.component.BasicWidgetComponent");
    }

    public final void g(String msg) {
        SnsMethodCalculate.markStartTimeMs("logW", "com.tencent.mm.plugin.sns.ui.widget.component.BasicWidgetComponent");
        o.g(msg, "msg");
        m2.s(this.f351376b, hashCode() + " >> " + msg, null);
        SnsMethodCalculate.markEndTimeMs("logW", "com.tencent.mm.plugin.sns.ui.widget.component.BasicWidgetComponent");
    }

    public boolean h(Bundle bundle) {
        SnsMethodCalculate.markStartTimeMs("onCreate", "com.tencent.mm.plugin.sns.ui.widget.component.BasicWidgetComponent");
        if (this.f351377c) {
            g("isCreated");
            SnsMethodCalculate.markEndTimeMs("onCreate", "com.tencent.mm.plugin.sns.ui.widget.component.BasicWidgetComponent");
            return false;
        }
        this.f351377c = true;
        for (a aVar : b()) {
            if (!aVar.f351377c) {
                aVar.h(bundle);
            }
        }
        f("onCreate");
        SnsMethodCalculate.markEndTimeMs("onCreate", "com.tencent.mm.plugin.sns.ui.widget.component.BasicWidgetComponent");
        return true;
    }

    public void i() {
        SnsMethodCalculate.markStartTimeMs("onDestroy", "com.tencent.mm.plugin.sns.ui.widget.component.BasicWidgetComponent");
        this.f351377c = false;
        f("onDestroy");
        SnsMethodCalculate.markEndTimeMs("onDestroy", "com.tencent.mm.plugin.sns.ui.widget.component.BasicWidgetComponent");
    }
}
