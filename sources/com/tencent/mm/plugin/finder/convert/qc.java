package com.tencent.mm.plugin.finder.convert;

import android.widget.LinearLayout;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;

/* loaded from: classes2.dex */
public final class qc extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ BaseFinderFeed f98636d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ LinearLayout f98637e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qc(BaseFinderFeed baseFinderFeed, LinearLayout linearLayout) {
        super(1);
        this.f98636d = baseFinderFeed;
        this.f98637e = linearLayout;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        if (((Boolean) obj).booleanValue()) {
            this.f98636d.n1(false);
            LinearLayout linearLayout = this.f98637e;
            if (linearLayout != null) {
                linearLayout.setVisibility(8);
            }
        }
        return oh5.f0.f319900a;
    }
}
