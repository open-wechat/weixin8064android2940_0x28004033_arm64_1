package ds0;

import com.tencent.mm.mj_template.album_template.single_template.MaasAlbumTemplatePreviewUI;
import com.tencent.mm.sdk.platformtools.m2;
import kotlin.jvm.internal.q;

/* loaded from: classes4.dex */
public final class d extends q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ MaasAlbumTemplatePreviewUI f215727d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(MaasAlbumTemplatePreviewUI maasAlbumTemplatePreviewUI) {
        super(0);
        this.f215727d = maasAlbumTemplatePreviewUI;
    }

    @Override // di5.a
    public Object invoke() {
        MaasAlbumTemplatePreviewUI maasAlbumTemplatePreviewUI = this.f215727d;
        try {
            return b.values()[maasAlbumTemplatePreviewUI.getIntent().getIntExtra("maas_album_template.scene", -1)];
        } catch (Exception unused) {
            m2.e("MicroMsg.MJAlbumTemplatePreviewUI", "Failed to get scene from intent", null);
            maasAlbumTemplatePreviewUI.getContext().finish();
            return b.f215723d;
        }
    }
}
