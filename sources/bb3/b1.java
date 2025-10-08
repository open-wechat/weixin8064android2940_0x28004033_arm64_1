package bb3;

import android.graphics.Bitmap;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.mv.ui.MusicMvPostUI;
import java.security.NoSuchAlgorithmException;

/* loaded from: classes8.dex */
public final class b1 implements xu0.h {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ MusicMvPostUI f14002a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ View f14003b;

    public b1(MusicMvPostUI musicMvPostUI, View view) {
        this.f14002a = musicMvPostUI;
        this.f14003b = view;
    }

    @Override // xu0.h
    public void a(String url, View view, yu0.b bVar) throws NoSuchAlgorithmException {
        kotlin.jvm.internal.o.g(url, "url");
        if ((bVar != null ? bVar.f439715d : null) == null || bVar.f439715d.isRecycled()) {
            return;
        }
        byte[] bytes = url.getBytes(wk5.c.f393260a);
        kotlin.jvm.internal.o.f(bytes, "getBytes(...)");
        String strG = rj.k.g(bytes);
        ip1.x xVar = ip1.x.f271848a;
        AppCompatActivity context = this.f14002a.getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        Bitmap bitmap = bVar.f439715d;
        kotlin.jvm.internal.o.f(bitmap, "bitmap");
        kotlin.jvm.internal.o.d(strG);
        xVar.a(context, this.f14003b, bitmap, strG);
    }

    @Override // xu0.h
    public Bitmap b(String str, View view, yu0.b bVar) {
        return null;
    }

    @Override // xu0.h
    public void c(String str, View view) {
    }
}
