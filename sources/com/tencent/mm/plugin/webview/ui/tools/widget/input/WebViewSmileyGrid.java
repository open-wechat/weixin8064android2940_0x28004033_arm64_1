package com.tencent.mm.plugin.webview.ui.tools.widget.input;

import android.content.Context;
import android.util.AttributeSet;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.GridView;
import android.widget.ListAdapter;
import is4.a;
import uk4.c0;
import uk4.x;
import uk4.y;

/* loaded from: classes6.dex */
public class WebViewSmileyGrid extends GridView {

    /* renamed from: d */
    public y f177154d;

    /* renamed from: e */
    public c0 f177155e;

    /* renamed from: f */
    public int f177156f;

    /* renamed from: g */
    public int f177157g;

    /* renamed from: h */
    public int f177158h;

    /* renamed from: i */
    public int f177159i;

    /* renamed from: m */
    public int f177160m;

    /* renamed from: n */
    public final AdapterView.OnItemClickListener f177161n;

    public WebViewSmileyGrid(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f177157g = 0;
        this.f177159i = 0;
        this.f177160m = 0;
        this.f177161n = new x(this);
    }

    private int getRowSpacing() {
        return this.f177159i;
    }

    public void b(int i16, int i17, int i18, int i19, int i26, int i27) {
        setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        setBackgroundResource(0);
        setStretchMode(2);
        setOnItemClickListener(this.f177161n);
        this.f177158h = i16;
        this.f177156f = i17;
        this.f177157g = i18;
        this.f177159i = i27;
        this.f177160m = i26;
        setNumColumns(i19);
        int rowSpacing = getRowSpacing();
        int iB = a.b(getContext(), 6);
        int iB2 = a.b(getContext(), 6);
        if (rowSpacing == 0) {
            rowSpacing = a.b(getContext(), 6);
        }
        setPadding(iB, rowSpacing, iB2, 0);
        y yVar = new y(this, null);
        this.f177154d = yVar;
        setAdapter((ListAdapter) yVar);
        this.f177154d.notifyDataSetChanged();
    }

    public void setPanelManager(c0 c0Var) {
        this.f177155e = c0Var;
    }
}
