package tv0;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.da;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.Map;
import pp2.h4;
import wq4.s12;

/* loaded from: classes4.dex */
public final class h implements u {

    /* renamed from: a, reason: collision with root package name */
    public s12 f367123a = new s12();

    @Override // tv0.u
    public String a() {
        SnsMethodCalculate.markStartTimeMs("makeContent", "com.tencent.mm.modelsns.SnsFinderShareLive");
        String strC = h4.c(b());
        kotlin.jvm.internal.o.f(strC, "makeContent(...)");
        SnsMethodCalculate.markEndTimeMs("makeContent", "com.tencent.mm.modelsns.SnsFinderShareLive");
        return strC;
    }

    public s12 b() {
        SnsMethodCalculate.markStartTimeMs("getShareLive", "com.tencent.mm.modelsns.SnsFinderShareLive");
        s12 s12Var = this.f367123a;
        SnsMethodCalculate.markEndTimeMs("getShareLive", "com.tencent.mm.modelsns.SnsFinderShareLive");
        return s12Var;
    }

    public String c() {
        SnsMethodCalculate.markStartTimeMs("makeFestivalContent", "com.tencent.mm.modelsns.SnsFinderShareLive");
        s12 s12VarB = b();
        StringBuilder sb6 = new StringBuilder();
        if (s12VarB != null) {
            try {
                if (!x8.K0(s12VarB.getString(0))) {
                    sb6.append("<SpringFinderLive>");
                    sb6.append("<finderLiveID>");
                    sb6.append(s12VarB.getString(0));
                    sb6.append("</finderLiveID>");
                    sb6.append("<finderUsername>");
                    sb6.append(x8.p(s12VarB.getString(1)));
                    sb6.append("</finderUsername>");
                    sb6.append("<finderObjectID>");
                    sb6.append(s12VarB.getString(2));
                    sb6.append("</finderObjectID>");
                    sb6.append("<nickname>");
                    sb6.append(da.a(s12VarB.getString(3)));
                    sb6.append("</nickname>");
                    sb6.append("<finderNonceID>");
                    sb6.append(x8.p(s12VarB.getString(12)));
                    sb6.append("</finderNonceID>");
                    sb6.append("<liveStatus>");
                    sb6.append(da.a(s12VarB.getInteger(13) + ""));
                    sb6.append("</liveStatus>");
                    sb6.append("<headUrl>");
                    sb6.append(da.a(s12VarB.getString(11)));
                    sb6.append("</headUrl>");
                    sb6.append("<media>");
                    sb6.append("<coverUrl>");
                    sb6.append(da.a(s12VarB.getString(5)));
                    sb6.append("</coverUrl>");
                    sb6.append("<width>");
                    sb6.append(s12VarB.getFloat(6));
                    sb6.append("</width>");
                    sb6.append("<height>");
                    sb6.append(s12VarB.getFloat(7));
                    sb6.append("</height>");
                    sb6.append("</media>");
                    sb6.append("</SpringFinderLive>");
                }
            } catch (Exception e16) {
                m2.e("MicroMsg.FinderShareParser", "make content error! %s", e16.getMessage());
            }
        }
        String string = sb6.toString();
        kotlin.jvm.internal.o.f(string, "makeFestivalContent(...)");
        SnsMethodCalculate.markEndTimeMs("makeFestivalContent", "com.tencent.mm.modelsns.SnsFinderShareLive");
        return string;
    }

    public void d(String str, Map map) {
        SnsMethodCalculate.markStartTimeMs("parseContent", "com.tencent.mm.modelsns.SnsFinderShareLive");
        e(h4.m(str, map));
        SnsMethodCalculate.markEndTimeMs("parseContent", "com.tencent.mm.modelsns.SnsFinderShareLive");
    }

    public void e(s12 s12Var) {
        SnsMethodCalculate.markStartTimeMs("setShareLive", "com.tencent.mm.modelsns.SnsFinderShareLive");
        kotlin.jvm.internal.o.g(s12Var, "<set-?>");
        this.f367123a = s12Var;
        SnsMethodCalculate.markEndTimeMs("setShareLive", "com.tencent.mm.modelsns.SnsFinderShareLive");
    }
}
