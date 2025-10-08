package com.tencent.mm.plugin.finder.ui;

import android.app.Dialog;
import android.content.res.Resources;
import android.graphics.Point;
import android.graphics.RectF;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import com.tencent.mm.R;
import com.tencent.mm.plugin.gallery.picker.view.WxMediaCropLayout;
import kotlin.Metadata;

@tw4.a(16)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/plugin/finder/ui/FinderCropAvatarUI;", "Lcom/tencent/mm/plugin/finder/ui/MMFinderUI;", "<init>", "()V", "plugin-finder-publish_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes3.dex */
public final class FinderCropAvatarUI extends MMFinderUI {
    public static final /* synthetic */ int E = 0;
    public Dialog C;

    /* renamed from: r, reason: collision with root package name */
    public String f120869r;

    /* renamed from: s, reason: collision with root package name */
    public String f120870s;

    /* renamed from: t, reason: collision with root package name */
    public WxMediaCropLayout f120871t;

    /* renamed from: w, reason: collision with root package name */
    public int f120874w;

    /* renamed from: q, reason: collision with root package name */
    public final String f120868q = "Finder.FinderCropAvatarUI";

    /* renamed from: u, reason: collision with root package name */
    public final oh5.g f120872u = oh5.h.a(new k4(this));

    /* renamed from: v, reason: collision with root package name */
    public final oh5.g f120873v = oh5.h.a(new l4(this));

    /* renamed from: x, reason: collision with root package name */
    public final double f120875x = 1.7777777777777777d;

    /* renamed from: y, reason: collision with root package name */
    public final oh5.g f120876y = oh5.h.a(new y4(this));

    /* renamed from: z, reason: collision with root package name */
    public final oh5.g f120877z = oh5.h.a(new x4(this));
    public final oh5.g A = oh5.h.a(new m4(this));
    public final oh5.g B = oh5.h.a(new j4(this));
    public final Runnable D = new w4(this);

    public final RectF T6() {
        Point pointH = com.tencent.mm.ui.oj.h(getContext());
        float dimension = pointH.x - getContext().getResources().getDimension(R.dimen.f36535df);
        float f16 = (pointH.y - dimension) / 2;
        return new RectF(getContext().getResources().getDimension(R.dimen.f36518cz), f16, getContext().getResources().getDimension(R.dimen.f36518cz) + dimension, dimension + f16);
    }

