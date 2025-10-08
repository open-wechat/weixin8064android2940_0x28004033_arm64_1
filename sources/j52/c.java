package j52;

import kotlin.Result;
import org.json.JSONException;

/* loaded from: classes.dex */
public final class c implements com.tencent.mm.ui.widget.dialog.m3 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ kotlinx.coroutines.q f276924a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.c0 f276925b;

    public c(kotlinx.coroutines.q qVar, kotlin.jvm.internal.c0 c0Var) {
        this.f276924a = qVar;
        this.f276925b = c0Var;
    }

    @Override // com.tencent.mm.ui.widget.dialog.m3
    public final void dismiss() throws JSONException {
        m.f277097a.d("153");
        Result.Companion companion = Result.INSTANCE;
        this.f276924a.resumeWith(Result.m311constructorimpl(Boolean.valueOf(this.f276925b.f292771d)));
    }
}
