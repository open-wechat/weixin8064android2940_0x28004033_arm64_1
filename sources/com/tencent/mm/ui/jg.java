package com.tencent.mm.ui;

import android.content.Context;
import android.view.GestureDetector;

/* loaded from: classes10.dex */
public final class jg extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Context f195839d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ProfileDispatchTouchEventLayout f195840e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jg(Context context, ProfileDispatchTouchEventLayout profileDispatchTouchEventLayout) {
        super(0);
        this.f195839d = context;
        this.f195840e = profileDispatchTouchEventLayout;
    }

    @Override // di5.a
    public Object invoke() {
        return new GestureDetector(this.f195839d, this.f195840e.getGestureListener());
    }
}
