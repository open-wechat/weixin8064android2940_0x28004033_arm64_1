package hl;

import android.view.View;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.media.image.SwitchableImageContainer;
import com.tencent.mm.plugin.media.live.LiveSwitchableContainer;
import com.tencent.mm.plugin.media.view.SampleHDImageView;
import com.tencent.mm.plugin.media.view.gesture.PreviewGestureContainer;
import com.tencent.mm.ui.base.MultiTouchImageView;
import com.tencent.mm.ui.widget.imageview.WeImageView;

/* loaded from: classes3.dex */
public class a1 {

    /* renamed from: a, reason: collision with root package name */
    public final View f262465a;

    /* renamed from: b, reason: collision with root package name */
    public ProgressBar f262466b;

    /* renamed from: c, reason: collision with root package name */
    public SwitchableImageContainer f262467c;

    /* renamed from: d, reason: collision with root package name */
    public MultiTouchImageView f262468d;

    /* renamed from: e, reason: collision with root package name */
    public WeImageView f262469e;

    /* renamed from: f, reason: collision with root package name */
    public TextView f262470f;

    /* renamed from: g, reason: collision with root package name */
    public LiveSwitchableContainer f262471g;

    /* renamed from: h, reason: collision with root package name */
    public RelativeLayout f262472h;

    /* renamed from: i, reason: collision with root package name */
    public PreviewGestureContainer f262473i;

    /* renamed from: j, reason: collision with root package name */
    public SampleHDImageView f262474j;

    /* renamed from: k, reason: collision with root package name */
    public RelativeLayout f262475k;

    public a1(View view) {
        this.f262465a = view;
    }

    public ProgressBar a() {
        if (this.f262466b == null) {
            this.f262466b = (ProgressBar) this.f262465a.findViewById(R.id.tda);
        }
        return this.f262466b;
    }

    public RelativeLayout b() {
        if (this.f262472h == null) {
            this.f262472h = (RelativeLayout) this.f262465a.findViewById(R.id.tdf);
        }
        return this.f262472h;
    }

    public TextView c() {
        if (this.f262470f == null) {
            this.f262470f = (TextView) this.f262465a.findViewById(R.id.tdg);
        }
        return this.f262470f;
    }

    public PreviewGestureContainer d() {
        if (this.f262473i == null) {
            this.f262473i = (PreviewGestureContainer) this.f262465a.findViewById(R.id.tdh);
        }
        return this.f262473i;
    }

    public RelativeLayout e() {
        if (this.f262475k == null) {
            this.f262475k = (RelativeLayout) this.f262465a.findViewById(R.id.tdx);
        }
        return this.f262475k;
    }

    public LiveSwitchableContainer f() {
        if (this.f262471g == null) {
            this.f262471g = (LiveSwitchableContainer) this.f262465a.findViewById(R.id.tek);
        }
        return this.f262471g;
    }

    public MultiTouchImageView g() {
        if (this.f262468d == null) {
            this.f262468d = (MultiTouchImageView) this.f262465a.findViewById(R.id.f42502tk5);
        }
        return this.f262468d;
    }

    public SampleHDImageView h() {
        if (this.f262474j == null) {
            this.f262474j = (SampleHDImageView) this.f262465a.findViewById(R.id.f42994tt1);
        }
        return this.f262474j;
    }

    public SwitchableImageContainer i() {
        if (this.f262467c == null) {
            this.f262467c = (SwitchableImageContainer) this.f262465a.findViewById(R.id.tyx);
        }
        return this.f262467c;
    }
}
