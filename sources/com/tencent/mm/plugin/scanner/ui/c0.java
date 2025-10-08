package com.tencent.mm.plugin.scanner.ui;

import android.graphics.Bitmap;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.x8;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* loaded from: classes13.dex */
public final class c0 extends BaseAdapter implements s20.e {

    /* renamed from: d, reason: collision with root package name */
    public final int f150180d;

    /* renamed from: e, reason: collision with root package name */
    public List f150181e = new ArrayList();

    /* renamed from: f, reason: collision with root package name */
    public final Map f150182f = new HashMap();

    /* renamed from: g, reason: collision with root package name */
    public final LayoutInflater f150183g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ d0 f150184h;

    public c0(d0 d0Var) {
        this.f150184h = d0Var;
        this.f150183g = null;
        this.f150183g = LayoutInflater.from(d0Var.L);
        ((r20.e) ((s20.f) bv4.n0.c(s20.f.class))).aa(this);
        this.f150180d = d0Var.L.getResources().getColor(R.color.f36051t9);
    }

    @Override // s20.e
    public void K4(String str, Bitmap bitmap) {
        ImageView imageView;
        if (bitmap == null || bitmap.isRecycled() || x8.K0(str)) {
            return;
        }
        Map map = this.f150182f;
        if (((WeakReference) ((HashMap) map).get(str)) == null || (imageView = (ImageView) ((WeakReference) ((HashMap) map).get(str)).get()) == null || !str.equals((String) imageView.getTag())) {
            return;
        }
        com.tencent.mm.sdk.platformtools.x3.h(new a0(this, imageView, bitmap));
    }

    @Override // android.widget.Adapter
    public int getCount() {
        return this.f150181e.size();
    }

    @Override // android.widget.Adapter
    public Object getItem(int i16) {
        return this.f150181e.get(i16);
    }

    @Override // android.widget.Adapter
    public long getItemId(int i16) {
        return 0L;
    }

    @Override // android.widget.Adapter
    public View getView(int i16, View view, ViewGroup viewGroup) {
        b0 b0Var;
        if (view == null) {
            view = this.f150183g.inflate(R.layout.ca_, viewGroup, false);
            b0Var = new b0(this);
            b0Var.f150174a = (ImageView) view.findViewById(R.id.gtm);
            b0Var.f150175b = (TextView) view.findViewById(R.id.gtl);
            view.setTag(b0Var);
        } else {
            b0Var = (b0) view.getTag();
        }
        com.tencent.mm.plugin.scanner.model.a aVar = (com.tencent.mm.plugin.scanner.model.a) this.f150181e.get(i16);
        s20.f fVar = (s20.f) bv4.n0.c(s20.f.class);
        y yVar = new y(aVar.f149475w);
        ((r20.e) fVar).getClass();
        Bitmap bitmapD = yy0.w0.d(yVar);
        if (bitmapD == null || bitmapD.isRecycled()) {
            b0Var.f150174a.setBackgroundColor(this.f150180d);
            b0Var.f150174a.setImageBitmap(null);
        } else {
            b0Var.f150174a.setImageBitmap(bitmapD);
            b0Var.f150174a.setBackgroundColor(0);
        }
        b0Var.f150174a.setOnClickListener(new z(this, aVar.f149467o, aVar));
        b0Var.f150174a.setTag(aVar.f149475w);
        ((HashMap) this.f150182f).put(aVar.f149475w, new WeakReference(b0Var.f150174a));
        b0Var.f150175b.setText(aVar.f149454b);
        return view;
    }
}