    @Override // com.tencent.mm.plugin.finder.ui.MMFinderUI, com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.afw;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public void initView() throws Resources.NotFoundException {
        float f16;
        float f17;
        float f18;
        View viewFindViewById = findViewById(R.id.f42982m81);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        WxMediaCropLayout wxMediaCropLayout = (WxMediaCropLayout) viewFindViewById;
        this.f120871t = wxMediaCropLayout;
        wxMediaCropLayout.setShowBorder(false);
        oh5.g gVar = this.f120872u;
        if (((Number) ((oh5.n) gVar).getValue()).intValue() == 0) {
            WxMediaCropLayout wxMediaCropLayout2 = this.f120871t;
            if (wxMediaCropLayout2 == null) {
                kotlin.jvm.internal.o.o("roundCropLayout");
                throw null;
            }
            wxMediaCropLayout2.f(T6(), cj3.o.f24217d);
        } else if (((Number) ((oh5.n) gVar).getValue()).intValue() == 1) {
            if (((Number) ((oh5.n) this.f120873v).getValue()).intValue() == 1) {
                WxMediaCropLayout wxMediaCropLayout3 = this.f120871t;
                if (wxMediaCropLayout3 == null) {
                    kotlin.jvm.internal.o.o("roundCropLayout");
                    throw null;
                }
                float dimension = getContext().getResources().getDimension(R.dimen.f36518cz);
                float dimension2 = getContext().getResources().getDimension(R.dimen.f36518cz);
                float f19 = 2;
                float f26 = getContext().getResources().getDisplayMetrics().heightPixels / f19;
                float f27 = getContext().getResources().getDisplayMetrics().widthPixels - (f19 * dimension);
                float f28 = ((float) (this.f120875x / 2)) * f27;
                if (f26 >= f28 + dimension2) {
                    dimension2 = f26 - f28;
                    f18 = f26 + f28;
                } else {
                    f18 = getContext().getResources().getDisplayMetrics().heightPixels - dimension2;
                }
                wxMediaCropLayout3.f(new RectF(dimension, dimension2, f27 + dimension, f18), cj3.o.f24219f);
            } else {
                WxMediaCropLayout wxMediaCropLayout4 = this.f120871t;
                if (wxMediaCropLayout4 == null) {
                    kotlin.jvm.internal.o.o("roundCropLayout");
                    throw null;
                }
                wxMediaCropLayout4.f(T6(), cj3.o.f24219f);
            }
        } else if (((Number) ((oh5.n) gVar).getValue()).intValue() == 2) {
            float dimension3 = getContext().getResources().getDimension(R.dimen.f36511cs);
            WxMediaCropLayout wxMediaCropLayout5 = this.f120871t;
            if (wxMediaCropLayout5 == null) {
                kotlin.jvm.internal.o.o("roundCropLayout");
                throw null;
            }
            float f29 = 2;
            float fC = r4.c() - (f29 * dimension3);
            float f36 = (1.0f * fC) / f29;
            float fA = com.tencent.mm.plugin.finder.assist.j8.f96799a.a() / 2;
            if (f36 + dimension3 > fA) {
                f17 = (r4 * 2) - dimension3;
                f16 = dimension3;
            } else {
                f16 = fA - f36;
                f17 = f36 + fA;
            }
            wxMediaCropLayout5.f(new RectF(dimension3, f16, fC + dimension3, f17), cj3.o.f24219f);
        } else {
            WxMediaCropLayout wxMediaCropLayout6 = this.f120871t;
            if (wxMediaCropLayout6 == null) {
                kotlin.jvm.internal.o.o("roundCropLayout");
                throw null;
            }
            wxMediaCropLayout6.f(T6(), cj3.o.f24218e);
        }
        WxMediaCropLayout wxMediaCropLayout7 = this.f120871t;
        if (wxMediaCropLayout7 == null) {
            kotlin.jvm.internal.o.o("roundCropLayout");
            throw null;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        String str = this.f120869r;
        kotlin.jvm.internal.o.d(str);
        WxMediaCropLayout.g(wxMediaCropLayout7, jCurrentTimeMillis, str, true, null, null, 24, null);
    }

    @Override // com.tencent.mm.plugin.finder.ui.MMFinderUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) throws Resources.NotFoundException {
        requestWindowFeature(1);
        super.onCreate(bundle);
        getWindow().setFlags(201327616, 201327616);
        setLightNavigationbarIcon();
        View viewFindViewById = findViewById(R.id.cmu);
        viewFindViewById.setPadding(0, 0, 0, com.tencent.mm.ui.nk.c(getContext()));
        viewFindViewById.post(new n4(viewFindViewById, this));
        setActionbarColor(R.color.a9e);
        this.f120869r = getIntent().getStringExtra("key_source_img_path");
        this.f120870s = getIntent().getStringExtra("key_result_file_name");
        this.f120874w = getIntent().getIntExtra("key_crop_source", 0);
        setMMTitle("");
        setActionbarColor(getResources().getColor(R.color.BW_0));
        initView();
        oh5.g gVar = this.A;
        Button button = (Button) ((oh5.n) gVar).getValue();
        kotlin.jvm.internal.o.f(button, "<get-finishBtn>(...)");
        com.tencent.mm.ui.sj.a(button);
        ((Button) ((oh5.n) gVar).getValue()).setOnClickListener(new q4(this));
        setBackBtn(new r4(this));
        ((View) ((oh5.n) this.f120877z).getValue()).setOnClickListener(new s4(this));
        oh5.g gVar2 = this.B;
        Button button2 = (Button) ((oh5.n) gVar2).getValue();
        kotlin.jvm.internal.o.f(button2, "<get-cancelBtn>(...)");
        com.tencent.mm.ui.sj.a(button2);
        ((Button) ((oh5.n) gVar2).getValue()).setOnClickListener(new t4(this));
        ((View) ((oh5.n) this.f120876y).getValue()).setOnClickListener(new u4(this));
    }
}
