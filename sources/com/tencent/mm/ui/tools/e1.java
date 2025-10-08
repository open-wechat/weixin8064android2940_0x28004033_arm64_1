package com.tencent.mm.ui.tools;

import java.lang.reflect.InvocationTargetException;

/* loaded from: classes13.dex */
public class e1 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ CropImageNewUI f197099d;

    public e1(CropImageNewUI cropImageNewUI) {
        this.f197099d = cropImageNewUI;
    }

    @Override // java.lang.Runnable
    public void run() throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        CropImageNewUI cropImageNewUI = this.f197099d;
        CropImageNewUI.L6(cropImageNewUI, cropImageNewUI.f196778g.getCropImageIV(), cropImageNewUI.f196778g.getCropAreaView());
        cropImageNewUI.finish();
    }
}
