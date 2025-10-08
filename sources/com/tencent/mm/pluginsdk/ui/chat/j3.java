package com.tencent.mm.pluginsdk.ui.chat;

/* loaded from: classes7.dex */
public class j3 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f180064d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ChatFooter f180065e;

    public j3(ChatFooter chatFooter, int i16) {
        this.f180065e = chatFooter;
        this.f180064d = i16;
    }

    @Override // java.lang.Runnable
    public void run() {
        ai4.l lVar = ChatFooter.f179661y5;
        this.f180065e.d1(true, null, this.f180064d);
    }
}
