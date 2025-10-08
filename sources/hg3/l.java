package hg3;

import com.tencent.mm.plugin.profile.ui.tab.data.BizProfileDataFetcher;
import java.util.List;
import oh5.f0;
import wq4.ts0;

/* loaded from: classes13.dex */
public final class l extends kotlin.jvm.internal.q implements di5.u {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ BizProfileDataFetcher f261487d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f261488e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(BizProfileDataFetcher bizProfileDataFetcher, boolean z16) {
        super(7);
        this.f261487d = bizProfileDataFetcher;
        this.f261488e = z16;
    }

    @Override // di5.u
    public Object K(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, Object obj7) {
        List audioList = (List) obj;
        int iIntValue = ((Number) obj2).intValue();
        boolean zBooleanValue = ((Boolean) obj3).booleanValue();
        kotlin.jvm.internal.o.g(audioList, "audioList");
        this.f261487d.f145198p.setValue(new i(audioList, iIntValue, Boolean.valueOf(zBooleanValue), (Integer) obj4, (com.tencent.mm.protobuf.g) obj5, (byte[]) obj6, (ts0) obj7, this.f261488e));
        return f0.f319900a;
    }
}
