package com.tencent.mm.ui;

/* loaded from: classes9.dex */
public class sd implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ String f196593d;

    /* renamed from: e */
    public final /* synthetic */ int f196594e;

    /* renamed from: f */
    public final /* synthetic */ MMTabView f196595f;

    public sd(MMTabView mMTabView, String str, int i16) {
        this.f196595f = mMTabView;
        this.f196593d = str;
        this.f196594e = i16;
    }

    @Override // java.lang.Runnable
    public void run() {
        MMTabView mMTabView = this.f196595f;
        mMTabView.f185342f.setText(this.f196593d);
        mMTabView.f185342f.setBackgroundResource(this.f196594e);
        mMTabView.a();
    }
}
