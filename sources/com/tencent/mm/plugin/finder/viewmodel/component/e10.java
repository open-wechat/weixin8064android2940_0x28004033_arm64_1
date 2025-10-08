package com.tencent.mm.plugin.finder.viewmodel.component;

import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import java.util.ArrayList;

/* loaded from: classes2.dex */
public final class e10 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ tw4.g4 f126179d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ BaseFinderFeed f126180e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ m10 f126181f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e10(tw4.g4 g4Var, BaseFinderFeed baseFinderFeed, m10 m10Var) {
        super(1);
        this.f126179d = g4Var;
        this.f126180e = baseFinderFeed;
        this.f126181f = m10Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        oh5.o it = (oh5.o) obj;
        kotlin.jvm.internal.o.g(it, "it");
        ((ArrayList) this.f126179d.f367632d).clear();
        BaseFinderFeed baseFinderFeed = this.f126180e;
        boolean zCheckIsEnableShare = baseFinderFeed.getFeedObject().checkIsEnableShare(103);
        if (!baseFinderFeed.getFeedObject().isPrivate()) {
            if (zCheckIsEnableShare) {
                this.f126179d.j(103, (CharSequence) it.f319916e, R.raw.bottomsheet_icon_moment, 0, zCheckIsEnableShare);
            } else {
                this.f126179d.j(103, this.f126181f.getContext().getString(R.string.f47933f54), R.raw.bottomsheet_icon_moment, 0, zCheckIsEnableShare);
            }
        }
        return oh5.f0.f319900a;
    }
}
