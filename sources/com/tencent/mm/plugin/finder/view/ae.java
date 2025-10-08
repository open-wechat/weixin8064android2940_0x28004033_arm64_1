package com.tencent.mm.plugin.finder.view;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.tencent.mm.R;
import com.tencent.mm.ui.MMActivity;

/* loaded from: classes2.dex */
public final class ae extends tw4.d5 {

    /* renamed from: c, reason: collision with root package name */
    public final Context f123798c;

    /* renamed from: d, reason: collision with root package name */
    public final View.OnClickListener f123799d;

    /* renamed from: e, reason: collision with root package name */
    public final long f123800e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f123801f;

    /* renamed from: g, reason: collision with root package name */
    public int f123802g;

    /* renamed from: h, reason: collision with root package name */
    public final di5.a f123803h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ae(Context context, View.OnClickListener onClickListener) {
        super(context);
        kotlin.jvm.internal.o.g(context, "context");
        this.f123798c = context;
        this.f123799d = onClickListener;
        this.f123800e = 10000L;
        setContentView(LayoutInflater.from(context).inflate(R.layout.b4_, (ViewGroup) null));
        setClippingEnabled(false);
        setOutsideTouchable(true);
        getContentView().findViewById(R.id.ftg).setOnClickListener(new xd(this));
        if (context instanceof MMActivity) {
            ((MMActivity) context).getLifecycle().a(new androidx.lifecycle.x() { // from class: com.tencent.mm.plugin.finder.view.FinderMusicTipsBubbleWindow$2
                @androidx.lifecycle.l0(androidx.lifecycle.m.ON_DESTROY)
                public final void onDestroy() {
                    ae aeVar = this.f123512d;
                    aeVar.dismiss();
                    ((MMActivity) aeVar.f123798c).getLifecycle().c(this);
                }
            });
        }
        this.f123803h = new yd(this);
    }

    @Override // tw4.d5, android.widget.PopupWindow
    public void dismiss() {
        super.dismiss();
        View contentView = getContentView();
        if (contentView != null) {
            contentView.removeCallbacks(new zd(this.f123803h));
        }
    }
}
