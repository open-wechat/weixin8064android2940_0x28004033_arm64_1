package da3;

import android.graphics.Bitmap;
import android.view.View;
import com.tencent.mm.sdk.platformtools.x3;
import com.tencent.mm.ui.oj;

/* loaded from: classes9.dex */
public class o1 implements xu0.h {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ r1 f209493a;

    public o1(r1 r1Var) {
        this.f209493a = r1Var;
    }

    @Override // xu0.h
    public void a(String str, View view, yu0.b bVar) {
        Object[] objArr = new Object[2];
        objArr[0] = str;
        objArr[1] = Boolean.valueOf(bVar.f439715d != null);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Music.MusicImageLoader", "onImageLoadFinish %s %b", objArr);
        if (view == null) {
            return;
        }
        ia3.a aVar = (ia3.a) view.getTag();
        Bitmap bitmap = bVar.f439715d;
        if (bitmap == null || aVar == null) {
            return;
        }
        r1 r1Var = this.f209493a;
        r1Var.c(aVar, bitmap);
        y50.k0 k0Var = r1Var.f209514c;
        if (k0Var != null) {
            Bitmap bitmap2 = bVar.f439715d;
            com.tencent.mm.plugin.mv.ui.shake.i iVar = (com.tencent.mm.plugin.mv.ui.shake.i) k0Var;
            o65.d dVar = iVar.f142131a;
            try {
                dVar.b(bitmap2);
                int i16 = iVar.f142132b;
                int i17 = iVar.f142133c;
                dVar.f316905b = i16;
                dVar.f316906c = i17;
                dVar.f316908e.f316957b.d();
                dVar.a(new com.tencent.mm.plugin.mv.ui.shake.h(iVar));
            } catch (Exception unused) {
            }
        }
        int[] iArrC = oj.c(bVar.f439715d, 4, 4);
        if (!(aVar.field_songBgColor == iArrC[0] && aVar.field_songLyricColor == iArrC[1])) {
            o2.da().S0(aVar.field_musicId, iArrC[0], iArrC[1]);
        }
        if (r1Var.f209513b != null) {
            x3.h(new n1(this, aVar, iArrC));
        }
    }

    @Override // xu0.h
    public Bitmap b(String str, View view, yu0.b bVar) {
        return null;
    }

    @Override // xu0.h
    public void c(String str, View view) {
    }
}
