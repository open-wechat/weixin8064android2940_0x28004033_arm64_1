package xq2;

import android.app.Activity;
import android.content.Intent;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;

/* loaded from: classes.dex */
public final class h extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Activity f426993d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f426994e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(Activity activity, String str, Continuation continuation) {
        super(2, continuation);
        this.f426993d = activity;
        this.f426994e = str;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new h(this.f426993d, this.f426994e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        h hVar = (h) create((x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        hVar.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        Activity activity = this.f426993d;
        if (activity != null) {
            Intent intent = new Intent();
            intent.putExtra("rawUrl", this.f426994e);
            intent.putExtra("forceHideShare", true);
            oq4.l.j(activity, "webview", ".ui.tools.WebViewUI", intent.putExtra("convertActivityFromTranslucent", true), null);
        }
        return oh5.f0.f319900a;
    }
}
