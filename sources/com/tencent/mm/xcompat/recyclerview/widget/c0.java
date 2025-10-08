package com.tencent.mm.xcompat.recyclerview.widget;

import android.view.View;
import com.tencent.mm.xcompat.recyclerview.widget.RecyclerView;
import java.util.List;

/* loaded from: classes14.dex */
public class c0 {

    /* renamed from: b, reason: collision with root package name */
    public int f201097b;

    /* renamed from: c, reason: collision with root package name */
    public int f201098c;

    /* renamed from: d, reason: collision with root package name */
    public int f201099d;

    /* renamed from: e, reason: collision with root package name */
    public int f201100e;

    /* renamed from: f, reason: collision with root package name */
    public int f201101f;

    /* renamed from: g, reason: collision with root package name */
    public int f201102g;

    /* renamed from: j, reason: collision with root package name */
    public int f201105j;

    /* renamed from: l, reason: collision with root package name */
    public boolean f201107l;

    /* renamed from: a, reason: collision with root package name */
    public boolean f201096a = true;

    /* renamed from: h, reason: collision with root package name */
    public int f201103h = 0;

    /* renamed from: i, reason: collision with root package name */
    public int f201104i = 0;

    /* renamed from: k, reason: collision with root package name */
    public List f201106k = null;

    public void a(View view) {
        int iA;
        int size = this.f201106k.size();
        View view2 = null;
        int i16 = Integer.MAX_VALUE;
        for (int i17 = 0; i17 < size; i17++) {
            View view3 = ((y1) this.f201106k.get(i17)).f201325d;
            RecyclerView.LayoutParams layoutParams = (RecyclerView.LayoutParams) view3.getLayoutParams();
            if (view3 != view && !layoutParams.f201047a.r() && (iA = (layoutParams.a() - this.f201099d) * this.f201100e) >= 0 && iA < i16) {
                view2 = view3;
                if (iA == 0) {
                    break;
                } else {
                    i16 = iA;
                }
            }
        }
        if (view2 == null) {
            this.f201099d = -1;
        } else {
            this.f201099d = ((RecyclerView.LayoutParams) view2.getLayoutParams()).a();
        }
    }
}
