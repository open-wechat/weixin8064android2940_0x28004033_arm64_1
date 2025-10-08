package bs0;

import com.tencent.mm.mj_template.album_template.multi_template.MaasAlbumMultiTemplatePreviewUI;
import com.tencent.mm.mj_template.report.MaasPageFinderReporter;
import com.tencent.mm.mj_template.sns.compose.widget.a7;
import org.json.JSONException;

/* loaded from: classes12.dex */
public final class e0 implements a7 {

    /* renamed from: a */
    public final /* synthetic */ MaasAlbumMultiTemplatePreviewUI f17613a;

    public e0(MaasAlbumMultiTemplatePreviewUI maasAlbumMultiTemplatePreviewUI) {
        this.f17613a = maasAlbumMultiTemplatePreviewUI;
    }

    @Override // com.tencent.mm.mj_template.sns.compose.widget.a7
    public void c(String templateId, int i16) throws JSONException {
        kotlin.jvm.internal.o.g(templateId, "templateId");
        if (kotlin.jvm.internal.o.b(templateId, "@@no_template@@")) {
            return;
        }
        int i17 = MaasAlbumMultiTemplatePreviewUI.f65647g;
        MaasPageFinderReporter maasPageFinderReporterK6 = this.f17613a.K6();
        maasPageFinderReporterK6.getClass();
        maasPageFinderReporterK6.c(templateId, false, maasPageFinderReporterK6.f65701f);
    }

    @Override // com.tencent.mm.mj_template.sns.compose.widget.a7
    public void f(String templateId, int i16) throws JSONException {
        kotlin.jvm.internal.o.g(templateId, "templateId");
        boolean zB = kotlin.jvm.internal.o.b(templateId, "@@no_template@@");
        MaasAlbumMultiTemplatePreviewUI maasAlbumMultiTemplatePreviewUI = this.f17613a;
        if (zB) {
            int i17 = MaasAlbumMultiTemplatePreviewUI.f65647g;
            maasAlbumMultiTemplatePreviewUI.K6().d("", "no_template2");
        } else {
            int i18 = MaasAlbumMultiTemplatePreviewUI.f65647g;
            MaasPageFinderReporter maasPageFinderReporterK6 = maasAlbumMultiTemplatePreviewUI.K6();
            maasPageFinderReporterK6.d(templateId, maasPageFinderReporterK6.f65701f);
        }
    }
}
