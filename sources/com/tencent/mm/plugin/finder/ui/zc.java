package com.tencent.mm.plugin.finder.ui;

import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.view.View;
import android.widget.ImageView;
import com.tencent.mm.ui.widget.cropview.CropLayout;
import wq4.h24;
import wq4.q04;

/* loaded from: classes13.dex */
public final class zc extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderSelectCoverUI f122315d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Bitmap f122316e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ q04 f122317f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zc(FinderSelectCoverUI finderSelectCoverUI, Bitmap bitmap, q04 q04Var) {
        super(0);
        this.f122315d = finderSelectCoverUI;
        this.f122316e = bitmap;
        this.f122317f = q04Var;
    }

    @Override // di5.a
    public Object invoke() {
        Bitmap bitmap = this.f122316e;
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        int i16 = FinderSelectCoverUI.H1;
        FinderSelectCoverUI finderSelectCoverUI = this.f122315d;
        finderSelectCoverUI.g7(width, height);
        xm2.l9 l9VarY6 = finderSelectCoverUI.Y6();
        View view = l9VarY6 != null ? l9VarY6.getView() : null;
        ImageView imageView = view instanceof ImageView ? (ImageView) view : null;
        if (imageView == null) {
            imageView = new ImageView(finderSelectCoverUI.getContext());
        }
        CropLayout cropLayout = finderSelectCoverUI.f121027r;
        if (cropLayout == null) {
            kotlin.jvm.internal.o.o("cropLayout");
            throw null;
        }
        cropLayout.E(imageView, bitmap.getWidth(), bitmap.getHeight(), new Matrix(), j55.k.f277377d, xc.f122248d);
        finderSelectCoverUI.f7();
        imageView.setImageBitmap(bitmap);
        q04 q04Var = this.f122317f;
        FinderSelectCoverUI.U6(finderSelectCoverUI, q04Var.getBoolean(13), (h24) q04Var.getCustom(14), bitmap);
        CropLayout cropLayout2 = finderSelectCoverUI.f121027r;
        if (cropLayout2 == null) {
            kotlin.jvm.internal.o.o("cropLayout");
            throw null;
        }
        cropLayout2.post(new yc(finderSelectCoverUI, bitmap));
        View view2 = finderSelectCoverUI.D;
        if (view2 == null) {
            kotlin.jvm.internal.o.o("selectBtn");
            throw null;
        }
        view2.setEnabled(true);
        View view3 = finderSelectCoverUI.K;
        if (view3 != null) {
            view3.setEnabled(true);
            return oh5.f0.f319900a;
        }
        kotlin.jvm.internal.o.o("previewBtn");
        throw null;
    }
}
