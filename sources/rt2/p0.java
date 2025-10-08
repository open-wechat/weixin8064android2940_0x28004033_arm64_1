package rt2;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.autogen.mmdata.rpt.GalleryTecReportStruct;
import com.tencent.mm.repairer.config.albumpicker.RepairerConfigAlbumDiskCache;
import com.tencent.mm.repairer.config.albumpicker.RepairerConfigAlbumThumbnailResolver;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* loaded from: classes10.dex */
public final class p0 extends c {

    /* renamed from: f, reason: collision with root package name */
    public boolean f349511f;

    /* renamed from: g, reason: collision with root package name */
    public final GalleryTecReportStruct f349512g;

    /* renamed from: h, reason: collision with root package name */
    public final List f349513h;

    /* renamed from: i, reason: collision with root package name */
    public final Map f349514i;

    /* renamed from: m, reason: collision with root package name */
    public long f349515m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p0(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
        this.f349512g = new GalleryTecReportStruct();
        this.f349513h = new ArrayList();
        this.f349514i = new LinkedHashMap();
    }

    public final void L3(String ticket, String str) {
        kotlin.jvm.internal.o.g(ticket, "ticket");
        this.f349514i.put(ticket, new j(ticket, System.currentTimeMillis(), str, 0L, 0, 24, null));
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onCreateBefore(Bundle bundle) {
        super.onCreateBefore(bundle);
        long jCurrentTimeMillis = System.currentTimeMillis();
        GalleryTecReportStruct galleryTecReportStruct = this.f349512g;
        galleryTecReportStruct.f55462i = jCurrentTimeMillis;
        ((ArrayList) this.f349513h).clear();
        galleryTecReportStruct.f55468o = qy1.d.g().c(new RepairerConfigAlbumThumbnailResolver());
        galleryTecReportStruct.f55467n = qy1.d.g().c(new RepairerConfigAlbumDiskCache());
        galleryTecReportStruct.f55474u = -1;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0069  */
    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onDestroy() {
        /*
            Method dump skipped, instructions count: 339
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: rt2.p0.onDestroy():void");
    }
}
