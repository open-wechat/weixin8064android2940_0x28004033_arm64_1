package com.tencent.mm.plugin.luckymoney.ui;

import android.content.Context;
import android.os.CountDownTimer;
import android.util.AttributeSet;
import android.util.SparseArray;
import android.widget.ListAdapter;
import android.widget.ListView;
import com.tencent.mm.R;

/* loaded from: classes10.dex */
public class LuckyMoneyAutoScrollItem extends ListView {

    /* renamed from: m */
    public static final SparseArray f137258m;

    /* renamed from: d */
    public Context f137259d;

    /* renamed from: e */
    public long f137260e;

    /* renamed from: f */
    public int f137261f;

    /* renamed from: g */
    public int f137262g;

    /* renamed from: h */
    public CountDownTimer f137263h;

    /* renamed from: i */
    public i f137264i;

    static {
        SparseArray sparseArray = new SparseArray();
        f137258m = sparseArray;
        sparseArray.put(0, Integer.valueOf(R.drawable.cby));
        sparseArray.put(1, Integer.valueOf(R.drawable.cbz));
        sparseArray.put(2, Integer.valueOf(R.drawable.cc0));
        sparseArray.put(3, Integer.valueOf(R.drawable.cc1));
        sparseArray.put(4, Integer.valueOf(R.drawable.cc2));
        sparseArray.put(5, Integer.valueOf(R.drawable.cc3));
        sparseArray.put(6, Integer.valueOf(R.drawable.cc4));
        sparseArray.put(7, Integer.valueOf(R.drawable.cc5));
        sparseArray.put(8, Integer.valueOf(R.drawable.cc6));
        sparseArray.put(9, Integer.valueOf(R.drawable.cc7));
    }

    public LuckyMoneyAutoScrollItem(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet);
        this.f137260e = 900L;
        this.f137261f = 0;
        this.f137262g = 0;
        this.f137264i = null;
        this.f137259d = context;
        setAdapter((ListAdapter) new h(this, null));
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyAutoScrollView", "hy: scroll height is: %d", Integer.valueOf((int) ((this.f137259d.getResources().getDisplayMetrics().density * 60.0f) + 0.5f)));
    }

    public static void setResouceMap(SparseArray<Integer> sparseArray) {
        SparseArray sparseArray2 = f137258m;
        sparseArray2.clear();
        for (int i16 = 0; i16 < sparseArray.size(); i16++) {
            int iKeyAt = sparseArray.keyAt(i16);
            sparseArray2.put(iKeyAt, sparseArray.get(iKeyAt));
        }
    }

    public void b() {
        CountDownTimer countDownTimer = this.f137263h;
        if (countDownTimer != null) {
            countDownTimer.cancel();
        }
        com.tencent.mm.sdk.platformtools.x3.h(new f(this, (this.f137261f * 50) + this.f137260e));
    }

    public void setFinalNumber(int i16) {
        this.f137261f = i16;
    }

    public void setOnScrollEndListener(i iVar) {
        this.f137264i = iVar;
    }

    public void setScrollTime(long j16) {
        this.f137260e = j16;
    }

    public LuckyMoneyAutoScrollItem(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, -1);
    }
}
