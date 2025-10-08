package com.tencent.mm.plugin.gamelive.playgame;

import android.text.TextUtils;
import com.tencent.mm.plugin.finder.feed.model.internal.r0;
import sf2.j5;

/* loaded from: classes3.dex */
public class f implements j5 {

    /* renamed from: d, reason: collision with root package name */
    public final String f133637d;

    /* renamed from: e, reason: collision with root package name */
    public final int f133638e;

    public f(c cVar, int i16, String str) {
        this.f133637d = str;
        this.f133638e = i16;
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.r0
    public int d(r0 r0Var) {
        if (!(r0Var instanceof f)) {
            return 1;
        }
        f fVar = (f) r0Var;
        return (this.f133638e == fVar.f133638e && TextUtils.equals(this.f133637d, fVar.f133637d)) ? 0 : 1;
    }

    @Override // c75.c
    public long getItemId() {
        return this.f133638e;
    }

    @Override // c75.c
    public int h() {
        return 1;
    }
}
