package it3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.util.List;
import java.util.Objects;

/* loaded from: classes6.dex */
public enum m implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f272403d = null;

    static {
        SnsMethodCalculate.markStartTimeMs("$values", "com.tencent.mm.plugin.sns.ad.magicbrush.MagicBrushSclSnsAdFeatureServiceProvider");
        SnsMethodCalculate.markEndTimeMs("$values", "com.tencent.mm.plugin.sns.ad.magicbrush.MagicBrushSclSnsAdFeatureServiceProvider");
    }

    m() {
    }

    public static m valueOf(String str) {
        SnsMethodCalculate.markStartTimeMs("valueOf", "com.tencent.mm.plugin.sns.ad.magicbrush.MagicBrushSclSnsAdFeatureServiceProvider");
        m mVar = (m) Enum.valueOf(m.class, str);
        SnsMethodCalculate.markEndTimeMs("valueOf", "com.tencent.mm.plugin.sns.ad.magicbrush.MagicBrushSclSnsAdFeatureServiceProvider");
        return mVar;
    }

    /* renamed from: values, reason: to resolve conflict with enum method */
    public static m[] valuesCustom() {
        SnsMethodCalculate.markStartTimeMs("values", "com.tencent.mm.plugin.sns.ad.magicbrush.MagicBrushSclSnsAdFeatureServiceProvider");
        m[] mVarArr = (m[]) values().clone();
        SnsMethodCalculate.markEndTimeMs("values", "com.tencent.mm.plugin.sns.ad.magicbrush.MagicBrushSclSnsAdFeatureServiceProvider");
        return mVarArr;
    }

    @Override // zq.q
    public Object get() {
        SnsMethodCalculate.markStartTimeMs("get", "com.tencent.mm.plugin.sns.ad.magicbrush.MagicBrushSclSnsAdFeatureServiceProvider");
        SnsMethodCalculate.markStartTimeMs("get", "com.tencent.mm.plugin.sns.ad.magicbrush.MagicBrushSclSnsAdFeatureServiceProvider");
        Object obj = this.f272403d;
        if (obj == null) {
            synchronized (this) {
                try {
                    obj = this.f272403d;
                    if (obj == null) {
                        SnsMethodCalculate.markStartTimeMs("create", "com.tencent.mm.plugin.sns.ad.magicbrush.MagicBrushSclSnsAdFeatureServiceProvider");
                        j jVar = new j();
                        SnsMethodCalculate.markEndTimeMs("create", "com.tencent.mm.plugin.sns.ad.magicbrush.MagicBrushSclSnsAdFeatureServiceProvider");
                        this.f272403d = jVar;
                        obj = jVar;
                    }
                } catch (Throwable th6) {
                    SnsMethodCalculate.markEndTimeMs("get", "com.tencent.mm.plugin.sns.ad.magicbrush.MagicBrushSclSnsAdFeatureServiceProvider");
                    throw th6;
                }
            }
        }
        j jVar2 = (j) obj;
        SnsMethodCalculate.markEndTimeMs("get", "com.tencent.mm.plugin.sns.ad.magicbrush.MagicBrushSclSnsAdFeatureServiceProvider");
        SnsMethodCalculate.markEndTimeMs("get", "com.tencent.mm.plugin.sns.ad.magicbrush.MagicBrushSclSnsAdFeatureServiceProvider");
        return jVar2;
    }

    @Override // zq.q
    public Object getQualifierAttribute(String str) {
        SnsMethodCalculate.markStartTimeMs("getQualifierAttribute", "com.tencent.mm.plugin.sns.ad.magicbrush.MagicBrushSclSnsAdFeatureServiceProvider");
        str.getClass();
        switch (str) {
            case "dependencies":
                List list = k.f272399a;
                SnsMethodCalculate.markEndTimeMs("getQualifierAttribute", "com.tencent.mm.plugin.sns.ad.magicbrush.MagicBrushSclSnsAdFeatureServiceProvider");
                return list;
            case "onProcess":
                List list2 = l.f272400a;
                SnsMethodCalculate.markEndTimeMs("getQualifierAttribute", "com.tencent.mm.plugin.sns.ad.magicbrush.MagicBrushSclSnsAdFeatureServiceProvider");
                return list2;
            case "creator":
                SnsMethodCalculate.markEndTimeMs("getQualifierAttribute", "com.tencent.mm.plugin.sns.ad.magicbrush.MagicBrushSclSnsAdFeatureServiceProvider");
                return Void.class;
            default:
                SnsMethodCalculate.markEndTimeMs("getQualifierAttribute", "com.tencent.mm.plugin.sns.ad.magicbrush.MagicBrushSclSnsAdFeatureServiceProvider");
                return null;
        }
    }

    @Override // zq.q
    public boolean hasKey(Object obj) {
        SnsMethodCalculate.markStartTimeMs("hasKey", "com.tencent.mm.plugin.sns.ad.magicbrush.MagicBrushSclSnsAdFeatureServiceProvider");
        if (Objects.equals(obj, cv4.a.ON_SPLASH)) {
            SnsMethodCalculate.markEndTimeMs("hasKey", "com.tencent.mm.plugin.sns.ad.magicbrush.MagicBrushSclSnsAdFeatureServiceProvider");
            return true;
        }
        SnsMethodCalculate.markEndTimeMs("hasKey", "com.tencent.mm.plugin.sns.ad.magicbrush.MagicBrushSclSnsAdFeatureServiceProvider");
        return false;
    }

    @Override // zq.q
    public boolean hasNoKeys() {
        SnsMethodCalculate.markStartTimeMs("hasNoKeys", "com.tencent.mm.plugin.sns.ad.magicbrush.MagicBrushSclSnsAdFeatureServiceProvider");
        SnsMethodCalculate.markEndTimeMs("hasNoKeys", "com.tencent.mm.plugin.sns.ad.magicbrush.MagicBrushSclSnsAdFeatureServiceProvider");
        return false;
    }

    @Override // java.lang.Enum
    public String toString() {
        SnsMethodCalculate.markStartTimeMs("toString", "com.tencent.mm.plugin.sns.ad.magicbrush.MagicBrushSclSnsAdFeatureServiceProvider");
        String strConcat = "provider ".concat(j.class.getName());
        SnsMethodCalculate.markEndTimeMs("toString", "com.tencent.mm.plugin.sns.ad.magicbrush.MagicBrushSclSnsAdFeatureServiceProvider");
        return strConcat;
    }
}
