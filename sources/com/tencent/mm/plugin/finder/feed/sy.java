package com.tencent.mm.plugin.finder.feed;

import androidx.fragment.app.Fragment;

/* loaded from: classes2.dex */
public final class sy extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ gz f103185d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sy(gz gzVar) {
        super(0);
        this.f103185d = gzVar;
    }

    @Override // di5.a
    public Object invoke() {
        Fragment fragment = this.f103185d.f100995g;
        if (fragment == null) {
            return null;
        }
        return (com.tencent.mm.plugin.finder.viewmodel.component.l1) d05.z.f207384a.b(fragment).a(com.tencent.mm.plugin.finder.viewmodel.component.l1.class);
    }
}
