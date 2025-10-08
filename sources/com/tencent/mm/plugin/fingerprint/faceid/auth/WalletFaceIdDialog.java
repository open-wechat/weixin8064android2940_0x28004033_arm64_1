package com.tencent.mm.plugin.fingerprint.faceid.auth;

import android.content.Context;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.TextView;
import androidx.lifecycle.l0;
import androidx.lifecycle.m;
import androidx.lifecycle.x;
import bq2.a;
import bq2.o;
import bq2.p;
import bq2.w;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.oj;
import com.tencent.mm.ui.widget.dialog.h2;

/* loaded from: classes14.dex */
public class WalletFaceIdDialog extends h2 implements x {

    /* renamed from: d, reason: collision with root package name */
    public FrameAnimatorImageView f128790d;

    /* renamed from: e, reason: collision with root package name */
    public TextView f128791e;

    /* renamed from: f, reason: collision with root package name */
    public TextView f128792f;

    /* renamed from: g, reason: collision with root package name */
    public TextView f128793g;

    /* renamed from: h, reason: collision with root package name */
    public ViewGroup f128794h;

    /* renamed from: i, reason: collision with root package name */
    public View f128795i;

    /* renamed from: m, reason: collision with root package name */
    public ViewGroup f128796m;

    /* renamed from: n, reason: collision with root package name */
    public final w f128797n;

    public WalletFaceIdDialog(Context context, a aVar) {
        this(context, aVar, null);
    }

    public final void d() {
        View viewInflate = View.inflate(getContext(), R.layout.aao, null);
        this.f128795i = viewInflate;
        this.f128796m = (ViewGroup) viewInflate.findViewById(R.id.e1e);
        this.f128790d = (FrameAnimatorImageView) this.f128795i.findViewById(R.id.e1a);
        this.f128791e = (TextView) this.f128795i.findViewById(R.id.e1d);
        this.f128792f = (TextView) this.f128795i.findViewById(R.id.e1c);
        this.f128793g = (TextView) this.f128795i.findViewById(R.id.e1b);
        this.f128794h = (ViewGroup) this.f128795i.findViewById(R.id.e1_);
        oj.o0(this.f128793g.getPaint(), 0.8f);
        oj.o0(this.f128792f.getPaint(), 0.8f);
        this.f128795i.setBackgroundColor(0);
        this.f128793g.setOnClickListener(new o(this));
        this.f128792f.setOnClickListener(new p(this));
    }

    public void e(Animation.AnimationListener animationListener) throws Resources.NotFoundException {
        this.f128790d.setImageResource(R.drawable.c2h);
        Animation animationLoadAnimation = AnimationUtils.loadAnimation(getContext(), R.anim.f34624b6);
        this.f128790d.startAnimation(animationLoadAnimation);
        if (animationListener != null) {
            animationLoadAnimation.setAnimationListener(animationListener);
        }
    }

    @l0(m.ON_STOP)
    public void onActivityStop() {
        m2.j("MicroMsg.WalletFaceIdDialog", "activity pause", null);
        this.f128797n.f17403e.userCancel();
        dismiss();
    }

    @Override // android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(this.f128795i);
    }

    @Override // android.app.Dialog
    public void onStart() {
        super.onStart();
    }

    public WalletFaceIdDialog(Context context, a aVar, Bundle bundle) {
        this(context);
        w wVar = new w(this, aVar, bundle);
        this.f128797n = wVar;
        setOnShowListener(wVar);
        setOnDismissListener(wVar);
        setOnCancelListener(wVar);
        setCancelable(false);
        setCanceledOnTouchOutside(false);
    }

    private WalletFaceIdDialog(Context context) {
        super(context, R.style.f49707gb);
        d();
    }

    private WalletFaceIdDialog(Context context, int i16) {
        super(context, R.style.f49707gb);
        d();
    }
}
