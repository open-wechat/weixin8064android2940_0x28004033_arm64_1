package kq;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes7.dex */
public final class w implements pj0.p {
    @Override // pj0.p
    public void a(pj0.d dVar, pj0.u status) {
        h task = (h) dVar;
        kotlin.jvm.internal.o.g(task, "task");
        kotlin.jvm.internal.o.g(status, "status");
        m2.j("MicroMsg.EmojiUploadManager", "onLoaderFin: " + task.d() + ", " + status, null);
    }
}
