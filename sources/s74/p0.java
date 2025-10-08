package s74;

import android.graphics.Bitmap;
import android.view.View;
import com.tencent.mm.sdk.platformtools.w1;

/* loaded from: classes9.dex */
public final class p0 implements xu0.h {

    /* renamed from: a */
    public final /* synthetic */ long f353644a;

    /* renamed from: b */
    public final /* synthetic */ String f353645b;

    /* renamed from: c */
    public final /* synthetic */ wu0.g f353646c;

    /* renamed from: d */
    public final /* synthetic */ w1 f353647d;

    public p0(long j16, String str, wu0.g gVar, w1 w1Var) {
        this.f353644a = j16;
        this.f353645b = str;
        this.f353646c = gVar;
        this.f353647d = w1Var;
    }

    @Override // xu0.h
    public void a(String str, View view, yu0.b bVar) {
        d1 d1Var = d1.f353575a;
        long j16 = this.f353644a;
        Bitmap bitmap = bVar != null ? bVar.f439715d : null;
        if (str == null) {
            str = "";
        }
        d1.c(d1Var, j16, bitmap, str, this.f353645b, this.f353646c, this.f353647d);
    }

    @Override // xu0.h
    public Bitmap b(String str, View view, yu0.b bVar) {
        return null;
    }

    @Override // xu0.h
    public void c(String str, View view) {
    }
}
