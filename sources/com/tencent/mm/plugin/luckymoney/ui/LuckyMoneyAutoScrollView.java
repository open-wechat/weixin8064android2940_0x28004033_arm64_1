package com.tencent.mm.plugin.luckymoney.ui;

import android.content.Context;
import android.util.AttributeSet;
import android.util.SparseArray;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import com.tencent.mm.R;
import java.util.WeakHashMap;

/* loaded from: classes10.dex */
public class LuckyMoneyAutoScrollView extends RelativeLayout implements i {

    /* renamed from: d */
    public View f137265d;

    /* renamed from: e */
    public RelativeLayout f137266e;

    /* renamed from: f */
    public RelativeLayout f137267f;

    /* renamed from: g */
    public RelativeLayout f137268g;

    /* renamed from: h */
    public LuckyMoneyAutoScrollItem f137269h;

    /* renamed from: i */
    public LuckyMoneyAutoScrollItem f137270i;

    /* renamed from: m */
    public LuckyMoneyAutoScrollItem f137271m;

    /* renamed from: n */
    public RelativeLayout f137272n;

    /* renamed from: o */
    public RelativeLayout f137273o;

    /* renamed from: p */
    public RelativeLayout f137274p;

    /* renamed from: q */
    public ImageView f137275q;

    /* renamed from: r */
    public ImageView f137276r;

    /* renamed from: s */
    public ImageView f137277s;

    /* renamed from: t */
    public Context f137278t;

    /* renamed from: u */
    public String f137279u;

    /* renamed from: v */
    public String f137280v;

    /* renamed from: w */
    public String f137281w;

    /* renamed from: x */
    public boolean f137282x;

    /* renamed from: y */
    public l f137283y;

    public LuckyMoneyAutoScrollView(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet);
        this.f137279u = "0";
        this.f137280v = "0";
        this.f137281w = "0";
        this.f137282x = false;
        this.f137278t = context;
        View viewInflate = LayoutInflater.from(context).inflate(R.layout.btz, this);
        this.f137265d = viewInflate;
        this.f137269h = (LuckyMoneyAutoScrollItem) viewInflate.findViewById(R.id.sq);
        this.f137270i = (LuckyMoneyAutoScrollItem) viewInflate.findViewById(R.id.sr);
        this.f137271m = (LuckyMoneyAutoScrollItem) viewInflate.findViewById(R.id.ss);
        LuckyMoneyAutoScrollItem luckyMoneyAutoScrollItem = this.f137269h;
        WeakHashMap weakHashMap = g4.o1.f235921a;
        g4.x0.s(luckyMoneyAutoScrollItem, 2);
        g4.x0.s(this.f137270i, 2);
        g4.x0.s(this.f137271m, 2);
        this.f137272n = (RelativeLayout) viewInflate.findViewById(R.id.su);
        this.f137273o = (RelativeLayout) viewInflate.findViewById(R.id.sw);
        this.f137274p = (RelativeLayout) viewInflate.findViewById(R.id.sx);
        this.f137275q = (ImageView) viewInflate.findViewById(R.id.o4m);
        this.f137276r = (ImageView) viewInflate.findViewById(R.id.o4n);
        this.f137277s = (ImageView) viewInflate.findViewById(R.id.o4o);
        this.f137266e = (RelativeLayout) viewInflate.findViewById(R.id.hi2);
        this.f137267f = (RelativeLayout) viewInflate.findViewById(R.id.hi3);
        this.f137268g = (RelativeLayout) viewInflate.findViewById(R.id.hi4);
    }

    public void a() {
        this.f137269h.setVisibility(8);
        this.f137270i.setVisibility(8);
        this.f137271m.setVisibility(8);
        this.f137275q.setVisibility(0);
        this.f137276r.setVisibility(0);
        this.f137277s.setVisibility(0);
    }

    public void b() {
        this.f137282x = false;
        this.f137269h.setVisibility(0);
        this.f137270i.setVisibility(0);
        this.f137271m.setVisibility(0);
        this.f137275q.setVisibility(4);
        this.f137276r.setVisibility(4);
        this.f137277s.setVisibility(4);
    }

    public void c(int i16, int i17) {
        if (i16 <= 0 || i17 <= 0) {
            return;
        }
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) this.f137265d.getLayoutParams();
        layoutParams.height = i17;
        this.f137265d.setLayoutParams(layoutParams);
        this.f137265d.invalidate();
        LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) this.f137266e.getLayoutParams();
        layoutParams2.height = i17;
        layoutParams2.width = i16;
        this.f137266e.setLayoutParams(layoutParams2);
        this.f137266e.invalidate();
        LinearLayout.LayoutParams layoutParams3 = (LinearLayout.LayoutParams) this.f137267f.getLayoutParams();
        layoutParams3.height = i17;
        layoutParams3.width = i16;
        this.f137267f.setLayoutParams(layoutParams3);
        this.f137267f.invalidate();
        LinearLayout.LayoutParams layoutParams4 = (LinearLayout.LayoutParams) this.f137268g.getLayoutParams();
        layoutParams4.height = i17;
        layoutParams4.width = i16;
        layoutParams4.leftMargin = is4.a.b(getContext(), 3);
        this.f137268g.setLayoutParams(layoutParams4);
        this.f137268g.invalidate();
    }

    public void setFinalText(String str) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyAutoScrollView", "hy: setting text: %s", str);
        this.f137279u = str.substring(0, 1);
        this.f137280v = str.substring(2, 3);
        this.f137281w = str.substring(3, 4);
        this.f137269h.setFinalNumber(com.tencent.mm.sdk.platformtools.x8.O(this.f137279u, 0));
        this.f137270i.setFinalNumber(com.tencent.mm.sdk.platformtools.x8.O(this.f137280v, 0));
        this.f137271m.setFinalNumber(com.tencent.mm.sdk.platformtools.x8.O(this.f137281w, 0));
        ImageView imageView = this.f137275q;
        SparseArray sparseArray = LuckyMoneyAutoScrollItem.f137258m;
        imageView.setImageResource(((Integer) sparseArray.get(com.tencent.mm.sdk.platformtools.x8.O(this.f137279u, 0))).intValue());
        this.f137276r.setImageResource(((Integer) sparseArray.get(com.tencent.mm.sdk.platformtools.x8.O(this.f137280v, 0))).intValue());
        this.f137277s.setImageResource(((Integer) sparseArray.get(com.tencent.mm.sdk.platformtools.x8.O(this.f137281w, 0))).intValue());
        this.f137275q.setVisibility(4);
        this.f137276r.setVisibility(4);
        this.f137277s.setVisibility(4);
        this.f137269h.setOnScrollEndListener(this);
        this.f137270i.setOnScrollEndListener(this);
        this.f137271m.setOnScrollEndListener(this);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyAutoScrollView", "hy: first: %s, second :%s, third: %s", this.f137279u, this.f137280v, this.f137281w);
    }

    public LuckyMoneyAutoScrollView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, -1);
    }
}
