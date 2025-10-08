package h81;

import af.m;
import android.graphics.Bitmap;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes8.dex */
public class c implements m {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ f f259778a;

    public c(f fVar) {
        this.f259778a = fVar;
    }

    @Override // af.m
    public void a(Bitmap bitmap) {
        m2.j("MicroMsg.AppBrand.AppBrandRuntimeAudioOfVideoBackgroundPlayManager", "onSnapshotGot", null);
        Iterator it = new ArrayList(this.f259778a.f259786i).iterator();
        while (it.hasNext()) {
            ((e) it.next()).c(bitmap);
        }
    }
}
