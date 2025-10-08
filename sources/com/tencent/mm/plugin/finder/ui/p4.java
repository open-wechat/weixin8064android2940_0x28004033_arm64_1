package com.tencent.mm.plugin.finder.ui;

import android.app.Dialog;
import android.content.Intent;

/* loaded from: classes3.dex */
public final class p4 extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderCropAvatarUI f121907d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f121908e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p4(FinderCropAvatarUI finderCropAvatarUI, String str) {
        super(2);
        this.f121907d = finderCropAvatarUI;
        this.f121908e = str;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        y10.o0 result = (y10.o0) obj2;
        kotlin.jvm.internal.o.g(result, "result");
        FinderCropAvatarUI finderCropAvatarUI = this.f121907d;
        com.tencent.mm.sdk.platformtools.x3.l(finderCropAvatarUI.D);
        Dialog dialog = finderCropAvatarUI.C;
        if (dialog != null) {
            dialog.dismiss();
        }
        if (zBooleanValue) {
            Intent intent = new Intent();
            intent.putExtra("key_result_img_path", this.f121908e);
            finderCropAvatarUI.setResult(-1, intent);
            finderCropAvatarUI.finish();
        } else {
            ah0.v.V(new o4(finderCropAvatarUI));
        }
        return oh5.f0.f319900a;
    }
}
