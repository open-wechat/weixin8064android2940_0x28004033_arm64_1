package tw0;

import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.List;
import oh5.f0;

/* loaded from: classes13.dex */
public final class v extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ w f367469d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v(w wVar) {
        super(0);
        this.f367469d = wVar;
    }

    @Override // di5.a
    public Object invoke() {
        w wVar = this.f367469d;
        sw0.a aVar = wVar.f367470e;
        if (aVar != null) {
            String bizUsername = wVar.f367406a;
            List subscribeMsgList = wVar.f367471f;
            kotlin.jvm.internal.o.g(bizUsername, "bizUsername");
            kotlin.jvm.internal.o.g(subscribeMsgList, "subscribeMsgList");
            m2.j("MicroMsg.BrandSubscribeStorageManager", "updateSubscribeMsgUiStatusTimestamp bizUsername: %s, size: %s", bizUsername, Integer.valueOf(((ArrayList) subscribeMsgList).size()));
            ((sw0.h) aVar).b(bizUsername, subscribeMsgList, false, false, false, true);
        }
        sw0.o.f359407a.a(wVar);
        return f0.f319900a;
    }
}
