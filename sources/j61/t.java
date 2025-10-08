package j61;

import android.app.Activity;
import android.content.Context;
import com.tencent.mm.ipcinvoker.type.IPCBoolean;
import com.tencent.mm.plugin.appbrand.jsapi.page.JsApiNavigateToWC$LaunchArgs;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import java.lang.ref.WeakReference;

/* loaded from: classes6.dex */
public final class t extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ JsApiNavigateToWC$LaunchArgs f277581d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.ipcinvoker.r f277582e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t(JsApiNavigateToWC$LaunchArgs jsApiNavigateToWC$LaunchArgs, com.tencent.mm.ipcinvoker.r rVar) {
        super(0);
        this.f277581d = jsApiNavigateToWC$LaunchArgs;
        this.f277582e = rVar;
    }

    @Override // di5.a
    public Object invoke() {
        WeakReference weakReferenceK = com.tencent.mm.app.x.k();
        Activity activity = weakReferenceK != null ? (Activity) weakReferenceK.get() : null;
        Activity activity2 = (Activity) com.tencent.mm.app.x.INSTANCE.f51243h.get();
        Context context = activity != null ? activity : activity2 != null ? activity2 : a3.f181960a;
        m2.s("MicroMsg.JsApiNavigateToWC", "halfRestartAppBrandImpl ipc topActivity=" + activity + ", foregroundActivity=" + activity2, null);
        s sVar = a0.f277467g;
        kotlin.jvm.internal.o.d(context);
        s.a(sVar, context, this.f277581d);
        com.tencent.mm.ipcinvoker.r rVar = this.f277582e;
        if (rVar != null) {
            rVar.a(new IPCBoolean(true));
        }
        return oh5.f0.f319900a;
    }
}
