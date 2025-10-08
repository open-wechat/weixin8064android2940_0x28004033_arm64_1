package com.tencent.mm.ui.tools;

import android.graphics.Bitmap;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.TextView;
import com.tencent.mm.R;
import java.io.IOException;
import java.io.InputStream;

/* loaded from: classes13.dex */
public class s2 extends BaseAdapter {

    /* renamed from: d, reason: collision with root package name */
    public int f197400d = 0;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ FilterImageView f197401e;

    public s2(FilterImageView filterImageView) {
        this.f197401e = filterImageView;
    }

    @Override // android.widget.Adapter
    public int getCount() {
        u2[] u2VarArr = FilterImageView.f196819r;
        return 12;
    }

    @Override // android.widget.Adapter
    public Object getItem(int i16) {
        return FilterImageView.f196819r[i16];
    }

    @Override // android.widget.Adapter
    public long getItemId(int i16) {
        return i16;
    }

    @Override // android.widget.Adapter
    public View getView(int i16, View view, ViewGroup viewGroup) throws IOException {
        r2 r2Var;
        u2 u2Var = FilterImageView.f196819r[i16];
        FilterImageView filterImageView = this.f197401e;
        if (view == null || !(view.getTag() instanceof r2)) {
            view = View.inflate(filterImageView.f196820d, R.layout.f44874ad5, null);
            r2Var = new r2(this);
            r2Var.f197383a = (TextView) view.findViewById(R.id.e4z);
            r2Var.f197384b = (ImageView) view.findViewById(R.id.e4y);
            view.setTag(r2Var);
        } else {
            r2Var = (r2) view.getTag();
            Bitmap bitmap = r2Var.f197385c;
            if (bitmap != null) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FilterView", "recycle bitmap:%s", bitmap.toString());
                r2Var.f197385c.recycle();
            }
        }
        TextView textView = r2Var.f197383a;
        t2 t2Var = u2Var.f197435a;
        t2Var.getClass();
        String strD = com.tencent.mm.sdk.platformtools.k2.d();
        textView.setText(strD.equals("zh_CN") ? t2Var.f197414a : (strD.equals("zh_TW") || strD.equals("zh_HK")) ? t2Var.f197415b : t2Var.f197416c);
        try {
            InputStream inputStreamOpen = filterImageView.f196820d.getAssets().open("filter/" + u2Var.f197439e);
            r2Var.f197385c = com.tencent.mm.sdk.platformtools.x.K(inputStreamOpen);
            inputStreamOpen.close();
            r2Var.f197384b.setImageBitmap(r2Var.f197385c);
        } catch (IOException e16) {
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.FilterView", e16, "", new Object[0]);
        }
        view.setLayoutParams(new ViewGroup.LayoutParams(-2, -2));
        if (i16 == this.f197400d) {
            view.findViewById(R.id.e4y).setBackgroundResource(R.drawable.bgq);
        } else {
            view.findViewById(R.id.e4y).setBackgroundResource(R.drawable.bgr);
        }
        return view;
    }
}
