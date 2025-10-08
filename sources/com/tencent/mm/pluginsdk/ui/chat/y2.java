package com.tencent.mm.pluginsdk.ui.chat;

import android.graphics.LinearGradient;
import android.graphics.Shader;
import android.graphics.drawable.ShapeDrawable;
import com.tencent.mm.R;

/* loaded from: classes9.dex */
public class y2 extends ShapeDrawable.ShaderFactory {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ChatFooter f180335a;

    public y2(ChatFooter chatFooter) {
        this.f180335a = chatFooter;
    }

    @Override // android.graphics.drawable.ShapeDrawable.ShaderFactory
    public Shader resize(int i16, int i17) {
        float f16 = i17;
        ChatFooter chatFooter = this.f180335a;
        return new LinearGradient(0.0f, 0.0f, 0.0f, f16, new int[]{chatFooter.getResources().getColor(R.color.ajo), chatFooter.getResources().getColor(R.color.ajo), chatFooter.getResources().getColor(R.color.ajn), chatFooter.getResources().getColor(R.color.ajn)}, new float[]{0.0f, 0.65f, 0.8f, 1.0f}, Shader.TileMode.CLAMP);
    }
}
