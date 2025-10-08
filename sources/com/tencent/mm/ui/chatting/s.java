package com.tencent.mm.ui.chatting;

/* loaded from: classes6.dex */
public class s implements com.tencent.mm.ui.widget.dialog.t1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ di5.a f190103a;

    public s(AppAttachNewDownloadUI appAttachNewDownloadUI, di5.a aVar) {
        this.f190103a = aVar;
    }

    @Override // com.tencent.mm.ui.widget.dialog.t1
    public void a(boolean z16, String str) {
        di5.a aVar;
        if (!z16 || (aVar = this.f190103a) == null) {
            return;
        }
        aVar.invoke();
    }
}
