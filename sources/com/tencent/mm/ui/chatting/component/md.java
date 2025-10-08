package com.tencent.mm.ui.chatting.component;

/* loaded from: classes3.dex */
public final class md implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ LoadableTextView f187784d;

    public md(LoadableTextView loadableTextView) {
        this.f187784d = loadableTextView;
    }

    @Override // java.lang.Runnable
    public final void run() {
        LoadableTextView loadableTextView = this.f187784d;
        if (loadableTextView.getF123067i() != null) {
            CharSequence f123067i = loadableTextView.getF123067i();
            kotlin.jvm.internal.o.f(f123067i, "getText(...)");
            if (!(f123067i.length() == 0)) {
                int lineCount = (loadableTextView.getLineCount() * loadableTextView.getLineHeight()) - ((loadableTextView.getHeight() - loadableTextView.getPaddingTop()) - loadableTextView.getPaddingBottom());
                if (lineCount > 0) {
                    loadableTextView.scrollBy(0, lineCount - loadableTextView.getScrollY());
                    return;
                } else {
                    loadableTextView.scrollTo(loadableTextView.getScrollX(), 0);
                    return;
                }
            }
        }
        loadableTextView.scrollTo(0, 0);
    }
}
