package gw;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.widget.dialog.m3;
import kotlin.Result;
import kotlinx.coroutines.q;

/* loaded from: classes7.dex */
public final class c implements m3 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ e f256431a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ m3 f256432b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ q f256433c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f256434d;

    public c(e eVar, m3 m3Var, q qVar, Object obj) {
        this.f256431a = eVar;
        this.f256432b = m3Var;
        this.f256433c = qVar;
        this.f256434d = obj;
    }

    @Override // com.tencent.mm.ui.widget.dialog.m3
    public final void dismiss() {
        if (this.f256431a.f256437b) {
            return;
        }
        m3 m3Var = this.f256432b;
        if (m3Var != null) {
            m3Var.dismiss();
        }
        try {
            q qVar = this.f256433c;
            Result.Companion companion = Result.INSTANCE;
            qVar.resumeWith(Result.m311constructorimpl(this.f256434d));
        } catch (Throwable th6) {
            m2.n("MicroMsg.ChatBotHalfScreenDialog", th6, "[-] fail to resume cont.", new Object[0]);
        }
    }
}
