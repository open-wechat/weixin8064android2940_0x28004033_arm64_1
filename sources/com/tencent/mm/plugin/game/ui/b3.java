package com.tencent.mm.plugin.game.ui;

/* loaded from: classes9.dex */
public class b3 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ com.tencent.mm.protobuf.f f132608d;

    /* renamed from: e */
    public final /* synthetic */ long f132609e;

    /* renamed from: f */
    public final /* synthetic */ GameDownloadGuidanceUI f132610f;

    public b3(GameDownloadGuidanceUI gameDownloadGuidanceUI, com.tencent.mm.protobuf.f fVar, long j16) {
        this.f132610f = gameDownloadGuidanceUI;
        this.f132608d = fVar;
        this.f132609e = j16;
    }

    @Override // java.lang.Runnable
    public void run() {
        GameDownloadGuidanceUI gameDownloadGuidanceUI = this.f132610f;
        com.tencent.mm.protobuf.f fVar = this.f132608d;
        if (fVar == null) {
            gameDownloadGuidanceUI.f132330z = new vv2.e2();
        } else {
            gameDownloadGuidanceUI.f132330z = (vv2.e2) fVar;
        }
        com.tencent.mm.sdk.platformtools.x3.h(new a3(this, new com.tencent.mm.plugin.game.model.v1(fVar)));
    }
}
