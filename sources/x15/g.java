package x15;

import com.tencent.mm.autogen.events.ScanTranslationResultEvent;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.media.base.image.BaseTranslationDataComponent;
import com.tencent.mm.vfs.w6;
import dl.ct;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.o;

/* loaded from: classes3.dex */
public final class g implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ BaseTranslationDataComponent f419444d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ScanTranslationResultEvent f419445e;

    public g(BaseTranslationDataComponent baseTranslationDataComponent, ScanTranslationResultEvent scanTranslationResultEvent) {
        this.f419444d = baseTranslationDataComponent;
        this.f419445e = scanTranslationResultEvent;
    }

    @Override // java.lang.Runnable
    public final void run() {
        BaseTranslationDataComponent baseTranslationDataComponent = this.f419444d;
        int i16 = baseTranslationDataComponent.f195986e;
        ScanTranslationResultEvent scanTranslationResultEvent = this.f419445e;
        ct ctVar = scanTranslationResultEvent.f52085g;
        if (i16 == ctVar.f212513a) {
            if (!ctVar.f212515c) {
                m2.e("MediaGallery.DefaultTranslateDataComponent", "event data has no result", null);
                b53.h hVar = baseTranslationDataComponent.f195985d;
                if (hVar != null) {
                    ((b53.f) hVar).f12675a.M();
                    return;
                }
                return;
            }
            boolean zK = w6.k(ctVar.f212516d);
            ct ctVar2 = scanTranslationResultEvent.f52085g;
            if (!zK) {
                m2.s("MediaGallery.DefaultTranslateDataComponent", "trans result path " + ctVar2.f212516d + " not exist!", null);
                b53.h hVar2 = baseTranslationDataComponent.f195985d;
                if (hVar2 != null) {
                    ((b53.f) hVar2).f12675a.M();
                    return;
                }
                return;
            }
            m2.j("MediaGallery.DefaultTranslateDataComponent", "trans success! curScanSourcePath:" + baseTranslationDataComponent.f195987f + " resultPath " + ctVar2.f212516d + " , ", null);
            Map map = baseTranslationDataComponent.f195988g;
            String str = baseTranslationDataComponent.f195987f;
            String resultPath = ctVar2.f212516d;
            o.f(resultPath, "resultPath");
            ((HashMap) map).put(str, resultPath);
            b53.h hVar3 = baseTranslationDataComponent.f195985d;
            if (hVar3 != null) {
                String resultPath2 = ctVar2.f212516d;
                o.f(resultPath2, "resultPath");
                ((b53.f) hVar3).a(resultPath2);
            }
        }
    }
}
