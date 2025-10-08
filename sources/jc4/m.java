package jc4;

import android.content.Context;
import android.content.pm.PackageManager;
import com.tencent.mm.plugin.vlog.ui.video.EditorVideoCompositionPluginLayout;
import java.security.NoSuchAlgorithmException;
import kk3.j0;
import kk3.l0;
import kk3.o0;
import kk3.u0;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;

/* loaded from: classes4.dex */
public final class m extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ EditorVideoCompositionPluginLayout f279209d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f279210e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ o0 f279211f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Integer f279212g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ di5.l f279213h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m(EditorVideoCompositionPluginLayout editorVideoCompositionPluginLayout, String str, o0 o0Var, Integer num, di5.l lVar, Continuation continuation) {
        super(2, continuation);
        this.f279209d = editorVideoCompositionPluginLayout;
        this.f279210e = str;
        this.f279211f = o0Var;
        this.f279212g = num;
        this.f279213h = lVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new m(this.f279209d, this.f279210e, this.f279211f, this.f279212g, this.f279213h, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) throws PackageManager.NameNotFoundException, NoSuchAlgorithmException {
        m mVar = (m) create((x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        mVar.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) throws PackageManager.NameNotFoundException, NoSuchAlgorithmException {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        u0 u0Var = u0.f291005a;
        EditorVideoCompositionPluginLayout editorVideoCompositionPluginLayout = this.f279209d;
        Context context = editorVideoCompositionPluginLayout.getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        u0Var.f(context, new l(editorVideoCompositionPluginLayout, null), this.f279210e, j0.f290940a.b(), new l0(null, editorVideoCompositionPluginLayout.M, this.f279211f, null, this.f279212g, 9, null), this.f279213h);
        return oh5.f0.f319900a;
    }
}
