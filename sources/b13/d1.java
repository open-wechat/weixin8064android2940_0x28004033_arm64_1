package b13;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.location_soso.ViewManager;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes13.dex */
public class d1 implements c {

    /* renamed from: d, reason: collision with root package name */
    public boolean f10988d = true;

    /* renamed from: e, reason: collision with root package name */
    public double f10989e = 1000000.0d;

    /* renamed from: f, reason: collision with root package name */
    public double f10990f = 1000000.0d;

    /* renamed from: g, reason: collision with root package name */
    public TextView f10991g;

    /* renamed from: h, reason: collision with root package name */
    public ProgressBar f10992h;

    /* renamed from: i, reason: collision with root package name */
    public final ImageView f10993i;

    /* renamed from: m, reason: collision with root package name */
    public final FrameLayout f10994m;

    /* renamed from: n, reason: collision with root package name */
    public TextView f10995n;

    /* renamed from: o, reason: collision with root package name */
    public String f10996o;

    /* renamed from: p, reason: collision with root package name */
    public final ViewManager f10997p;

    /* renamed from: q, reason: collision with root package name */
    public final Context f10998q;

    public d1(c13.h hVar, Context context, boolean z16) {
        this.f10998q = context;
        ImageView imageView = new ImageView(context);
        this.f10993i = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER_CROP);
        this.f10994m = (FrameLayout) View.inflate(context, R.layout.bwy, null);
        if (z16) {
            imageView.setBackgroundResource(R.drawable.f38748ap3);
            imageView.setImageResource(R.drawable.c8i);
        } else {
            imageView.setImageResource(js4.d.b() ? R.drawable.c8k : R.drawable.c8j);
        }
        this.f10997p = (ViewManager) hVar.getViewManager();
    }

    public void a(float f16) {
        m2.j("ZItemOverlay", "setArrowIvAlpha:%s", Float.valueOf(f16));
        ImageView imageView = this.f10993i;
        imageView.getDrawable().setAlpha((int) (255.0f * f16));
        imageView.setAlpha(f16);
        this.f10997p.updateMarkerView(imageView);
    }

    @Override // b13.c
    public String getPreText() {
        return "";
    }

    @Override // b13.c
    public void setText(String str) {
        FrameLayout frameLayout = this.f10994m;
        this.f10991g = (TextView) frameLayout.findViewById(R.id.inx);
        this.f10992h = (ProgressBar) frameLayout.findViewById(R.id.ine);
        this.f10995n = (TextView) frameLayout.findViewById(R.id.inp);
        if (str == null || str.equals("")) {
            this.f10992h.setVisibility(0);
        } else {
            this.f10992h.setVisibility(8);
            this.f10991g.setVisibility(0);
            this.f10991g.setText(str);
        }
        String str2 = this.f10996o;
        if (str2 == null || str2.equals("")) {
            this.f10995n.setText("");
            this.f10995n.setVisibility(8);
        } else {
            this.f10995n.setVisibility(0);
            this.f10995n.setText(this.f10996o);
        }
        if (this.f10988d) {
            this.f10997p.updateViewLayout(this.f10993i, this.f10989e, this.f10990f, false);
        }
    }
}
