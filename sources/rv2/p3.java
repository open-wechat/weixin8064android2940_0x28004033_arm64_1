package rv2;

import android.graphics.Bitmap;
import android.view.View;
import android.widget.ImageView;
import com.tencent.mm.plugin.game.media.GameVideoDownloadUI;

/* loaded from: classes10.dex */
public class p3 implements xu0.h {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ImageView f349925a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ImageView f349926b;

    public p3(GameVideoDownloadUI gameVideoDownloadUI, ImageView imageView, ImageView imageView2) {
        this.f349925a = imageView;
        this.f349926b = imageView2;
    }

    @Override // xu0.h
    public void a(String str, View view, yu0.b bVar) {
        com.tencent.mm.sdk.platformtools.x3.h(new o3(this));
    }

    @Override // xu0.h
    public Bitmap b(String str, View view, yu0.b bVar) {
        return null;
    }

    @Override // xu0.h
    public void c(String str, View view) {
    }
}
