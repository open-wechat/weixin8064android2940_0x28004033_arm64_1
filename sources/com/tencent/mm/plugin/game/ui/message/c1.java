package com.tencent.mm.plugin.game.ui.message;

import android.content.Context;
import android.widget.ImageView;
import androidx.recyclerview.widget.RecyclerView;
import java.util.HashSet;
import java.util.Set;

/* loaded from: classes9.dex */
public class c1 extends RecyclerView {
    public final Context U1;
    public final int V1;
    public b1 W1;
    public final rj.j X1;
    public final j1 Y1;
    public s Z1;

    /* renamed from: a2 */
    public final Set f133092a2;

    public c1(Context context, int i16) {
        super(context, null);
        this.f133092a2 = new HashSet();
        this.U1 = context;
        this.V1 = i16;
        this.X1 = new mn0.h(30, c1.class);
        this.Y1 = new j1(i16, new u0(this));
        ((rd5.t0) rd5.t0.f344539d).g(new y0(this, context));
    }

    public final void f1(ImageView imageView, String str, float f16) {
        aw2.v vVar = new aw2.v();
        vVar.f10142a = false;
        vVar.f10148g = f16;
        aw2.y.a().e(imageView, str, vVar.a(), new z0(this, str));
    }

    public void setEmptyCallback(s sVar) {
        this.Z1 = sVar;
    }
}
