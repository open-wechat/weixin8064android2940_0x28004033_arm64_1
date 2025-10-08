package com.tencent.mm.plugin.finder.profile.uic;

import androidx.fragment.app.Fragment;
import com.tencent.mm.plugin.finder.profile.FinderProfileProductFragment;

/* loaded from: classes2.dex */
public final class gd extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ Fragment f116820d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gd(Fragment fragment) {
        super(0);
        this.f116820d = fragment;
    }

    @Override // di5.a
    public Object invoke() {
        Fragment fragment = this.f116820d;
        FinderProfileProductFragment finderProfileProductFragment = fragment instanceof FinderProfileProductFragment ? (FinderProfileProductFragment) fragment : null;
        String str = finderProfileProductFragment != null ? finderProfileProductFragment.f116372t : null;
        if (str == null) {
            str = "";
        }
        return new com.tencent.mm.plugin.finder.profile.widget.b(str);
    }
}
