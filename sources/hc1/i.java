package hc1;

import android.os.Parcelable;
import com.tencent.mm.plugin.appbrand.task.ipc.AppBrandLaunchWxaAppInfoNotifyMessage;

/* loaded from: classes8.dex */
public final class i extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f260510d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Parcelable f260511e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(String str, Parcelable parcelable) {
        super(1);
        this.f260510d = str;
        this.f260511e = parcelable;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        com.tencent.luggage.sdk.processes.s it = (com.tencent.luggage.sdk.processes.s) obj;
        kotlin.jvm.internal.o.g(it, "it");
        String str = it.f29200a;
        String str2 = this.f260510d;
        if (ym5.l.c(str, str2)) {
            return new AppBrandLaunchWxaAppInfoNotifyMessage(str2, this.f260511e);
        }
        return null;
    }
}
