package pa0;

import gf5.dc0;

/* loaded from: classes3.dex */
public final class j4 extends kotlin.jvm.internal.q implements di5.q {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ di5.q f325992d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j4(di5.q qVar) {
        super(3);
        this.f325992d = qVar;
    }

    @Override // di5.q
    public Object invoke(Object obj, Object obj2, Object obj3) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        String errorMsg = (String) obj2;
        dc0 playItem = (dc0) obj3;
        kotlin.jvm.internal.o.g(errorMsg, "errorMsg");
        kotlin.jvm.internal.o.g(playItem, "playItem");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TingUtilService", "fetchMusicPlayItem result, succeed:" + zBooleanValue + ", errorMsg:" + errorMsg + ", playItem.url:" + playItem.getUrl(), null);
        String url = playItem.getUrl();
        boolean z16 = false;
        if (url != null) {
            if (url.length() > 0) {
                z16 = true;
            }
        }
        di5.q qVar = this.f325992d;
        if (z16) {
            qVar.invoke(Boolean.TRUE, errorMsg, playItem);
        } else {
            qVar.invoke(Boolean.FALSE, "cpp fetch play item fail", null);
        }
        return oh5.f0.f319900a;
    }
}
