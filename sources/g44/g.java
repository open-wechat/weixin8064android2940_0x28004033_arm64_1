package g44;

import android.graphics.Bitmap;
import com.tencent.mm.plugin.multitask.model.MultiTaskInfo;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes9.dex */
public final class g implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Bitmap f236058d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ b f236059e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ MultiTaskInfo f236060f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ j f236061g;

    public g(Bitmap bitmap, b bVar, MultiTaskInfo multiTaskInfo, j jVar) {
        this.f236058d = bitmap;
        this.f236059e = bVar;
        this.f236060f = multiTaskInfo;
        this.f236061g = jVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        b bVar = this.f236059e;
        Bitmap bitmap = this.f236058d;
        if (bitmap != null) {
            bVar.f236045e.setImageBitmap(bitmap);
            return;
        }
        m2.j("MicroMsg.TaskBarSectionOtherViewBaseHelper", "loadFallbackImage[bitmap is null] " + this.f236060f.field_id, null);
        this.f236061g.c(bVar);
    }
}
