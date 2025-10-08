package com.tencent.mm.plugin.finder.assist;

import com.tencent.mm.plugin.finder.feed.ui.FinderProfileUI;
import com.tencent.mm.ui.vas.VASActivity;
import com.tencent.mm.ui.vas.VASCommonFragment;

/* loaded from: classes2.dex */
public final class l3 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ VASCommonFragment f96866d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l3(VASCommonFragment vASCommonFragment) {
        super(0);
        this.f96866d = vASCommonFragment;
    }

    @Override // di5.a
    public Object invoke() {
        VASActivity vASActivity = this.f96866d.f197740p;
        FinderProfileUI finderProfileUI = vASActivity instanceof FinderProfileUI ? (FinderProfileUI) vASActivity : null;
        return Boolean.valueOf(finderProfileUI != null ? finderProfileUI.U6() : true);
    }
}
