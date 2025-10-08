package gu;

import com.tencent.mm.feature.brandecs.FlutterBrandEcsPlugin;
import kotlin.Result;

/* loaded from: classes.dex */
public final class l3 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FlutterBrandEcsPlugin f255964d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f255965e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l3(FlutterBrandEcsPlugin flutterBrandEcsPlugin, String str) {
        super(1);
        this.f255964d = flutterBrandEcsPlugin;
        this.f255965e = str;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        Object value = ((Result) obj).getValue();
        boolean zM318isSuccessimpl = Result.m318isSuccessimpl(value);
        String str = this.f255965e;
        FlutterBrandEcsPlugin flutterBrandEcsPlugin = this.f255964d;
        if (zM318isSuccessimpl) {
            com.tencent.mm.sdk.platformtools.m2.j(flutterBrandEcsPlugin.f62086d, "onDeleteUserListener, username = " + str + " success", null);
        } else {
            Throwable thM314exceptionOrNullimpl = Result.m314exceptionOrNullimpl(value);
            com.tencent.mm.sdk.platformtools.m2.e(flutterBrandEcsPlugin.f62086d, "onDeleteUserListener, username = " + str + " failed error: " + thM314exceptionOrNullimpl, null);
        }
        return oh5.f0.f319900a;
    }
}
