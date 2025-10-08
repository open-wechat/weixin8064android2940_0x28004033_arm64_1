package com.tencent.mm.plugin.game.chatroom.ui;

import com.tencent.mm.R;

/* loaded from: classes13.dex */
public class f implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ e f130440d;

    public f(e eVar) {
        this.f130440d = eVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        e eVar = this.f130440d;
        eVar.f130437a.f130418f.f256131d.setVisibility(8);
        eVar.f130437a.f130418f.f256129b.setVisibility(8);
        eVar.f130437a.f130418f.f256132e.setVisibility(8);
        eVar.f130437a.f130418f.f256130c.setVisibility(8);
        eVar.f130437a.f130418f.f256129b.setVisibility(0);
        eVar.f130437a.f130418f.f256129b.setImageResource(R.raw.image_download_fail_icon);
    }
}
