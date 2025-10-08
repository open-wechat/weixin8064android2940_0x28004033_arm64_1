package com.tencent.mm.plugin.music.ui;

import android.graphics.LinearGradient;
import android.graphics.Shader;
import android.graphics.drawable.ShapeDrawable;

/* loaded from: classes9.dex */
public class r extends ShapeDrawable.ShaderFactory {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f141960a;

    public r(v vVar, int i16) {
        this.f141960a = i16;
    }

    @Override // android.graphics.drawable.ShapeDrawable.ShaderFactory
    public Shader resize(int i16, int i17) {
        return new LinearGradient(0.0f, 0.0f, 0.0f, i17, new int[]{0, this.f141960a}, new float[]{0.0f, 1.0f}, Shader.TileMode.REPEAT);
    }
}
