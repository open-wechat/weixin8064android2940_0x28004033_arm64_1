package hl;

import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.plugin.media.live.LivePlayButton;
import com.tencent.mm.plugin.media.view.ShrinkBox;
import com.tencent.mm.plugin.media.view.ShrinkNestedLayout;
import com.tencent.mm.plugin.media.view.download.MediaDownloadText;
import com.tencent.mm.ui.widget.imageview.WeImageView;

/* loaded from: classes3.dex */
public class z0 {

    /* renamed from: a, reason: collision with root package name */
    public final View f263070a;

    /* renamed from: b, reason: collision with root package name */
    public ShrinkBox f263071b;

    /* renamed from: c, reason: collision with root package name */
    public LivePlayButton f263072c;

    /* renamed from: d, reason: collision with root package name */
    public ShrinkBox f263073d;

    /* renamed from: e, reason: collision with root package name */
    public ShrinkBox f263074e;

    /* renamed from: f, reason: collision with root package name */
    public WeImageView f263075f;

    /* renamed from: g, reason: collision with root package name */
    public ShrinkNestedLayout f263076g;

    /* renamed from: h, reason: collision with root package name */
    public MediaDownloadText f263077h;

    /* renamed from: i, reason: collision with root package name */
    public ShrinkNestedLayout f263078i;

    /* renamed from: j, reason: collision with root package name */
    public ShrinkBox f263079j;

    public z0(View view) {
        this.f263070a = view;
    }

    public ShrinkBox a() {
        if (this.f263073d == null) {
            this.f263073d = (ShrinkBox) this.f263070a.findViewById(R.id.shw);
        }
        return this.f263073d;
    }

    public MediaDownloadText b() {
        if (this.f263077h == null) {
            this.f263077h = (MediaDownloadText) this.f263070a.findViewById(R.id.shx);
        }
        return this.f263077h;
    }

    public LivePlayButton c() {
        if (this.f263072c == null) {
            this.f263072c = (LivePlayButton) this.f263070a.findViewById(R.id.shy);
        }
        return this.f263072c;
    }

    public ShrinkBox d() {
        if (this.f263074e == null) {
            this.f263074e = (ShrinkBox) this.f263070a.findViewById(R.id.b0y);
        }
        return this.f263074e;
    }

    public ShrinkBox e() {
        if (this.f263079j == null) {
            this.f263079j = (ShrinkBox) this.f263070a.findViewById(R.id.f40204si3);
        }
        return this.f263079j;
    }

    public ShrinkBox f() {
        if (this.f263071b == null) {
            this.f263071b = (ShrinkBox) this.f263070a.findViewById(R.id.f40207si5);
        }
        return this.f263071b;
    }

    public WeImageView g() {
        if (this.f263075f == null) {
            this.f263075f = (WeImageView) this.f263070a.findViewById(R.id.bhi);
        }
        return this.f263075f;
    }
}
