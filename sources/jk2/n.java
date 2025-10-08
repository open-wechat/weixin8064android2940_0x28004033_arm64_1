package jk2;

import android.widget.TextView;
import com.tencent.mm.ui.widget.imageview.WeImageView;

/* loaded from: classes2.dex */
public final class n implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ di5.p f280594d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ TextView f280595e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ WeImageView f280596f;

    public n(di5.p pVar, TextView textView, WeImageView weImageView) {
        this.f280594d = pVar;
        this.f280595e = textView;
        this.f280596f = weImageView;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f280594d.invoke(this.f280595e, this.f280596f);
    }
}
