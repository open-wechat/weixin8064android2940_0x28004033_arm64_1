package com.tencent.mm.plugin.finder.view;

import android.content.Context;
import android.view.View;
import android.widget.CheckBox;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import com.tencent.mm.ui.MMFragmentActivity;
import wq4.nx4;

/* loaded from: classes2.dex */
public final class je extends FrameLayout {

    /* renamed from: d, reason: collision with root package name */
    public CheckBox f124433d;

    /* renamed from: e, reason: collision with root package name */
    public ImageView f124434e;

    /* renamed from: f, reason: collision with root package name */
    public com.tencent.mm.ui.widget.dialog.o3 f124435f;

    /* renamed from: g, reason: collision with root package name */
    public nx4 f124436g;

    /* renamed from: h, reason: collision with root package name */
    public boolean f124437h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public je(Context context) {
        super(context);
        kotlin.jvm.internal.o.g(context, "context");
        View viewInflate = View.inflate(context, R.layout.f45121b53, this);
        View viewFindViewById = viewInflate.findViewById(R.id.g7p);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        ((FrameLayout) viewFindViewById).setOnClickListener(new fe(this));
        View viewFindViewById2 = viewInflate.findViewById(R.id.f41864hn5);
        kotlin.jvm.internal.o.f(viewFindViewById2, "findViewById(...)");
        this.f124434e = (ImageView) viewFindViewById2;
        View viewFindViewById3 = viewInflate.findViewById(R.id.bdi);
        kotlin.jvm.internal.o.f(viewFindViewById3, "findViewById(...)");
        this.f124433d = (CheckBox) viewFindViewById3;
        View viewFindViewById4 = findViewById(R.id.ihy);
        kotlin.jvm.internal.o.f(viewFindViewById4, "findViewById(...)");
        ((LinearLayout) viewFindViewById4).setOnClickListener(new ge(this, context));
        View viewFindViewById5 = viewInflate.findViewById(R.id.oot);
        kotlin.jvm.internal.o.f(viewFindViewById5, "findViewById(...)");
        ((TextView) viewFindViewById5).setOnClickListener(new he(context));
        boolean z16 = !com.tencent.mm.sdk.platformtools.k2.j();
        if (z16) {
            ImageView imageView = this.f124434e;
            if (imageView == null) {
                kotlin.jvm.internal.o.o("guideImg");
                throw null;
            }
            imageView.setImageDrawable(getResources().getDrawable(R.drawable.c5h));
        } else {
            ImageView imageView2 = this.f124434e;
            if (imageView2 == null) {
                kotlin.jvm.internal.o.o("guideImg");
                throw null;
            }
            imageView2.setImageDrawable(getResources().getDrawable(R.drawable.c5g));
        }
        if (com.tencent.mm.ui.oj.C()) {
            if (z16) {
                ImageView imageView3 = this.f124434e;
                if (imageView3 == null) {
                    kotlin.jvm.internal.o.o("guideImg");
                    throw null;
                }
                imageView3.setImageDrawable(getResources().getDrawable(R.drawable.c5j));
            } else {
                ImageView imageView4 = this.f124434e;
                if (imageView4 == null) {
                    kotlin.jvm.internal.o.o("guideImg");
                    throw null;
                }
                imageView4.setImageDrawable(getResources().getDrawable(R.drawable.c5i));
            }
        }
        com.tencent.mm.ui.widget.dialog.o3 o3Var = new com.tencent.mm.ui.widget.dialog.o3(context, 2, 0);
        this.f124435f = o3Var;
        o3Var.v(1);
        com.tencent.mm.ui.widget.dialog.o3 o3Var2 = this.f124435f;
        if (o3Var2 == null) {
            kotlin.jvm.internal.o.o("bottomDialog");
            throw null;
        }
        o3Var2.w(getResources().getString(R.string.e5r));
        com.tencent.mm.ui.widget.dialog.o3 o3Var3 = this.f124435f;
        if (o3Var3 == null) {
            kotlin.jvm.internal.o.o("bottomDialog");
            throw null;
        }
        o3Var3.x(getResources().getColor(R.color.BW_0_Alpha_0_2));
        com.tencent.mm.ui.widget.dialog.o3 o3Var4 = this.f124435f;
        if (o3Var4 == null) {
            kotlin.jvm.internal.o.o("bottomDialog");
            throw null;
        }
        o3Var4.F = new ie(this, context);
        o3Var4.j(this);
        com.tencent.mm.ui.widget.dialog.o3 o3Var5 = this.f124435f;
        if (o3Var5 == null) {
            kotlin.jvm.internal.o.o("bottomDialog");
            throw null;
        }
        o3Var5.A();
        bv4.m mVarC = bv4.n0.c(fk2.f3.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        fk2.f3 f3Var = (fk2.f3) mVarC;
        jz jzVar = context instanceof MMFragmentActivity ? (jz) d05.z.f207384a.a((AppCompatActivity) context).a(jz.class) : null;
        fk2.f3.Ma(f3Var, 0, "poi_channelclaim_page", "", jzVar != null ? jzVar.J3() : null, null, 16, null);
    }

    public final void setPoiPrepare(nx4 nx4Var) {
        this.f124436g = nx4Var;
    }
}
