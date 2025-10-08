package com.tencent.mm.plugin.component.editor.adapter;

import android.content.Context;
import android.util.AttributeSet;
import android.util.TypedValue;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.e3;
import androidx.recyclerview.widget.w2;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.d2;
import com.tencent.mm.sdk.platformtools.m2;
import vp1.z;

/* loaded from: classes10.dex */
public class EditorLinearLayoutManager extends LinearLayoutManager {

    /* renamed from: v, reason: collision with root package name */
    public final int f91099v;

    /* renamed from: w, reason: collision with root package name */
    public int f91100w;

    /* renamed from: x, reason: collision with root package name */
    public boolean f91101x;

    public EditorLinearLayoutManager(Context context) {
        super(context);
        this.f91099v = d2.b(a3.f181960a, true);
        this.f91100w = -1;
        this.f91101x = false;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager
    public int G(e3 e3Var) {
        int i16 = this.f91100w;
        if (i16 > 0) {
            return i16;
        }
        return 900;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void onLayoutChildren(w2 w2Var, e3 e3Var) {
        try {
            super.onLayoutChildren(w2Var, e3Var);
        } catch (Exception e16) {
            m2.n("MicroMsg.CollectEditorLinearLayoutManager", e16, "", new Object[0]);
        }
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public int scrollVerticallyBy(int i16, w2 w2Var, e3 e3Var) {
        if (!this.f91101x) {
            return super.scrollVerticallyBy(i16, w2Var, e3Var);
        }
        boolean z16 = i16 < 0 && TypedValue.applyDimension(1, 49.0f, z.f385360g) <= ((float) Math.abs(i16));
        if (i16 > 0) {
            z16 = ((float) this.f91099v) + TypedValue.applyDimension(1, 49.0f, z.f385360g) < ((float) i16);
        }
        if (z16 && this.f91101x) {
            return 0;
        }
        try {
            return super.scrollVerticallyBy(i16, w2Var, e3Var);
        } catch (Exception unused) {
            return 0;
        }
    }

    public EditorLinearLayoutManager(Context context, AttributeSet attributeSet, int i16, int i17) {
        super(context, attributeSet, i16, i17);
        this.f91099v = d2.b(a3.f181960a, true);
        this.f91100w = -1;
        this.f91101x = false;
    }
}
