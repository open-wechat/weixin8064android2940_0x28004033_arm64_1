package com.tencent.mm.chatroom.ui;

import android.graphics.Canvas;
import android.view.ViewPropertyAnimator;
import androidx.recyclerview.widget.RecyclerView;
import java.util.Collections;
import java.util.List;

/* loaded from: classes7.dex */
public class v2 extends androidx.recyclerview.widget.z0 {

    /* renamed from: c */
    public final List f61571c;

    /* renamed from: d */
    public final w2 f61572d;

    /* renamed from: e */
    public boolean f61573e = true;

    /* renamed from: f */
    public boolean f61574f = false;

    public v2(List list, w2 w2Var) {
        this.f61571c = list;
        this.f61572d = w2Var;
    }

    @Override // androidx.recyclerview.widget.z0
    public void a(RecyclerView recyclerView, androidx.recyclerview.widget.h3 h3Var) {
        super.a(recyclerView, h3Var);
        this.f61574f = true;
    }

    @Override // androidx.recyclerview.widget.z0
    public int c(RecyclerView recyclerView, androidx.recyclerview.widget.h3 h3Var) {
        return androidx.recyclerview.widget.z0.g(3, 0);
    }

    @Override // androidx.recyclerview.widget.z0
    public void h(Canvas canvas, RecyclerView recyclerView, androidx.recyclerview.widget.h3 h3Var, float f16, float f17, int i16, boolean z16) {
        if (this.f61573e) {
            ViewPropertyAnimator viewPropertyAnimatorAnimate = h3Var.itemView.animate();
            h3Var.itemView.setTranslationZ(20.0f);
            viewPropertyAnimatorAnimate.start();
            this.f61573e = false;
        }
        if (this.f61574f) {
            ViewPropertyAnimator viewPropertyAnimatorAnimate2 = h3Var.itemView.animate();
            h3Var.itemView.setTranslationZ(0.0f);
            viewPropertyAnimatorAnimate2.start();
            this.f61574f = false;
            this.f61573e = true;
        }
        super.h(canvas, recyclerView, h3Var, f16, f17, i16, z16);
    }

    @Override // androidx.recyclerview.widget.z0
    public boolean i(RecyclerView recyclerView, androidx.recyclerview.widget.h3 h3Var, androidx.recyclerview.widget.h3 h3Var2) {
        int adapterPosition = h3Var.getAdapterPosition();
        int adapterPosition2 = h3Var2.getAdapterPosition();
        List list = this.f61571c;
        if (adapterPosition < adapterPosition2) {
            int i16 = adapterPosition;
            while (i16 < adapterPosition2) {
                int i17 = i16 + 1;
                Collections.swap(list, i16, i17);
                i16 = i17;
            }
        } else {
            for (int i18 = adapterPosition; i18 > adapterPosition2; i18--) {
                Collections.swap(list, i18, i18 - 1);
            }
        }
        recyclerView.getAdapter().notifyItemMoved(adapterPosition, adapterPosition2);
        w2 w2Var = this.f61572d;
        if (w2Var != null) {
            GroupToolsManagereUI groupToolsManagereUI = ((q2) w2Var).f61469a;
            groupToolsManagereUI.f60838t = true;
            groupToolsManagereUI.L6();
        }
        h3Var.itemView.performHapticFeedback(0, 2);
        return true;
    }

    @Override // androidx.recyclerview.widget.z0
    public void k(androidx.recyclerview.widget.h3 h3Var, int i16) {
    }

    @Override // androidx.recyclerview.widget.z0
    public void l(androidx.recyclerview.widget.h3 h3Var, int i16) {
    }
}
