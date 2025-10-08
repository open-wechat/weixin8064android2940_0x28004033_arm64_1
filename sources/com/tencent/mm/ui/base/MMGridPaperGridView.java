package com.tencent.mm.ui.base;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.AdapterView;
import android.widget.GridView;
import android.widget.ListAdapter;
import b13.b;
import com.tencent.mm.sdk.platformtools.m2;
import tw4.v2;
import tw4.w2;
import tw4.x2;
import tw4.y2;

/* loaded from: classes7.dex */
public final class MMGridPaperGridView extends GridView {

    /* renamed from: d, reason: collision with root package name */
    public int f185820d;

    /* renamed from: e, reason: collision with root package name */
    public int f185821e;

    /* renamed from: f, reason: collision with root package name */
    public int f185822f;

    /* renamed from: g, reason: collision with root package name */
    public int f185823g;

    /* renamed from: h, reason: collision with root package name */
    public int f185824h;

    /* renamed from: i, reason: collision with root package name */
    public boolean f185825i;

    /* renamed from: m, reason: collision with root package name */
    public y2 f185826m;

    /* renamed from: n, reason: collision with root package name */
    public v2 f185827n;

    /* renamed from: o, reason: collision with root package name */
    public final AdapterView.OnItemClickListener f185828o;

    /* renamed from: p, reason: collision with root package name */
    public final AdapterView.OnItemLongClickListener f185829p;

    public MMGridPaperGridView(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        this.f185824h = -1;
        this.f185825i = false;
        this.f185828o = new w2(this);
        this.f185829p = new x2(this);
    }

    public void b(int i16, int i17, int i18, v2 v2Var) {
        Object[] objArr = new Object[4];
        objArr[0] = Integer.valueOf(i16);
        objArr[1] = Integer.valueOf(i17);
        objArr[2] = Integer.valueOf(i18);
        objArr[3] = Boolean.valueOf(v2Var == null);
        m2.j("MicroMsg.MMGridPaperGridView", "index[%d], rows[%d], columns[%d], adapter is null[%B]", objArr);
        this.f185820d = i16;
        this.f185821e = i18;
        this.f185827n = v2Var;
        int i19 = i17 * i18;
        this.f185822f = i19;
        this.f185823g = i16 * i19;
        if (v2Var != null && ((b) v2Var).f10980b.size() - this.f185823g < this.f185822f) {
            this.f185822f = ((b) this.f185827n).f10980b.size() - this.f185823g;
        }
        if (getAdapter() == null) {
            m2.s("MicroMsg.MMGridPaperGridView", "get adapter null, new one", null);
            y2 y2Var = new y2(this, null);
            this.f185826m = y2Var;
            setAdapter((ListAdapter) y2Var);
        }
        setNumColumns(this.f185821e);
        setColumnWidth(3);
        setOnItemClickListener(this.f185828o);
        setOnItemLongClickListener(this.f185829p);
    }

    public int getIndex() {
        return this.f185820d;
    }

    public void setClearMode(boolean z16) {
        this.f185825i = z16;
    }

    public void setHiddenIndex(int i16) {
        this.f185824h = i16;
    }

    public MMGridPaperGridView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f185824h = -1;
        this.f185825i = false;
        this.f185828o = new w2(this);
        this.f185829p = new x2(this);
    }
}
