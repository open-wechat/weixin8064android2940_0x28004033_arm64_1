package com.tencent.mm.ui.chatting.component;

/* loaded from: classes7.dex */
public final class nd implements com.tencent.mm.sdk.platformtools.d4 {

    /* renamed from: d */
    public final /* synthetic */ LoadableTextView f187842d;

    public nd(LoadableTextView loadableTextView) {
        this.f187842d = loadableTextView;
    }

    @Override // com.tencent.mm.sdk.platformtools.d4
    public final boolean onTimerExpired() {
        LoadableTextView loadableTextView = this.f187842d;
        int dotCounter = loadableTextView.getDotCounter() % 3;
        loadableTextView.setDotCounter(loadableTextView.getDotCounter() + 1);
        if (dotCounter == 0) {
            loadableTextView.setDotStr("\u00b7");
        } else if (dotCounter == 1) {
            loadableTextView.setDotStr("\u00b7\u00b7");
        } else if (dotCounter == 2) {
            loadableTextView.setDotStr("\u00b7\u00b7\u00b7");
        }
        if (loadableTextView.isLoading) {
            loadableTextView.setText(loadableTextView.f186927n + loadableTextView.dotStr);
        } else {
            loadableTextView.setText(loadableTextView.f186927n);
        }
        return true;
    }
}
