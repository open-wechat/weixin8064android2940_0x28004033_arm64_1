package com.tencent.mm.pluginsdk.ui.chat;

import android.content.res.Resources;

/* loaded from: classes7.dex */
public class p3 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f180167d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ChatFooter f180168e;

    public p3(ChatFooter chatFooter, boolean z16) {
        this.f180168e = chatFooter;
        this.f180167d = z16;
    }

    @Override // java.lang.Runnable
    public void run() throws Resources.NotFoundException {
        ai4.l lVar = ChatFooter.f179661y5;
        this.f180168e.Z0(this.f180167d);
    }
}
