package com.tencent.mm.plugin.finder.profile.uic;

import android.text.TextUtils;
import com.tencent.mm.plugin.finder.viewmodel.component.FinderTabUIC;
import java.util.LinkedList;

/* loaded from: classes2.dex */
public final class rh extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderProfileTabUIC f117298d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f117299e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rh(FinderProfileTabUIC finderProfileTabUIC, boolean z16) {
        super(0);
        this.f117298d = finderProfileTabUIC;
        this.f117299e = z16;
    }

    @Override // di5.a
    public Object invoke() {
        FinderProfileTabUIC finderProfileTabUIC = this.f117298d;
        FinderTabUIC.d4(finderProfileTabUIC, 6, 0, 2, null);
        if (this.f117299e) {
            cl2.e0.f24667a.a(27, TextUtils.isEmpty(finderProfileTabUIC.t4()) ? np2.c.e(finderProfileTabUIC.getContext()) : finderProfileTabUIC.t4(), new LinkedList());
        }
        return oh5.f0.f319900a;
    }
}
