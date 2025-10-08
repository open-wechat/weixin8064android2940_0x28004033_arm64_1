package com.tencent.mm.plugin.flash.view;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.LinearLayout;
import bv4.n0;
import com.tencent.mm.sdk.platformtools.m2;
import de5.c;
import hq2.g;
import iw1.d0;
import iw1.e0;
import oq2.b;
import oy1.e;
import rd5.t0;

/* loaded from: classes13.dex */
public class FaceNumberLayout extends LinearLayout {

    /* renamed from: h, reason: collision with root package name */
    public static final int f129071h;

    /* renamed from: d, reason: collision with root package name */
    public int f129072d;

    /* renamed from: e, reason: collision with root package name */
    public int f129073e;

    /* renamed from: f, reason: collision with root package name */
    public c f129074f;

    /* renamed from: g, reason: collision with root package name */
    public final Runnable f129075g;

    static {
        String str = g.f264343a;
        int iSa = ((e) ((e0) n0.c(e0.class))).sa(d0.clicfg_face_flash_read_number_interval, 1000);
        m2.j("MicroMsg.FaceFlashManagerConfig", "getFaceReadNumberTimeInterval %d", Integer.valueOf(iSa));
        f129071h = iSa;
    }

    public FaceNumberLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public void a() {
        m2.j("MicroMsg.FaceFlashManagerNumberView", "release", null);
        c cVar = this.f129074f;
        if (cVar != null && !cVar.isDone() && !this.f129074f.isCancelled()) {
            this.f129074f.cancel(false);
        }
        for (int i16 = 0; i16 < getChildCount(); i16++) {
            FaceNumberView faceNumberView = (FaceNumberView) getChildAt(i16);
            faceNumberView.getClass();
            faceNumberView.post(new oq2.c(faceNumberView));
        }
    }

    public void b() {
        m2.j("MicroMsg.FaceFlashManagerNumberView", "startShowNumber", null);
        c cVar = this.f129074f;
        if (cVar != null && !cVar.isDone() && !this.f129074f.isCancelled()) {
            this.f129074f.cancel(false);
        }
        this.f129074f = ((t0) t0.f344539d).B(this.f129075g);
    }

    public void setNumbers(String str) {
        m2.j("MicroMsg.FaceFlashManagerNumberView", "setNumbers %s", str);
        this.f129073e = str.length();
        this.f129072d = getChildCount();
        setWeightSum(this.f129073e);
        for (int i16 = 0; i16 < this.f129073e; i16++) {
            FaceNumberView faceNumberView = new FaceNumberView(getContext(), null);
            faceNumberView.setNumber(String.valueOf(str.charAt(i16)));
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(0, -2);
            layoutParams.weight = 1.0f;
            layoutParams.gravity = 1;
            addView(faceNumberView, layoutParams);
        }
    }

    public FaceNumberLayout(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16, 0);
        this.f129072d = 0;
        this.f129073e = 0;
        this.f129075g = new b(this);
    }
}
