package oc1;

import com.tencent.mm.plugin.appbrand.ui.collection.CollectionFolderActivityContext;

/* loaded from: classes8.dex */
public final class y implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ CollectionFolderActivityContext f317830d;

    public y(CollectionFolderActivityContext collectionFolderActivityContext) {
        this.f317830d = collectionFolderActivityContext;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f317830d.D3(true);
    }
}
