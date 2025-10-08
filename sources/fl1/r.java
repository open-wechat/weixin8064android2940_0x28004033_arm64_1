package fl1;

import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import ph5.n0;

/* loaded from: classes.dex */
public final class r extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public static final r f231304d = new r();

    public r() {
        super(0);
    }

    @Override // di5.a
    public Object invoke() {
        ArrayList arrayList = new ArrayList();
        arrayList.add("channels-aladin.wxqcloud.qq.com");
        arrayList.add("channels.weixin.qq.com");
        m2.j("MicroMsg.WebPrefetcherUrlQueryManager", "hostWhiteList: %s", n0.e0(arrayList, ",", null, null, 0, null, null, 62, null));
        return arrayList;
    }
}
