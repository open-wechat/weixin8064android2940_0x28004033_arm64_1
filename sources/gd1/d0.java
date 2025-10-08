package gd1;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes14.dex */
public final class d0 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public static final d0 f237539d = new d0();

    public d0() {
        super(1);
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        String downloadId = (String) obj;
        kotlin.jvm.internal.o.g(downloadId, "downloadId");
        m2.s("MicroMsg.AppBrand.ThumbCdnPreDownloadManager", "cancel by video play downloadId:".concat(downloadId), null);
        e0 e0Var = e0.f237541d;
        b0[] b0VarArr = b0.f237532d;
        e0Var.a(downloadId, 2);
        return oh5.f0.f319900a;
    }
}
