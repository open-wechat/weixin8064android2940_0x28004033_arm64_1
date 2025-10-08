package wd3;

import android.graphics.Bitmap;
import android.widget.ImageView;
import android.widget.TextView;
import com.tencent.mm.plugin.order.ui.MallOrderProductListUI;

/* loaded from: classes10.dex */
public class n implements s20.e {

    /* renamed from: d, reason: collision with root package name */
    public ImageView f391233d;

    /* renamed from: e, reason: collision with root package name */
    public String f391234e;

    /* renamed from: f, reason: collision with root package name */
    public TextView f391235f;

    /* renamed from: g, reason: collision with root package name */
    public TextView f391236g;

    /* renamed from: h, reason: collision with root package name */
    public TextView f391237h;

    /* renamed from: i, reason: collision with root package name */
    public TextView f391238i;

    /* renamed from: m, reason: collision with root package name */
    public TextView f391239m;

    public n(MallOrderProductListUI mallOrderProductListUI, k kVar) {
    }

    @Override // s20.e
    public void K4(String str, Bitmap bitmap) {
        if (str == null || !str.equals(this.f391234e)) {
            return;
        }
        this.f391233d.post(new m(this, bitmap));
    }
}
