package com.tencent.mm.mj_template.album_template.widget;

import androidx.lifecycle.g0;
import androidx.lifecycle.l0;
import androidx.lifecycle.m;
import androidx.lifecycle.x;
import androidx.lifecycle.y;
import di5.a;
import di5.p;
import es0.c1;
import es0.d1;
import kotlin.Metadata;
import kotlin.jvm.internal.o;

@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001B1\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00020\u0007\u0012\u0012\u0010\f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\n0\t\u00a2\u0006\u0004\b\r\u0010\u000eJ\b\u0010\u0003\u001a\u00020\u0002H\u0003J\b\u0010\u0004\u001a\u00020\u0002H\u0003\u00a8\u0006\u000f"}, d2 = {"Lcom/tencent/mm/mj_template/album_template/widget/MusicV2State;", "Landroidx/lifecycle/x;", "Loh5/f0;", "startObserve", "stopObserve", "Landroidx/lifecycle/y;", "owner", "Lkotlin/Function0;", "refreshMusicPickerListUI", "Landroidx/lifecycle/g0;", "", "Lcom/tencent/maas/model/MJMusicInfo;", "musicListLiveData", "<init>", "(Landroidx/lifecycle/y;Ldi5/a;Landroidx/lifecycle/g0;)V", "plugin-mj-template_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes6.dex */
public final class MusicV2State implements x {

    /* renamed from: d, reason: collision with root package name */
    public final y f65654d;

    /* renamed from: e, reason: collision with root package name */
    public final a f65655e;

    /* renamed from: f, reason: collision with root package name */
    public final g0 f65656f;

    /* renamed from: g, reason: collision with root package name */
    public p f65657g;

    /* renamed from: h, reason: collision with root package name */
    public boolean f65658h;

    public MusicV2State(y owner, a refreshMusicPickerListUI, g0 musicListLiveData) {
        o.g(owner, "owner");
        o.g(refreshMusicPickerListUI, "refreshMusicPickerListUI");
        o.g(musicListLiveData, "musicListLiveData");
        this.f65654d = owner;
        this.f65655e = refreshMusicPickerListUI;
        this.f65656f = musicListLiveData;
        owner.getLifecycle().a(this);
        this.f65657g = c1.f223370d;
    }

    @l0(m.ON_START)
    private final void startObserve() {
        this.f65656f.observe(this.f65654d, new d1(this));
    }

    @l0(m.ON_DESTROY)
    private final void stopObserve() {
        g0 g0Var = this.f65656f;
        y yVar = this.f65654d;
        g0Var.removeObservers(yVar);
        yVar.getLifecycle().c(this);
    }
}
