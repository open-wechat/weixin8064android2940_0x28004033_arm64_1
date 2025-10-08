package vf2;

import android.content.Context;
import android.util.DisplayMetrics;
import android.view.Display;
import android.view.WindowManager;
import android.widget.ImageView;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.ui.oj;
import com.tencent.mm.ui.widget.imageview.WeImageView;

/* loaded from: classes9.dex */
public final class q {

    /* renamed from: a, reason: collision with root package name */
    public final ea.i f381366a;

    /* renamed from: b, reason: collision with root package name */
    public final int f381367b;

    /* renamed from: c, reason: collision with root package name */
    public final TextView f381368c;

    /* renamed from: d, reason: collision with root package name */
    public final WeImageView f381369d;

    /* renamed from: e, reason: collision with root package name */
    public final ImageView f381370e;

    public q(ea.i tab, int i16) {
        ImageView imageView;
        kotlin.jvm.internal.o.g(tab, "tab");
        this.f381366a = tab;
        this.f381367b = i16;
        oh5.g gVarA = oh5.h.a(new o(this));
        oh5.g gVarA2 = oh5.h.a(new p(this));
        tab.f219935a = this;
        Context context = a3.f181960a;
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        Object systemService = context.getSystemService("window");
        kotlin.jvm.internal.o.e(systemService, "null cannot be cast to non-null type android.view.WindowManager");
        DisplayMetrics displayMetrics = new DisplayMetrics();
        Display defaultDisplay = ((WindowManager) systemService).getDefaultDisplay();
        if (defaultDisplay != null) {
            defaultDisplay.getMetrics(displayMetrics);
        }
        float f16 = (displayMetrics.density * 15.0f) / context.getResources().getDisplayMetrics().density;
        if (i16 != 1006) {
            switch (i16) {
                case 1001:
                    tab.d(R.layout.c6d);
                    TextView textView = ((zf2.b) ((oh5.n) gVarA).getValue()).f444597c;
                    kotlin.jvm.internal.o.d(textView);
                    this.f381368c = textView;
                    ImageView imageView2 = ((zf2.b) ((oh5.n) gVarA).getValue()).f444596b;
                    kotlin.jvm.internal.o.d(imageView2);
                    this.f381370e = imageView2;
                    imageView2.setImageResource(R.raw.finder_live_icon);
                    textView.setTextSize(1, f16);
                    break;
                case 1002:
                    break;
                case 1003:
                    tab.d(R.layout.c6e);
                    zf2.c cVar = (zf2.c) ((oh5.n) gVarA2).getValue();
                    TextView textView2 = cVar != null ? cVar.f444600c : null;
                    kotlin.jvm.internal.o.d(textView2);
                    this.f381368c = textView2;
                    textView2.setTextSize(1, f16);
                    zf2.c cVar2 = (zf2.c) ((oh5.n) gVarA2).getValue();
                    WeImageView weImageView = cVar2 != null ? cVar2.f444601d : null;
                    kotlin.jvm.internal.o.d(weImageView);
                    this.f381369d = weImageView;
                    zf2.c cVar3 = (zf2.c) ((oh5.n) gVarA2).getValue();
                    imageView = cVar3 != null ? cVar3.f444599b : null;
                    kotlin.jvm.internal.o.d(imageView);
                    this.f381370e = imageView;
                    if (!((d60.e) ((e60.e) bv4.n0.c(e60.e.class))).aa()) {
                        weImageView.setVisibility(0);
                        break;
                    } else {
                        weImageView.setVisibility(4);
                        break;
                    }
                default:
                    tab.d(R.layout.aka);
                    break;
            }
        }
        tab.d(R.layout.c6d);
        zf2.b bVar = (zf2.b) ((oh5.n) gVarA).getValue();
        TextView textView3 = bVar != null ? bVar.f444597c : null;
        kotlin.jvm.internal.o.d(textView3);
        this.f381368c = textView3;
        zf2.b bVar2 = (zf2.b) ((oh5.n) gVarA).getValue();
        imageView = bVar2 != null ? bVar2.f444596b : null;
        kotlin.jvm.internal.o.d(imageView);
        this.f381370e = imageView;
        textView3.setTextSize(1, f16);
    }

    public final void a(boolean z16) {
        TextView textView = this.f381368c;
        if (textView != null) {
            if (z16) {
                oj.o0(textView.getPaint(), 0.8f);
            } else {
                textView.getPaint().setFakeBoldText(false);
                textView.getPaint().setStrokeWidth(0.0f);
            }
        }
    }
}
