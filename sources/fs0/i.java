package fs0;

import com.tencent.mm.mj_template.api.MJTemplateSession;
import com.tencent.mm.sdk.platformtools.m2;
import kotlin.jvm.internal.q;
import wq4.gm6;

/* loaded from: classes4.dex */
public final class i extends q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ MJTemplateSession f232994d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(MJTemplateSession mJTemplateSession) {
        super(0);
        this.f232994d = mJTemplateSession;
    }

    @Override // di5.a
    public Object invoke() {
        gm6 gm6Var = new gm6();
        try {
            gm6Var.parseFrom(this.f232994d.f65659d);
        } catch (Exception e16) {
            m2.e("MJTemplate", "parse template info error", e16);
        }
        return gm6Var;
    }
}
