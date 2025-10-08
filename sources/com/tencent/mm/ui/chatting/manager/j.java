package com.tencent.mm.ui.chatting.manager;

import androidx.fragment.app.Fragment;
import androidx.lifecycle.l0;

/* loaded from: classes12.dex */
public class j implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ Fragment f189739d;

    public j(k kVar, Fragment fragment) {
        this.f189739d = fragment;
    }

    @Override // java.lang.Runnable
    public void run() {
        Fragment fragment = this.f189739d;
        if (fragment.getLifecycle().b() == androidx.lifecycle.n.DESTROYED) {
            k.f189740b.remove(fragment);
        } else {
            fragment.getLifecycle().a(new androidx.lifecycle.x() { // from class: com.tencent.mm.ui.chatting.manager.ChattingOnResultExecutor$1$1
                @l0(androidx.lifecycle.m.ON_DESTROY)
                public void onDestroy() {
                    k.f189740b.remove(this.f189725d.f189739d);
                }
            });
        }
    }
}
