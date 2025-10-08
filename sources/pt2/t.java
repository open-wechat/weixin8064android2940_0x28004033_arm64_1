package pt2;

import android.view.MenuItem;
import com.tencent.mm.plugin.gallery.picker.view.ImageCropUI;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes3.dex */
public final class t implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ ImageCropUI f330695d;

    public t(ImageCropUI imageCropUI) {
        this.f330695d = imageCropUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public final boolean onMenuItemClick(MenuItem it) {
        kotlin.jvm.internal.o.g(it, "it");
        m2.j("ImageCropReport", "inc: 9", null);
        com.tencent.mm.plugin.report.service.g0.INSTANCE.B(1361L, (long) 9, 1L);
        this.f330695d.finish();
        return true;
    }
}
