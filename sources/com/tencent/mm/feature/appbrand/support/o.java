package com.tencent.mm.feature.appbrand.support;

import android.os.Parcelable;
import com.tencent.luggage.sdk.launching.OnWXAppResultXPCWrapper;
import com.tencent.mm.ipcinvoker.type.IPCBoolean;
import com.tencent.mm.plugin.appbrand.event.StartActivityFromAppBrandEvent;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\t\u001a\u00020\u00062\u000e\u0010\u0002\u001a\n \u0001*\u0004\u0018\u00010\u00000\u00002*\u0010\u0005\u001a&\u0012\f\u0012\n \u0001*\u0004\u0018\u00010\u00040\u0004 \u0001*\u0012\u0012\f\u0012\n \u0001*\u0004\u0018\u00010\u00040\u0004\u0018\u00010\u00030\u0003H\n\u00a2\u0006\u0004\b\u0007\u0010\b"}, d2 = {"Lcom/tencent/luggage/sdk/launching/OnWXAppResultXPCWrapper$SafeParcelableWrapper;", "kotlin.jvm.PlatformType", "wrap", "Lcom/tencent/mm/ipcinvoker/r;", "Lcom/tencent/mm/ipcinvoker/type/IPCBoolean;", "callback", "Loh5/f0;", "invoke", "(Lcom/tencent/luggage/sdk/launching/OnWXAppResultXPCWrapper$SafeParcelableWrapper;Lcom/tencent/mm/ipcinvoker/r;)V", "<anonymous>"}, k = 3, mv = {1, 9, 0})
/* loaded from: classes8.dex */
final class o<InputType, ResultType> implements com.tencent.mm.ipcinvoker.i {

    /* renamed from: d, reason: collision with root package name */
    public static final o f61992d = new o();

    @Override // com.tencent.mm.ipcinvoker.j
    public void invoke(Object obj, com.tencent.mm.ipcinvoker.r rVar) {
        Parcelable parcelable = ((OnWXAppResultXPCWrapper.SafeParcelableWrapper) obj).f29124d;
        StartActivityFromAppBrandEvent startActivityFromAppBrandEvent = parcelable instanceof StartActivityFromAppBrandEvent ? (StartActivityFromAppBrandEvent) parcelable : null;
        if (startActivityFromAppBrandEvent != null) {
            startActivityFromAppBrandEvent.e();
        }
        if (rVar != null) {
            rVar.a(new IPCBoolean(startActivityFromAppBrandEvent != null ? startActivityFromAppBrandEvent.f73595h : false));
        }
    }
}
