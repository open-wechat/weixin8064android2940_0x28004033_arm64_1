package kk3;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes13.dex */
public final class y implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ fn0.b f291015d;

    public y(fn0.b bVar) {
        this.f291015d = bVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        for (String str : this.f291015d.f231934l) {
            m2.j("MicroMsg.MediaFileUtil", "delete file:" + str, null);
            c0.f290904a.j(str);
        }
    }
}
