package com.tencent.mm.plugin.textstatus.ui;

import com.tencent.mm.autogen.events.StatusIconConfigUpdateEvent;
import com.tencent.mm.view.recyclerview.WxRecyclerView;

/* loaded from: classes7.dex */
public final class b5 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ StatusIconConfigUpdateEvent f163800d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ TextStatusDoWhatActivity f163801e;

    public b5(StatusIconConfigUpdateEvent statusIconConfigUpdateEvent, TextStatusDoWhatActivity textStatusDoWhatActivity) {
        this.f163800d = statusIconConfigUpdateEvent;
        this.f163801e = textStatusDoWhatActivity;
    }

    @Override // java.lang.Runnable
    public final void run() {
        androidx.recyclerview.widget.c2 adapter;
        StringBuilder sb6 = new StringBuilder("config update old");
        StatusIconConfigUpdateEvent statusIconConfigUpdateEvent = this.f163800d;
        sb6.append(statusIconConfigUpdateEvent.f52206g.f214301a);
        sb6.append(" new:");
        sb6.append(statusIconConfigUpdateEvent.f52206g.f214302b);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TextStatus.TextStatusDoWhatActivity", sb6.toString(), null);
        TextStatusDoWhatActivity textStatusDoWhatActivity = this.f163801e;
        textStatusDoWhatActivity.f163585s.clear();
        textStatusDoWhatActivity.f163585s.addAll(p64.i.a().g());
        textStatusDoWhatActivity.f163586t = textStatusDoWhatActivity.P6(textStatusDoWhatActivity.f163585s);
        WxRecyclerView wxRecyclerView = textStatusDoWhatActivity.f163574e;
        if (wxRecyclerView == null || (adapter = wxRecyclerView.getAdapter()) == null) {
            return;
        }
        adapter.notifyDataSetChanged();
    }
}
