package com.tencent.mm.plugin.wenote.ui.nativenote.adapter;

import android.content.Context;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.View;
import androidx.recyclerview.widget.e3;
import androidx.recyclerview.widget.w2;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.d2;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.view.recyclerview.WxLinearLayoutManager;
import tl4.n0;

/* loaded from: classes10.dex */
public class NoteLinearLayoutManager extends WxLinearLayoutManager {

    /* renamed from: w, reason: collision with root package name */
    public final int f177977w;

    /* renamed from: x, reason: collision with root package name */
    public int f177978x;

    /* renamed from: y, reason: collision with root package name */
    public boolean f177979y;

    public NoteLinearLayoutManager(Context context) {
        super(context);
        this.f177977w = d2.b(a3.f181960a, true);
        this.f177978x = -1;
        this.f177979y = false;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager
    public int G(e3 e3Var) {
        int i16 = this.f177978x;
        if (i16 > 0) {
            return i16;
        }
        return 900;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public View onFocusSearchFailed(View view, int i16, w2 w2Var, e3 e3Var) {
        try {
            return super.onFocusSearchFailed(view, i16, w2Var, e3Var);
        } catch (Exception e16) {
            m2.e("MicroMsg.NoteLinearLayoutManager", "[onFocusSearchFailed] crash e = " + e16, null);
            return null;
        }
    }

    @Override // com.tencent.mm.view.recyclerview.WxLinearLayoutManager, androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void onLayoutChildren(w2 w2Var, e3 e3Var) {
        try {
            super.onLayoutChildren(w2Var, e3Var);
        } catch (Exception e16) {
            m2.e("MicroMsg.NoteLinearLayoutManager", "[onLayoutChildren] crash e = " + e16, null);
        }
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public int scrollHorizontallyBy(int i16, w2 w2Var, e3 e3Var) {
        try {
            return super.scrollHorizontallyBy(i16, w2Var, e3Var);
        } catch (Exception e16) {
            m2.e("MicroMsg.NoteLinearLayoutManager", "[scrollHorizontallyBy] crash e = " + e16, null);
            return 0;
        }
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public int scrollVerticallyBy(int i16, w2 w2Var, e3 e3Var) {
        if (!this.f177979y) {
            return super.scrollVerticallyBy(i16, w2Var, e3Var);
        }
        boolean z16 = i16 < 0 && TypedValue.applyDimension(1, 49.0f, n0.f365666x) <= ((float) Math.abs(i16));
        if (i16 > 0) {
            z16 = ((float) this.f177977w) + TypedValue.applyDimension(1, 49.0f, n0.f365666x) < ((float) i16);
        }
        if (z16 && this.f177979y) {
            return 0;
        }
        try {
            return super.scrollVerticallyBy(i16, w2Var, e3Var);
        } catch (Exception unused) {
            return 0;
        }
    }

    public NoteLinearLayoutManager(Context context, AttributeSet attributeSet, int i16, int i17) {
        super(context, attributeSet, i16, i17);
        this.f177977w = d2.b(a3.f181960a, true);
        this.f177978x = -1;
        this.f177979y = false;
        this.f7557u = 0;
    }
}
