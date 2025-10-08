package lo2;

import com.tencent.mm.ui.widget.imageview.WeImageView;

/* loaded from: classes2.dex */
public final class f implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ g f298911d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ di5.a f298912e;

    public f(g gVar, di5.a aVar) {
        this.f298911d = gVar;
        this.f298912e = aVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        g gVar = this.f298911d;
        WeImageView weImageView = gVar.f298917e;
        if (weImageView != null) {
            weImageView.setVisibility(4);
        }
        WeImageView weImageView2 = gVar.f298918f;
        if (weImageView2 != null) {
            weImageView2.setVisibility(4);
        }
        gVar.f298921i = null;
        di5.a aVar = this.f298912e;
        if (aVar != null) {
            aVar.invoke();
        }
    }
}
