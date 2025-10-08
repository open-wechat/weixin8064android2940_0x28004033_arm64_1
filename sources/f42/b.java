package f42;

import android.app.Activity;
import android.content.Context;
import com.tencent.mm.plugin.finder.edit.FinderFixPhotoEditPluginLayout;
import com.tencent.mm.plugin.recordvideo.jumper.CaptureDataManager$CaptureVideoNormalModel;
import kotlin.jvm.internal.o;
import kotlin.jvm.internal.q;
import oh5.f0;

/* loaded from: classes3.dex */
public final class b extends q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderFixPhotoEditPluginLayout f225855d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(FinderFixPhotoEditPluginLayout finderFixPhotoEditPluginLayout) {
        super(1);
        this.f225855d = finderFixPhotoEditPluginLayout;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        CaptureDataManager$CaptureVideoNormalModel it = (CaptureDataManager$CaptureVideoNormalModel) obj;
        o.g(it, "it");
        FinderFixPhotoEditPluginLayout finderFixPhotoEditPluginLayout = this.f225855d;
        Context context = finderFixPhotoEditPluginLayout.getContext();
        Activity activity = context instanceof Activity ? (Activity) context : null;
        if (activity != null) {
            activity.setResult(10013);
        }
        Context context2 = finderFixPhotoEditPluginLayout.getContext();
        Activity activity2 = context2 instanceof Activity ? (Activity) context2 : null;
        if (activity2 != null) {
            activity2.finish();
        }
        return f0.f319900a;
    }
}
