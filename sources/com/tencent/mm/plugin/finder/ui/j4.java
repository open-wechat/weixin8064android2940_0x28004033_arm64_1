package com.tencent.mm.plugin.finder.ui;

import android.widget.Button;
import com.tencent.mm.R;

/* loaded from: classes3.dex */
public final class j4 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ FinderCropAvatarUI f121712d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j4(FinderCropAvatarUI finderCropAvatarUI) {
        super(0);
        this.f121712d = finderCropAvatarUI;
    }

    @Override // di5.a
    public Object invoke() {
        return (Button) this.f121712d.findViewById(R.id.cmt);
    }
}
