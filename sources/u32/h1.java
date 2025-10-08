package u32;

import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes3.dex */
public final class h1 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ h52.n f369349d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f369350e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h1(h52.n nVar, String str) {
        super(0);
        this.f369349d = nVar;
        this.f369350e = str;
    }

    @Override // di5.a
    public Object invoke() {
        boolean zBooleanValue;
        h52.n nVar = this.f369349d;
        nVar.getClass();
        String curFilename = this.f369350e;
        kotlin.jvm.internal.o.g(curFilename, "curFilename");
        ConcurrentHashMap concurrentHashMap = nVar.f259140c;
        try {
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.m("FinderCommentImageMenuData", "", e16);
        }
        if (concurrentHashMap.containsKey(curFilename)) {
            Object obj = concurrentHashMap.get(curFilename);
            kotlin.jvm.internal.o.d(obj);
            zBooleanValue = ((Boolean) obj).booleanValue();
        } else {
            zBooleanValue = false;
        }
        com.tencent.mm.sdk.platformtools.m2.j("FinderCommentImageMenuData", "isCurrentImgCanShowTransEntrance:" + zBooleanValue, null);
        return Boolean.valueOf(zBooleanValue);
    }
}
