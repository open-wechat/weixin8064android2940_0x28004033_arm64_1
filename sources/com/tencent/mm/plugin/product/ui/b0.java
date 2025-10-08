package com.tencent.mm.plugin.product.ui;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes12.dex */
public class b0 extends androidx.viewpager.widget.a {

    /* renamed from: d */
    public final Context f144466d;

    /* renamed from: f */
    public ArrayList f144468f;

    /* renamed from: g */
    public x f144469g = null;

    /* renamed from: e */
    public List f144467e = null;

    public b0(Context context) {
        this.f144466d = context;
    }

    @Override // androidx.viewpager.widget.a
    public void destroyItem(ViewGroup viewGroup, int i16, Object obj) {
        ArrayList arrayList = this.f144468f;
        if (arrayList != null) {
            viewGroup.removeView(((a0) arrayList.get(i16)).f144462d);
        }
    }

    @Override // androidx.viewpager.widget.a
    public int getCount() {
        List list = this.f144467e;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    @Override // androidx.viewpager.widget.a
    public int getItemPosition(Object obj) {
        return -2;
    }

    @Override // androidx.viewpager.widget.a
    public Object instantiateItem(ViewGroup viewGroup, int i16) {
        ArrayList arrayList = this.f144468f;
        if (arrayList == null) {
            return instantiateItem((View) viewGroup, i16);
        }
        viewGroup.addView(((a0) arrayList.get(i16)).f144462d, 0);
        return ((a0) this.f144468f.get(i16)).f144462d;
    }

    @Override // androidx.viewpager.widget.a
    public boolean isViewFromObject(View view, Object obj) {
        return view == obj;
    }
}
