package tv2;

import android.graphics.Bitmap;
import android.view.View;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes13.dex */
public class x implements xu0.h {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ b0 f367294a;

    public x(c0 c0Var, b0 b0Var) {
        this.f367294a = b0Var;
    }

    @Override // xu0.h
    public void a(String str, View view, yu0.b bVar) {
        if (bVar == null || bVar.f439715d == null) {
            return;
        }
        m2.j("MicroMsg.Haowan.GameVideoPreviewUI", "load thumb:%s, from:%d", str, Integer.valueOf(bVar.f439713b));
        this.f367294a.f367226g.post(new w(this));
    }

    @Override // xu0.h
    public Bitmap b(String str, View view, yu0.b bVar) {
        return null;
    }

    @Override // xu0.h
    public void c(String str, View view) {
    }
}
