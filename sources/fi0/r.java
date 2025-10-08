package fi0;

import android.app.Activity;
import android.content.Intent;
import android.media.projection.MediaProjectionManager;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.MMFragmentActivity;
import com.tencent.mm.ui.tc;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.h0;
import kotlinx.coroutines.x0;
import oh5.f0;

/* loaded from: classes9.dex */
public final class r extends vh5.l implements di5.p {

    /* renamed from: d */
    public Object f229498d;

    /* renamed from: e */
    public Object f229499e;

    /* renamed from: f */
    public int f229500f;

    /* renamed from: g */
    public final /* synthetic */ h0 f229501g;

    /* renamed from: h */
    public final /* synthetic */ Activity f229502h;

    /* renamed from: i */
    public final /* synthetic */ boolean f229503i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r(h0 h0Var, Activity activity, boolean z16, Continuation continuation) {
        super(2, continuation);
        this.f229501g = h0Var;
        this.f229502h = activity;
        this.f229503i = z16;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new r(this.f229501g, this.f229502h, this.f229503i, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((r) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        h0 h0Var;
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f229500f;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            Activity activity = this.f229502h;
            this.f229498d = activity;
            h0 h0Var2 = this.f229501g;
            this.f229499e = h0Var2;
            this.f229500f = 1;
            kotlinx.coroutines.r rVar = new kotlinx.coroutines.r(uh5.f.b(this), 1);
            rVar.j();
            us4.n nVar = new us4.n(rVar);
            MMFragmentActivity mMFragmentActivity = (MMFragmentActivity) activity;
            Object systemService = mMFragmentActivity.getSystemService("media_projection");
            kotlin.jvm.internal.o.e(systemService, "null cannot be cast to non-null type android.media.projection.MediaProjectionManager");
            Intent intentCreateScreenCaptureIntent = ((MediaProjectionManager) systemService).createScreenCaptureIntent();
            kotlin.jvm.internal.o.f(intentCreateScreenCaptureIntent, "createScreenCaptureIntent(...)");
            m2.j("FinderLiveScreenRecordHelper", "#requestPermission start activity now", null);
            ((tc) mMFragmentActivity.startActivityForResult(intentCreateScreenCaptureIntent)).f196675a = new q(this.f229503i, nVar);
            obj = rVar.i();
            if (obj == aVar) {
                return aVar;
            }
            h0Var = h0Var2;
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            h0Var = (h0) this.f229499e;
            ResultKt.throwOnFailure(obj);
        }
        h0Var.f292782d = obj;
        return f0.f319900a;
    }
}
