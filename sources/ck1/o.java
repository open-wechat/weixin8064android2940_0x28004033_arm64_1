package ck1;

import com.tencent.mm.plugin.brandservice.ui.BizSearchResultItemContainer;

/* loaded from: classes12.dex */
public class o implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ BizSearchResultItemContainer f24521d;

    public o(BizSearchResultItemContainer bizSearchResultItemContainer) {
        this.f24521d = bizSearchResultItemContainer;
    }

    @Override // java.lang.Runnable
    public void run() {
        BizSearchResultItemContainer bizSearchResultItemContainer = this.f24521d;
        bizSearchResultItemContainer.f88548f.setVisibility(bizSearchResultItemContainer.f88547e.isEmpty() ? 0 : 8);
    }
}
