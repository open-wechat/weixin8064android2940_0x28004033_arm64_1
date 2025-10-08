package h52;

import android.content.DialogInterface;
import com.tencent.mm.plugin.finder.convert.comment.FinderCommentImageGalleryView;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes3.dex */
public final class q implements ym3.e {

    /* renamed from: a */
    public final /* synthetic */ x f259148a;

    public q(x xVar) {
        this.f259148a = xVar;
    }

    @Override // ym3.e
    public void a(DialogInterface dialogInterface) {
        ((j) this.f259148a.f259160d).a();
    }

    @Override // ym3.e
    public void b(DialogInterface dialogInterface) {
        ((j) this.f259148a.f259160d).a();
    }

    @Override // ym3.e
    public void c(long j16) {
        n nVar = ((j) this.f259148a.f259160d).f259134a;
        nVar.f259143f = true;
        FinderCommentImageGalleryView finderCommentImageGalleryView = (FinderCommentImageGalleryView) nVar.f259139b.invoke();
        if (finderCommentImageGalleryView == null) {
            return;
        }
        finderCommentImageGalleryView.f196841o = true;
    }

    @Override // ym3.e
    public void d(DialogInterface dialogInterface) {
        m2.j("FinderCommentImageTransAndOcrLogic", "dealWithImageOcr onDialogShow", null);
        x xVar = this.f259148a;
        xVar.f259160d.getClass();
        x.a(xVar);
    }

    @Override // ym3.e
    public void onError(int i16, int i17) {
        x xVar = this.f259148a;
        ((j) xVar.f259160d).a();
        x.a(xVar);
    }
}
