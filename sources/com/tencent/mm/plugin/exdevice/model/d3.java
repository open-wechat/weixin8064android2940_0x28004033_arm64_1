package com.tencent.mm.plugin.exdevice.model;

import android.graphics.LinearGradient;
import android.graphics.Shader;
import android.graphics.drawable.ShapeDrawable;

/* loaded from: classes9.dex */
public class d3 extends ShapeDrawable.ShaderFactory {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int[] f93333a;

    public d3(f3 f3Var, int[] iArr) {
        this.f93333a = iArr;
    }

    @Override // android.graphics.drawable.ShapeDrawable.ShaderFactory
    public Shader resize(int i16, int i17) {
        return new LinearGradient(0.0f, 0.0f, 0.0f, i17, new int[]{0, this.f93333a[0]}, new float[]{0.0f, 1.0f}, Shader.TileMode.REPEAT);
    }
}
