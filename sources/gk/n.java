package gk;

import android.graphics.Rect;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes13.dex */
public class n implements v65.e {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ u f247797a;

    public n(u uVar) {
        this.f247797a = uVar;
    }

    @Override // v65.e
    public void b() {
        Rect rect;
        u uVar = this.f247797a;
        uVar.N = true;
        if (((qq4.n) uVar.f247721a).f339134f == null) {
            rect = new Rect();
            m2.e("MicroMsg.CropArtist", "getImageBitmap is null!", null);
        } else {
            rect = new Rect(0, 0, ((qq4.n) uVar.f247721a).f339134f.getWidth(), ((qq4.n) uVar.f247721a).f339134f.getHeight());
        }
        ((qq4.n) uVar.f247721a).f339129a.getBaseBoardView().j(rect);
        u.F(uVar, 200L, true, false);
        u.G(uVar);
    }

    @Override // v65.e
    public void onStart() {
        u uVar = this.f247797a;
        uVar.C = false;
        uVar.N = false;
        uVar.B.getClass();
        gf0.c.f237892r.setAlpha((int) (282 * 0.9019608f));
    }
}
