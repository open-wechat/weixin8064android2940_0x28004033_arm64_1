package av;

import com.tencent.mm.plugin.webview.ui.tools.newjsapi.f9;
import com.tencent.pigeon.biz.BizImagePreviewActionResult;
import yt.e3;

/* loaded from: classes11.dex */
public final class t1 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ e3 f9481d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t1(e3 e3Var) {
        super(1);
        this.f9481d = e3Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        com.tencent.mm.ipcinvoker.r rVar;
        BizImagePreviewActionResult ret = (BizImagePreviewActionResult) obj;
        kotlin.jvm.internal.o.g(ret, "ret");
        e3 e3Var = this.f9481d;
        if (e3Var != null && (rVar = ((f9) e3Var).f175973a) != null) {
            rVar.a(ret.toList());
        }
        return oh5.f0.f319900a;
    }
}
