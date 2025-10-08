package uv3;

import bv3.b0;
import com.tencent.mm.plugin.sns.storage.c1;
import com.tencent.mm.plugin.sns.storage.n0;
import com.tencent.mm.plugin.sns.storage.o1;
import com.tencent.mm.plugin.sns.storage.t0;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.Map;
import ki5.v;
import kotlin.jvm.internal.i0;
import kotlin.jvm.internal.o;
import kotlin.jvm.internal.u;

/* loaded from: classes4.dex */
public final class e {

    /* renamed from: a, reason: collision with root package name */
    public final c1 f376275a;

    /* renamed from: b, reason: collision with root package name */
    public final c1 f376276b;

    /* renamed from: c, reason: collision with root package name */
    public final c1 f376277c;

    /* renamed from: d, reason: collision with root package name */
    public final c1 f376278d;

    /* renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ v[] f376274f = {i0.d(new u(e.class, "unreadStateImageUrl", "getUnreadStateImageUrl()Ljava/lang/String;", 0)), i0.d(new u(e.class, "unreadStateDarkImageUrl", "getUnreadStateDarkImageUrl()Ljava/lang/String;", 0)), i0.d(new u(e.class, "readStateImageUrl", "getReadStateImageUrl()Ljava/lang/String;", 0)), i0.d(new u(e.class, "readStateDarkImageUrl", "getReadStateDarkImageUrl()Ljava/lang/String;", 0))};

    /* renamed from: e, reason: collision with root package name */
    public static final d f376273e = new d(null);

    public e() {
        int i16 = t0.f156398a;
        o1[] o1VarArr = o1.f156350d;
        this.f376275a = new n0();
        this.f376276b = new n0();
        this.f376277c = new n0();
        this.f376278d = new n0();
    }

    public static final e a(Map values, String prefKey) {
        SnsMethodCalculate.markStartTimeMs("parse", "com.tencent.mm.plugin.sns.ad.widget.nickname.AdHeadStateInfo");
        f376273e.getClass();
        SnsMethodCalculate.markStartTimeMs("parse", "com.tencent.mm.plugin.sns.ad.widget.nickname.AdHeadStateInfo$Companion");
        o.g(values, "values");
        o.g(prefKey, "prefKey");
        e eVar = null;
        if (b0.c(values) || x8.K0(prefKey) || !values.containsKey(prefKey)) {
            SnsMethodCalculate.markEndTimeMs("parse", "com.tencent.mm.plugin.sns.ad.widget.nickname.AdHeadStateInfo$Companion");
        } else {
            eVar = new e();
            String str = (String) values.get(prefKey.concat(".unreadStateImageUrl"));
            if (str == null) {
                str = "";
            }
            SnsMethodCalculate.markStartTimeMs("setUnreadStateImageUrl", "com.tencent.mm.plugin.sns.ad.widget.nickname.AdHeadStateInfo");
            c1 c1Var = eVar.f376275a;
            v[] vVarArr = f376274f;
            ((n0) c1Var).b(eVar, vVarArr[0], str);
            SnsMethodCalculate.markEndTimeMs("setUnreadStateImageUrl", "com.tencent.mm.plugin.sns.ad.widget.nickname.AdHeadStateInfo");
            String str2 = (String) values.get(prefKey.concat(".unreadStateDarkImageUrl"));
            if (str2 == null) {
                str2 = "";
            }
            SnsMethodCalculate.markStartTimeMs("setUnreadStateDarkImageUrl", "com.tencent.mm.plugin.sns.ad.widget.nickname.AdHeadStateInfo");
            ((n0) eVar.f376276b).b(eVar, vVarArr[1], str2);
            SnsMethodCalculate.markEndTimeMs("setUnreadStateDarkImageUrl", "com.tencent.mm.plugin.sns.ad.widget.nickname.AdHeadStateInfo");
            String str3 = (String) values.get(prefKey.concat(".readStateImageUrl"));
            if (str3 == null) {
                str3 = "";
            }
            SnsMethodCalculate.markStartTimeMs("setReadStateImageUrl", "com.tencent.mm.plugin.sns.ad.widget.nickname.AdHeadStateInfo");
            ((n0) eVar.f376277c).b(eVar, vVarArr[2], str3);
            SnsMethodCalculate.markEndTimeMs("setReadStateImageUrl", "com.tencent.mm.plugin.sns.ad.widget.nickname.AdHeadStateInfo");
            String str4 = (String) values.get(prefKey.concat(".readStateDarkImageUrl"));
            String str5 = str4 != null ? str4 : "";
            SnsMethodCalculate.markStartTimeMs("setReadStateDarkImageUrl", "com.tencent.mm.plugin.sns.ad.widget.nickname.AdHeadStateInfo");
            ((n0) eVar.f376278d).b(eVar, vVarArr[3], str5);
            SnsMethodCalculate.markEndTimeMs("setReadStateDarkImageUrl", "com.tencent.mm.plugin.sns.ad.widget.nickname.AdHeadStateInfo");
            SnsMethodCalculate.markEndTimeMs("parse", "com.tencent.mm.plugin.sns.ad.widget.nickname.AdHeadStateInfo$Companion");
        }
        SnsMethodCalculate.markEndTimeMs("parse", "com.tencent.mm.plugin.sns.ad.widget.nickname.AdHeadStateInfo");
        return eVar;
    }
}
