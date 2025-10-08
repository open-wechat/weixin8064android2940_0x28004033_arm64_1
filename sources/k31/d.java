package k31;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.RelativeLayout;
import com.tencent.mm.R;
import com.tencent.mm.plugin.appbrand.k6;
import com.tencent.mm.plugin.appbrand.widget.d0;
import com.tencent.mm.sdk.platformtools.a3;
import di5.l;
import kotlin.jvm.internal.o;

/* loaded from: classes8.dex */
public final class d implements d0 {

    /* renamed from: a */
    public View f285978a;

    /* renamed from: b */
    public ImageButton f285979b;

    /* renamed from: c */
    public ImageButton f285980c;

    @Override // com.tencent.mm.plugin.appbrand.widget.d0
    public int a() {
        return R.id.hbt;
    }

    @Override // com.tencent.mm.plugin.appbrand.widget.d0
    public void b(Context context, String data, l onWidgetCreated) {
        o.g(context, "context");
        o.g(data, "data");
        o.g(onWidgetCreated, "onWidgetCreated");
    }

    @Override // com.tencent.mm.plugin.appbrand.widget.d0
    public RelativeLayout.LayoutParams c() {
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -2);
        layoutParams.rightMargin = is4.a.b(a3.f181960a, 16);
        layoutParams.leftMargin = is4.a.b(a3.f181960a, 16);
        return layoutParams;
    }

    @Override // com.tencent.mm.plugin.appbrand.widget.d0
    public View d(Context context, String data) {
        o.g(context, "context");
        o.g(data, "data");
        View viewInflate = LayoutInflater.from(context).inflate(R.layout.do_res_0x7f0c0111, (ViewGroup) null);
        this.f285979b = (ImageButton) viewInflate.findViewById(R.id.ham);
        this.f285980c = (ImageButton) viewInflate.findViewById(R.id.hqb);
        this.f285978a = viewInflate;
        return viewInflate;
    }

    public final void e(k6 runtime) {
        o.g(runtime, "runtime");
        ImageButton imageButton = this.f285979b;
        if (imageButton != null) {
            imageButton.setOnClickListener(new b(runtime));
        }
        ImageButton imageButton2 = this.f285980c;
        if (imageButton2 != null) {
            imageButton2.setOnClickListener(new c(runtime));
        }
    }
}
