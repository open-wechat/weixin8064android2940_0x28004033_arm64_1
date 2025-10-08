package qs1;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes5.dex */
public final class c0 implements com.tencent.mm.ipcinvoker.wx_extension.v {

    /* renamed from: a, reason: collision with root package name */
    public static final c0 f339464a = new c0();

    @Override // com.tencent.mm.ipcinvoker.wx_extension.v
    public final void a(int i16, int i17, String str, com.tencent.mm.modelbase.o oVar) {
        com.tencent.mm.protobuf.f fVar = oVar.f66621b.f66604a;
        kotlin.jvm.internal.o.e(fVar, "null cannot be cast to non-null type com.tencent.mm.plugin.downloader.game.dl.protobuf.SetCloudGameRetainRecordResponse");
        if (i16 == 0 && i17 == 0) {
            m2.j("GameDetainManager.GameCloudAppDownloadUI", "SetCloudGameRetainRecordResponse response  ok ", null);
        }
    }
}
