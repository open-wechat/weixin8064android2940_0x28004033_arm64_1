package k21;

import com.tencent.mm.plugin.appbrand.custom_loading.CustomLoadingUtil$NeedHistoryListMessage;

/* loaded from: classes8.dex */
public final class s extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f285796d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f285797e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s(int i16, String str) {
        super(1);
        this.f285796d = i16;
        this.f285797e = str;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        com.tencent.luggage.sdk.processes.s record = (com.tencent.luggage.sdk.processes.s) obj;
        kotlin.jvm.internal.o.g(record, "record");
        if (record.f29201b != this.f285796d) {
            return null;
        }
        return new CustomLoadingUtil$NeedHistoryListMessage(this.f285797e);
    }
}
