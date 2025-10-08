package p72;

import android.graphics.Bitmap;
import com.tencent.mm.sdk.platformtools.m2;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.c0;
import kotlinx.coroutines.x0;
import oh5.f0;

/* loaded from: classes.dex */
public final class u extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ c0 f325639d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Bitmap f325640e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f325641f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u(c0 c0Var, Bitmap bitmap, String str, Continuation continuation) {
        super(2, continuation);
        this.f325639d = c0Var;
        this.f325640e = bitmap;
        this.f325641f = str;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new u(this.f325639d, this.f325640e, this.f325641f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        u uVar = (u) create((x0) obj, (Continuation) obj2);
        f0 f0Var = f0.f319900a;
        uVar.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        try {
            this.f325639d.f292771d = com.tencent.mm.sdk.platformtools.x.z0(this.f325640e, 80, Bitmap.CompressFormat.JPEG, this.f325641f, true);
        } catch (Exception e16) {
            m2.e("FinderLiveScreenShotShellView", e16.toString(), null);
        }
        return f0.f319900a;
    }
}
