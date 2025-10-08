package com.tencent.mm.plugin.flash.action;

import android.content.DialogInterface;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes13.dex */
public class f implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f128935d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f128936e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ FaceFlashActionPreviewLayout f128937f;

    public f(FaceFlashActionPreviewLayout faceFlashActionPreviewLayout, int i16, String str) {
        this.f128937f = faceFlashActionPreviewLayout;
        this.f128935d = i16;
        this.f128936e = str;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        m2.j("MicroMsg.FaceFlashActionPreviewLayout", "click AlertDialog", null);
        dialogInterface.dismiss();
        this.f128937f.f128881r.N6(this.f128935d, this.f128936e);
    }
}
