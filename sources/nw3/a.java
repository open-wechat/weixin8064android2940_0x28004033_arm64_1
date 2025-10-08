package nw3;

import android.content.Context;
import bv4.n0;
import com.tencent.mm.plugin.finder.view.snscover.SnsFinderImageBackView;
import com.tencent.mm.plugin.finder.view.snscover.SnsFinderVideoBackPreview;
import com.tencent.mm.plugin.sns.cover.api.AbsSnsBackPreview;
import com.tencent.mm.plugin.sns.cover.preview.SnsCoverDefaultView;
import com.tencent.mm.plugin.sns.cover.preview.SnsImageBackPreview;
import com.tencent.mm.plugin.sns.cover.preview.SnsInvalidView;
import com.tencent.mm.plugin.sns.cover.preview.SnsVideoBackPreview;
import com.tencent.mm.plugin.sns.cover.preview.SnsWeComImageBackPreview;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public final class a {

    /* renamed from: a */
    public static final a f314871a = new a();

    public final AbsSnsBackPreview a(Context context, int i16) {
        SnsMethodCalculate.markStartTimeMs("getSnsBackViewByType", "com.tencent.mm.plugin.sns.cover.preview.SnsBackPreviewFactory");
        kotlin.jvm.internal.o.g(context, "context");
        if (i16 == 0) {
            SnsCoverDefaultView snsCoverDefaultView = new SnsCoverDefaultView(context);
            SnsMethodCalculate.markEndTimeMs("getSnsBackViewByType", "com.tencent.mm.plugin.sns.cover.preview.SnsBackPreviewFactory");
            return snsCoverDefaultView;
        }
        if (i16 == 1) {
            SnsImageBackPreview snsImageBackPreview = new SnsImageBackPreview(context);
            SnsMethodCalculate.markEndTimeMs("getSnsBackViewByType", "com.tencent.mm.plugin.sns.cover.preview.SnsBackPreviewFactory");
            return snsImageBackPreview;
        }
        if (i16 == 5) {
            SnsInvalidView snsInvalidView = new SnsInvalidView(context);
            SnsMethodCalculate.markEndTimeMs("getSnsBackViewByType", "com.tencent.mm.plugin.sns.cover.preview.SnsBackPreviewFactory");
            return snsInvalidView;
        }
        if (i16 == 6) {
            SnsWeComImageBackPreview snsWeComImageBackPreview = new SnsWeComImageBackPreview(context);
            SnsMethodCalculate.markEndTimeMs("getSnsBackViewByType", "com.tencent.mm.plugin.sns.cover.preview.SnsBackPreviewFactory");
            return snsWeComImageBackPreview;
        }
        if (!jw3.a.f284448a.b()) {
            SnsImageBackPreview snsImageBackPreview2 = new SnsImageBackPreview(context);
            SnsMethodCalculate.markEndTimeMs("getSnsBackViewByType", "com.tencent.mm.plugin.sns.cover.preview.SnsBackPreviewFactory");
            return snsImageBackPreview2;
        }
        if (i16 == 2) {
            SnsVideoBackPreview snsVideoBackPreview = new SnsVideoBackPreview(context);
            SnsMethodCalculate.markEndTimeMs("getSnsBackViewByType", "com.tencent.mm.plugin.sns.cover.preview.SnsBackPreviewFactory");
            return snsVideoBackPreview;
        }
        if (i16 == 3) {
            ((j00.r) ((iw3.l) n0.c(iw3.l.class))).getClass();
            SnsFinderVideoBackPreview snsFinderVideoBackPreview = new SnsFinderVideoBackPreview(context);
            SnsMethodCalculate.markEndTimeMs("getSnsBackViewByType", "com.tencent.mm.plugin.sns.cover.preview.SnsBackPreviewFactory");
            return snsFinderVideoBackPreview;
        }
        if (i16 != 4) {
            SnsMethodCalculate.markEndTimeMs("getSnsBackViewByType", "com.tencent.mm.plugin.sns.cover.preview.SnsBackPreviewFactory");
            return null;
        }
        ((j00.r) ((iw3.l) n0.c(iw3.l.class))).getClass();
        SnsFinderImageBackView snsFinderImageBackView = new SnsFinderImageBackView(context);
        SnsMethodCalculate.markEndTimeMs("getSnsBackViewByType", "com.tencent.mm.plugin.sns.cover.preview.SnsBackPreviewFactory");
        return snsFinderImageBackView;
    }
}
