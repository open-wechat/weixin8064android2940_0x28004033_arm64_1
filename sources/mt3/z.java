package mt3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlinx.coroutines.flow.g3;
import kotlinx.coroutines.flow.h3;
import kotlinx.coroutines.flow.i2;

/* loaded from: classes4.dex */
public abstract class z {

    /* renamed from: a, reason: collision with root package name */
    public final Map f306882a = new LinkedHashMap();

    /* renamed from: b, reason: collision with root package name */
    public final Map f306883b = new LinkedHashMap();

    /* renamed from: c, reason: collision with root package name */
    public final String f306884c = "AdModelManager";

    public void a(Object obj, Object obj2) {
        SnsMethodCalculate.markStartTimeMs("applyModelChange", "com.tencent.mm.plugin.sns.ad.model.AdModelManager");
        m2.j(d(), "apply k=" + obj + " model=" + obj2, null);
        ((g3) ((i2) e(obj))).i(obj2);
        SnsMethodCalculate.markEndTimeMs("applyModelChange", "com.tencent.mm.plugin.sns.ad.model.AdModelManager");
    }

    public void b() {
        SnsMethodCalculate.markStartTimeMs("clear", "com.tencent.mm.plugin.sns.ad.model.AdModelManager");
        SnsMethodCalculate.markEndTimeMs("clear", "com.tencent.mm.plugin.sns.ad.model.AdModelManager");
    }

    public Object c(Object obj) {
        Object value;
        SnsMethodCalculate.markStartTimeMs("currentModel", "com.tencent.mm.plugin.sns.ad.model.AdModelManager");
        synchronized (this.f306882a) {
            try {
                i2 i2Var = (i2) ((LinkedHashMap) this.f306882a).get(obj);
                value = i2Var != null ? ((g3) i2Var).getValue() : null;
            } catch (Throwable th6) {
                SnsMethodCalculate.markEndTimeMs("currentModel", "com.tencent.mm.plugin.sns.ad.model.AdModelManager");
                throw th6;
            }
        }
        SnsMethodCalculate.markEndTimeMs("currentModel", "com.tencent.mm.plugin.sns.ad.model.AdModelManager");
        return value;
    }

    public String d() {
        SnsMethodCalculate.markStartTimeMs("getTAG", "com.tencent.mm.plugin.sns.ad.model.AdModelManager");
        SnsMethodCalculate.markEndTimeMs("getTAG", "com.tencent.mm.plugin.sns.ad.model.AdModelManager");
        return this.f306884c;
    }

    public kotlinx.coroutines.flow.j e(Object obj) {
        i2 i2VarA;
        SnsMethodCalculate.markStartTimeMs("observeModelChange", "com.tencent.mm.plugin.sns.ad.model.AdModelManager");
        synchronized (this.f306882a) {
            try {
                i2VarA = (i2) ((LinkedHashMap) this.f306882a).get(obj);
                if (i2VarA == null) {
                    i2VarA = h3.a(null);
                    this.f306882a.put(obj, i2VarA);
                }
            } catch (Throwable th6) {
                SnsMethodCalculate.markEndTimeMs("observeModelChange", "com.tencent.mm.plugin.sns.ad.model.AdModelManager");
                throw th6;
            }
        }
        SnsMethodCalculate.markEndTimeMs("observeModelChange", "com.tencent.mm.plugin.sns.ad.model.AdModelManager");
        return i2VarA;
    }

    public final kotlinx.coroutines.sync.d f(Object obj) {
        kotlinx.coroutines.sync.d dVarA;
        SnsMethodCalculate.markStartTimeMs("obtainMutex", "com.tencent.mm.plugin.sns.ad.model.AdModelManager");
        synchronized (this.f306883b) {
            try {
                dVarA = (kotlinx.coroutines.sync.d) ((LinkedHashMap) this.f306883b).get(obj);
                if (dVarA == null) {
                    dVarA = kotlinx.coroutines.sync.l.a(false, 1, null);
                    this.f306883b.put(obj, dVarA);
                }
            } catch (Throwable th6) {
                SnsMethodCalculate.markEndTimeMs("obtainMutex", "com.tencent.mm.plugin.sns.ad.model.AdModelManager");
                throw th6;
            }
        }
        SnsMethodCalculate.markEndTimeMs("obtainMutex", "com.tencent.mm.plugin.sns.ad.model.AdModelManager");
        return dVarA;
    }
}
