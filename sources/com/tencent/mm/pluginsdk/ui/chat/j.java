package com.tencent.mm.pluginsdk.ui.chat;

/* loaded from: classes7.dex */
public class j implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ k f180059d;

    public j(k kVar) {
        this.f180059d = kVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        k kVar = this.f180059d;
        AppPanel appPanel = kVar.f180069d;
        int curScreen = appPanel.f179660z == -1 ? appPanel.f179650p.getCurScreen() : -1;
        AppPanel.f(kVar.f180069d);
        if (curScreen != -1) {
            kVar.f180069d.f179650p.setToScreen(curScreen);
            kVar.f180069d.f179651q.setSelectedDot(curScreen);
        }
    }
}
