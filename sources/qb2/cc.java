package qb2;

import wq4.ph1;

/* loaded from: classes3.dex */
public final class cc implements rb2.j {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f334242a;

    public cc(String str) {
        this.f334242a = str;
    }

    @Override // rb2.j
    public void a(int i16, int i17, String str, ph1 resp) {
        kotlin.jvm.internal.o.g(resp, "resp");
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLiveService", "closeLinkMic when release live. errCode:" + i17 + ", errType:" + i16 + " sessionId: " + this.f334242a, null);
    }
}
