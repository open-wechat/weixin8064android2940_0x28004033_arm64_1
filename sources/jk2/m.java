package jk2;

import com.tencent.mm.ui.widget.imageview.WeImageView;

/* loaded from: classes2.dex */
public final class m implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ di5.p f280587d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ WeImageView f280588e;

    public m(di5.p pVar, WeImageView weImageView) {
        this.f280587d = pVar;
        this.f280588e = weImageView;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f280587d.invoke(null, this.f280588e);
    }
}
