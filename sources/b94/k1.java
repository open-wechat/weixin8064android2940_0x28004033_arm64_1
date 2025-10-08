package b94;

import android.content.Context;
import com.tencent.mm.R;
import tw4.u7;

/* loaded from: classes.dex */
public final class k1 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f13475d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k1(String str) {
        super(0);
        this.f13475d = str;
    }

    @Override // di5.a
    public Object invoke() {
        String errMsg = this.f13475d;
        kotlin.jvm.internal.o.g(errMsg, "errMsg");
        if (errMsg.length() == 0) {
            errMsg = com.tencent.mm.sdk.platformtools.a3.f181960a.getString(R.string.f49131jz0);
        }
        com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.NativeShowErrorToast", "processPlayError, errorMsg:" + errMsg, null);
        x74.l lVar = x74.l.f421331a;
        Context context = com.tencent.mm.sdk.platformtools.a3.f181960a;
        if (errMsg == null || errMsg.length() == 0) {
            errMsg = context.getString(R.string.h4e);
            kotlin.jvm.internal.o.f(errMsg, "getString(...)");
        }
        u7.m(context, errMsg);
        return oh5.f0.f319900a;
    }
}
