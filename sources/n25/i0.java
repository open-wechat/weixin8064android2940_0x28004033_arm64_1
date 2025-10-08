package n25;

import android.content.Context;
import android.graphics.Bitmap;
import android.widget.ImageView;
import com.tencent.mm.R;
import com.tencent.mm.modelimage.c2;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.i8;
import com.tencent.mm.ui.chatting.viewitems.i1;
import com.tencent.mm.ui.chatting.viewitems.x1;
import com.tencent.mm.vfs.w6;

/* loaded from: classes7.dex */
public final class i0 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ k0 f308463d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ i8 f308464e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ qn4.c f308465f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ oz4.a f308466g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i0(k0 k0Var, i8 i8Var, qn4.c cVar, oz4.a aVar) {
        super(1);
        this.f308463d = k0Var;
        this.f308464e = i8Var;
        this.f308465f = cVar;
        this.f308466g = aVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        Bitmap bitmapQ0;
        bn4.a aVar;
        ImageView it = (ImageView) obj;
        kotlin.jvm.internal.o.g(it, "it");
        i8 i8Var = this.f308464e;
        String thumbPath = this.f308466g.getThumbPath();
        this.f308463d.getClass();
        Context context = it.getContext();
        String string = null;
        if (x1.b(i8Var, i8Var != null ? i8Var.I0() : null)) {
            bitmapQ0 = null;
        } else {
            ((c30.i) ((d30.c0) bv4.n0.c(d30.c0.class))).getClass();
            bitmapQ0 = c2.ya().e0(i8Var, i8Var != null ? i8Var.I0() : null, is4.a.g(context), false);
        }
        if (bitmapQ0 == null && w6.k(thumbPath)) {
            ((c30.i) ((d30.c0) bv4.n0.c(d30.c0.class))).getClass();
            bitmapQ0 = c2.ya().q0(i8Var, thumbPath, true, is4.a.g(context), false, true);
        }
        if (bitmapQ0 == null || bitmapQ0.isRecycled()) {
            wu0.f fVar = new wu0.f();
            fVar.f417294o = R.raw.app_attach_file_icon_webpage;
            fVar.f417303x = i1.j();
            fVar.f417282c = true;
            fVar.f417286g = au.a.a();
            fVar.f417305z = new xp4.m0(0);
            fVar.A = new xp4.v(0);
            int iB = is4.a.b(a3.f181960a, 50);
            int iB2 = is4.a.b(a3.f181960a, 50);
            fVar.f417289j = iB;
            fVar.f417290k = iB2;
            fVar.f417280a = true;
            fVar.f417299t = true;
            fVar.f417300u = is4.a.b(a3.f181960a, 1);
            vu0.a aVarB = vu0.a.b();
            qn4.c cVar = this.f308465f;
            bn4.b bVarM = cVar.m();
            boolean zK0 = x8.K0(bVarM != null ? bVarM.getString(bVarM.f17155e + 14) : null);
            bn4.b bVarM2 = cVar.m();
            if (zK0) {
                if (bVarM2 != null && (aVar = (bn4.a) bVarM2.getCustom(bVarM2.f17155e + 8)) != null) {
                    string = aVar.A();
                }
            } else if (bVarM2 != null) {
                string = bVarM2.getString(bVarM2.f17155e + 14);
            }
            aVarB.h(string, it, fVar.a());
        } else {
            it.setImageBitmap(bitmapQ0);
        }
        return oh5.f0.f319900a;
    }
}
