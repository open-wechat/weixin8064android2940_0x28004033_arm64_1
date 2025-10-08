package bs0;

import android.content.Intent;
import com.tencent.mm.mj_template.album_template.multi_template.MaasAlbumMultiTemplatePreviewUI;
import com.tencent.mm.mj_template.report.MaasPageFinderReporter;

/* loaded from: classes12.dex */
public final class f0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ MaasAlbumMultiTemplatePreviewUI f17615d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f0(MaasAlbumMultiTemplatePreviewUI maasAlbumMultiTemplatePreviewUI) {
        super(0);
        this.f17615d = maasAlbumMultiTemplatePreviewUI;
    }

    @Override // di5.a
    public Object invoke() {
        MaasAlbumMultiTemplatePreviewUI maasAlbumMultiTemplatePreviewUI = this.f17615d;
        String str = (String) ((oh5.n) maasAlbumMultiTemplatePreviewUI.f65648e).getValue();
        Intent intent = maasAlbumMultiTemplatePreviewUI.getIntent();
        kotlin.jvm.internal.o.f(intent, "getIntent(...)");
        return new MaasPageFinderReporter(str, 132, "recommend_feed_template", intent);
    }
}
