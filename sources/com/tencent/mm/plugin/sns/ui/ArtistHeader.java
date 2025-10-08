package com.tencent.mm.plugin.sns.ui;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import com.tencent.midas.data.APMidasPluginInfo;
import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public class ArtistHeader extends LinearLayout implements com.tencent.mm.plugin.sns.model.h0 {

    /* renamed from: d, reason: collision with root package name */
    public wq4.ea f156467d;

    /* renamed from: e, reason: collision with root package name */
    public k0 f156468e;

    /* renamed from: f, reason: collision with root package name */
    public com.tencent.mm.ui.widget.dialog.h2 f156469f;

    /* renamed from: g, reason: collision with root package name */
    public ImageView f156470g;

    /* renamed from: h, reason: collision with root package name */
    public ProgressBar f156471h;

    /* renamed from: i, reason: collision with root package name */
    public View f156472i;

    /* renamed from: m, reason: collision with root package name */
    public Context f156473m;

    public ArtistHeader(Context context) {
        super(context);
        this.f156467d = null;
        this.f156469f = null;
        this.f156473m = null;
        d(context);
    }

    public static /* synthetic */ com.tencent.mm.ui.widget.dialog.h2 a(ArtistHeader artistHeader) {
        SnsMethodCalculate.markStartTimeMs("access$000", "com.tencent.mm.plugin.sns.ui.ArtistHeader");
        com.tencent.mm.ui.widget.dialog.h2 h2Var = artistHeader.f156469f;
        SnsMethodCalculate.markEndTimeMs("access$000", "com.tencent.mm.plugin.sns.ui.ArtistHeader");
        return h2Var;
    }

    public static /* synthetic */ wq4.ea b(ArtistHeader artistHeader) {
        SnsMethodCalculate.markStartTimeMs("access$100", "com.tencent.mm.plugin.sns.ui.ArtistHeader");
        wq4.ea eaVar = artistHeader.f156467d;
        SnsMethodCalculate.markEndTimeMs("access$100", "com.tencent.mm.plugin.sns.ui.ArtistHeader");
        return eaVar;
    }

    public static void c(ArtistHeader artistHeader, Bitmap bitmap) {
        SnsMethodCalculate.markStartTimeMs("access$500", "com.tencent.mm.plugin.sns.ui.ArtistHeader");
        artistHeader.getClass();
        SnsMethodCalculate.markStartTimeMs("showHDAvatar", "com.tencent.mm.plugin.sns.ui.ArtistHeader");
        ImageView imageView = artistHeader.f156470g;
        if (imageView != null) {
            imageView.setImageBitmap(bitmap);
        }
        SnsMethodCalculate.markEndTimeMs("showHDAvatar", "com.tencent.mm.plugin.sns.ui.ArtistHeader");
        SnsMethodCalculate.markEndTimeMs("access$500", "com.tencent.mm.plugin.sns.ui.ArtistHeader");
    }

    public final void d(Context context) {
        SnsMethodCalculate.markStartTimeMs(APMidasPluginInfo.LAUNCH_INTERFACE_INIT, "com.tencent.mm.plugin.sns.ui.ArtistHeader");
        View viewInflate = LayoutInflater.from(context).inflate(R.layout.cqq, (ViewGroup) this, true);
        this.f156473m = context;
        k0 k0Var = new k0(this);
        this.f156468e = k0Var;
        k0Var.f159635a = (ImageView) viewInflate.findViewById(R.id.a58);
        this.f156468e.f159636b = (TextView) viewInflate.findViewById(R.id.f39023a8);
        this.f156468e.f159637c = (TextView) viewInflate.findViewById(R.id.f39025aa);
        this.f156468e.f159638d = (TextView) viewInflate.findViewById(R.id.f39024a9);
        this.f156468e.f159639e = (TextView) viewInflate.findViewById(R.id.a_);
        this.f156468e.f159635a.setOnClickListener(new g0(this, context));
        SnsMethodCalculate.markEndTimeMs(APMidasPluginInfo.LAUNCH_INTERFACE_INIT, "com.tencent.mm.plugin.sns.ui.ArtistHeader");
    }

    @Override // com.tencent.mm.plugin.sns.model.h0
    public void onImageFinish(String str, int i16, boolean z16) {
        String str2;
        SnsMethodCalculate.markStartTimeMs("onImageFinish", "com.tencent.mm.plugin.sns.ui.ArtistHeader");
        if (this.f156467d == null) {
            SnsMethodCalculate.markEndTimeMs("onImageFinish", "com.tencent.mm.plugin.sns.ui.ArtistHeader");
            return;
        }
        com.tencent.mm.ui.widget.dialog.h2 h2Var = this.f156469f;
        if (h2Var != null && h2Var.isShowing()) {
            if (!z16 && (str2 = this.f156467d.f398065h.f398912d.f408099d) != null && str2.equals(str)) {
                Context context = this.f156473m;
                co.a.makeText(context, context.getString(R.string.j_9), 0).show();
                SnsMethodCalculate.markEndTimeMs("onImageFinish", "com.tencent.mm.plugin.sns.ui.ArtistHeader");
                return;
            } else {
                ImageView imageView = this.f156470g;
                if (imageView != null) {
                    imageView.post(new i0(this));
                }
            }
        }
        SnsMethodCalculate.markEndTimeMs("onImageFinish", "com.tencent.mm.plugin.sns.ui.ArtistHeader");
    }

    @Override // com.tencent.mm.plugin.sns.model.h0
    public void onSetbg() {
        SnsMethodCalculate.markStartTimeMs("onSetbg", "com.tencent.mm.plugin.sns.ui.ArtistHeader");
        SnsMethodCalculate.markEndTimeMs("onSetbg", "com.tencent.mm.plugin.sns.ui.ArtistHeader");
    }

    @Override // com.tencent.mm.plugin.sns.model.h0
    public void onSightFinish(String str, boolean z16) {
        SnsMethodCalculate.markStartTimeMs("onSightFinish", "com.tencent.mm.plugin.sns.ui.ArtistHeader");
        SnsMethodCalculate.markEndTimeMs("onSightFinish", "com.tencent.mm.plugin.sns.ui.ArtistHeader");
    }

    @Override // com.tencent.mm.plugin.sns.model.h0
    public void onThumbFinish(String str) {
        SnsMethodCalculate.markStartTimeMs("onThumbFinish", "com.tencent.mm.plugin.sns.ui.ArtistHeader");
        SnsMethodCalculate.markEndTimeMs("onThumbFinish", "com.tencent.mm.plugin.sns.ui.ArtistHeader");
    }

    public void setBackClickListener(j0 j0Var) {
        SnsMethodCalculate.markStartTimeMs("setBackClickListener", "com.tencent.mm.plugin.sns.ui.ArtistHeader");
        SnsMethodCalculate.markEndTimeMs("setBackClickListener", "com.tencent.mm.plugin.sns.ui.ArtistHeader");
    }

    public void setUserName(wq4.ea eaVar) throws Resources.NotFoundException {
        SnsMethodCalculate.markStartTimeMs("setUserName", "com.tencent.mm.plugin.sns.ui.ArtistHeader");
        if (eaVar == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ArtistHeader", "userName or selfName is null ", null);
            SnsMethodCalculate.markEndTimeMs("setUserName", "com.tencent.mm.plugin.sns.ui.ArtistHeader");
            return;
        }
        this.f156467d = eaVar;
        com.tencent.mm.plugin.sns.model.l4.Na().g0(eaVar.f398065h.f398912d, this.f156468e.f159635a, this.f156473m.hashCode(), com.tencent.mm.storage.w6.f183865k);
        this.f156468e.f159637c.setText(eaVar.f398061d);
        this.f156468e.f159636b.setText(eaVar.f398064g);
        this.f156468e.f159639e.setText(eaVar.f398062e);
        this.f156468e.f159638d.setText(eaVar.f398063f);
        SnsMethodCalculate.markEndTimeMs("setUserName", "com.tencent.mm.plugin.sns.ui.ArtistHeader");
    }

    public ArtistHeader(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f156467d = null;
        this.f156469f = null;
        this.f156473m = null;
        d(context);
    }
}
