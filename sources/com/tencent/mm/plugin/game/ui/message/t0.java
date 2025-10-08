package com.tencent.mm.plugin.game.ui.message;

import android.content.Context;
import android.widget.ImageView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.plugin.game.p1;
import java.util.HashSet;
import java.util.Set;
import vt2.s1;

/* loaded from: classes9.dex */
public class t0 extends RecyclerView {
    public final Context U1;
    public final int V1;
    public r0 W1;
    public final rj.j X1;
    public final j1 Y1;
    public s Z1;

    /* renamed from: a2 */
    public final Set f133192a2;

    public t0(Context context, int i16) {
        super(context, null);
        this.f133192a2 = new HashSet();
        this.U1 = context;
        this.V1 = i16;
        this.X1 = new mn0.h(30, t0.class);
        this.Y1 = new j1(i16, new p0(this));
        this.W1 = new r0(this, context, ((p1) ((s1) bv4.n0.c(s1.class))).ga().v1(1), ((p1) ((s1) bv4.n0.c(s1.class))).ga().X1(1));
        setLayoutManager(new LinearLayoutManager(context));
        setAdapter(this.W1);
    }

    public final void f1(ImageView imageView, String str, float f16) {
        aw2.v vVar = new aw2.v();
        vVar.f10142a = false;
        vVar.f10148g = f16;
        aw2.y.a().e(imageView, str, vVar.a(), new q0(this, str));
    }

    public void setEmptyCallback(s sVar) {
        this.Z1 = sVar;
    }
}
