package tl4;

import java.util.List;

/* loaded from: classes13.dex */
public final /* synthetic */ class d$$c implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ d f365615d;

    @Override // java.lang.Runnable
    public final void run() {
        j jVar = j.f365657a;
        d dVar = this.f365615d;
        List oriDataList = dVar.f365597a;
        kotlin.jvm.internal.o.g(oriDataList, "oriDataList");
        if (!oriDataList.isEmpty()) {
            List listC = jVar.c(oriDataList);
            oriDataList.clear();
            oriDataList.addAll(listC);
        }
        dVar.f365606j = false;
    }
}
