package com.tencent.matrix.trace.view;

import android.widget.TextView;
import com.tencent.matrix.trace.view.FloatFrameView;
import java.util.LinkedList;
import ti.i;

/* loaded from: classes15.dex */
public class b implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ float f34485d;

    /* renamed from: e */
    public final /* synthetic */ String f34486e;

    /* renamed from: f */
    public final /* synthetic */ String f34487f;

    /* renamed from: g */
    public final /* synthetic */ String f34488g;

    /* renamed from: h */
    public final /* synthetic */ String f34489h;

    /* renamed from: i */
    public final /* synthetic */ String f34490i;

    /* renamed from: m */
    public final /* synthetic */ String f34491m;

    /* renamed from: n */
    public final /* synthetic */ String f34492n;

    /* renamed from: o */
    public final /* synthetic */ String f34493o;

    /* renamed from: p */
    public final /* synthetic */ String f34494p;

    /* renamed from: q */
    public final /* synthetic */ String f34495q;

    /* renamed from: r */
    public final /* synthetic */ int[] f34496r;

    /* renamed from: s */
    public final /* synthetic */ int[] f34497s;

    /* renamed from: t */
    public final /* synthetic */ i f34498t;

    public b(i iVar, float f16, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, int[] iArr, int[] iArr2) {
        this.f34498t = iVar;
        this.f34485d = f16;
        this.f34486e = str;
        this.f34487f = str2;
        this.f34488g = str3;
        this.f34489h = str4;
        this.f34490i = str5;
        this.f34491m = str6;
        this.f34492n = str7;
        this.f34493o = str8;
        this.f34494p = str9;
        this.f34495q = str10;
        this.f34496r = iArr;
        this.f34497s = iArr2;
    }

    @Override // java.lang.Runnable
    public void run() {
        i iVar = this.f34498t;
        FloatFrameView.LineChartView lineChartView = iVar.f364663d.f34442e;
        float f16 = this.f34485d;
        int i16 = iVar.f364672m;
        lineChartView.getClass();
        a aVar = new a(lineChartView, (int) f16, i16);
        LinkedList linkedList = lineChartView.f34465h;
        if (linkedList.size() >= 50) {
            linkedList.removeLast();
        }
        linkedList.addFirst(aVar);
        lineChartView.invalidate();
        iVar.f364663d.f34441d.setText(String.format("%.2f FPS", Float.valueOf(f16)));
        iVar.f364663d.f34441d.setTextColor(iVar.f364672m);
        iVar.f364663d.f34444g.setText(this.f34486e);
        iVar.f364663d.f34445h.setText(this.f34487f);
        iVar.f364663d.f34446i.setText(this.f34488g);
        iVar.f364663d.f34447m.setText(this.f34489h);
        iVar.f364663d.f34448n.setText(this.f34490i);
        iVar.f364663d.f34449o.setText(this.f34491m);
        iVar.f364663d.f34450p.setText(this.f34492n);
        iVar.f364663d.f34451q.setText(this.f34493o);
        if (i.f364659q >= 31) {
            iVar.f364663d.f34452r.setText(this.f34494p);
        } else {
            iVar.f364663d.f34452r.setText("gpu: unusable");
        }
        iVar.f364663d.f34453s.setText(this.f34495q);
        TextView textView = iVar.f364663d.f34454t;
        int[] iArr = this.f34496r;
        textView.setText(String.valueOf(iArr[1]));
        iVar.f364663d.f34455u.setText(String.valueOf(iArr[2]));
        iVar.f364663d.f34456v.setText(String.valueOf(iArr[3]));
        iVar.f364663d.f34457w.setText(String.valueOf(iArr[4]));
        TextView textView2 = iVar.f364663d.f34458x;
        int[] iArr2 = this.f34497s;
        textView2.setText(String.valueOf(iArr2[1]));
        iVar.f364663d.f34459y.setText(String.valueOf(iArr2[2]));
        iVar.f364663d.f34460z.setText(String.valueOf(iArr2[3]));
        iVar.f364663d.A.setText(String.valueOf(iArr2[4]));
    }
}
