package ds0;

import com.tencent.mm.mj_template.album_template.single_template.MaasAlbumTemplatePreviewUI;
import com.tencent.mm.mj_template.api.MaasAlbumTemplateRequestParams;
import kotlin.jvm.internal.q;

/* loaded from: classes4.dex */
public final class c extends q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ MaasAlbumTemplatePreviewUI f215726d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(MaasAlbumTemplatePreviewUI maasAlbumTemplatePreviewUI) {
        super(0);
        this.f215726d = maasAlbumTemplatePreviewUI;
    }

    @Override // di5.a
    public Object invoke() {
        return (MaasAlbumTemplateRequestParams) this.f215726d.getIntent().getParcelableExtra("request_params");
    }
}
