package os0;

import com.tencent.maas.instamovie.MJMovieSession;
import com.tencent.maas.instamovie.base.MJError;
import com.tencent.maas.model.MJMusicInfo;
import com.tencent.maas.model.MJTemplateInfo;
import com.tencent.mm.mj_template.maas.uic.MaasSdkUIC;
import java.util.List;
import ls0.l7;

/* loaded from: classes6.dex */
public final class c0 extends kotlin.jvm.internal.q implements di5.q {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ di5.p f321816d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f321817e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ MaasSdkUIC f321818f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ e0 f321819g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c0(di5.p pVar, String str, MaasSdkUIC maasSdkUIC, e0 e0Var) {
        super(3);
        this.f321816d = pVar;
        this.f321817e = str;
        this.f321818f = maasSdkUIC;
        this.f321819g = e0Var;
    }

    @Override // di5.q
    public Object invoke(Object obj, Object obj2, Object obj3) {
        MJMovieSession mJMovieSession;
        MJTemplateInfo currentTemplateInfo;
        MJError mJError = (MJError) obj;
        MJMusicInfo[] mJMusicInfoArr = (MJMusicInfo[]) obj2;
        long jLongValue = ((Number) obj3).longValue();
        di5.p pVar = this.f321816d;
        if (pVar != null) {
            pVar.invoke(mJError, mJMusicInfoArr);
        }
        List listX0 = mJMusicInfoArr != null ? ph5.z.x0(mJMusicInfoArr) : null;
        String templateId = this.f321817e;
        if (listX0 != null) {
            if ((listX0.isEmpty() ^ true ? listX0 : null) != null) {
                this.f321819g.f321850h.put(templateId, listX0);
            }
        }
        MaasSdkUIC maasSdkUIC = this.f321818f;
        l7 l7Var = maasSdkUIC.f65677d;
        boolean zB = kotlin.jvm.internal.o.b(templateId, (l7Var == null || (mJMovieSession = l7Var.f299793a) == null || (currentTemplateInfo = mJMovieSession.getCurrentTemplateInfo()) == null) ? null : currentTemplateInfo.getTemplateID());
        if (zB) {
            maasSdkUIC.f65683m.b(maasSdkUIC.J3());
        }
        ms0.j jVar = ms0.j.f306493a;
        String requestId = String.valueOf(jLongValue);
        kotlin.jvm.internal.o.g(templateId, "templateId");
        kotlin.jvm.internal.o.g(requestId, "requestId");
        ms0.j.f306503k.put(templateId, requestId);
        StringBuilder sb6 = new StringBuilder("onRecommendMusicComplete: templateId:");
        sb6.append(templateId);
        sb6.append(", templateIdMatch:");
        sb6.append(zB);
        sb6.append(", err:");
        sb6.append(mJError != null ? mJError.message : null);
        sb6.append(" recommend size:");
        sb6.append(mJMusicInfoArr != null ? Integer.valueOf(mJMusicInfoArr.length) : null);
        sb6.append(' ');
        com.tencent.mm.sdk.platformtools.m2.j("MaasMultiTemplate.MaasSdkUIC", sb6.toString(), null);
        return oh5.f0.f319900a;
    }
}
