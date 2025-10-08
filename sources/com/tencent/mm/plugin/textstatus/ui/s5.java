package com.tencent.mm.plugin.textstatus.ui;

import com.tencent.mm.autogen.events.StatusIconConfigUpdateEvent;
import com.tencent.mm.view.recyclerview.WxRecyclerView;

/* loaded from: classes7.dex */
public final class s5 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ StatusIconConfigUpdateEvent f164311d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ TextStatusDoWhatActivityV2 f164312e;

    public s5(StatusIconConfigUpdateEvent statusIconConfigUpdateEvent, TextStatusDoWhatActivityV2 textStatusDoWhatActivityV2) {
        this.f164311d = statusIconConfigUpdateEvent;
        this.f164312e = textStatusDoWhatActivityV2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        androidx.recyclerview.widget.c2 adapter;
        StringBuilder sb6 = new StringBuilder("config update old");
        StatusIconConfigUpdateEvent statusIconConfigUpdateEvent = this.f164311d;
        sb6.append(statusIconConfigUpdateEvent.f52206g.f214301a);
        sb6.append(" new:");
        sb6.append(statusIconConfigUpdateEvent.f52206g.f214302b);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TextStatus.TextStatusDoWhatActivityV2", sb6.toString(), null);
        TextStatusDoWhatActivityV2 textStatusDoWhatActivityV2 = this.f164312e;
        textStatusDoWhatActivityV2.Z.clear();
        textStatusDoWhatActivityV2.Z.addAll(textStatusDoWhatActivityV2.T6().h());
        textStatusDoWhatActivityV2.f163607p0 = textStatusDoWhatActivityV2.Y6(textStatusDoWhatActivityV2.T6().g());
        WxRecyclerView wxRecyclerView = textStatusDoWhatActivityV2.f163598f;
        if (wxRecyclerView == null || (adapter = wxRecyclerView.getAdapter()) == null) {
            return;
        }
        adapter.notifyDataSetChanged();
    }
}
