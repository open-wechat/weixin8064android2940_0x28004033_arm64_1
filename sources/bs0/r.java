package bs0;

import com.tencent.mm.mj_template.api.MaasAlbumMultiTemplateRequestParams;

/* loaded from: classes4.dex */
public final class r extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ d0 f17670d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r(d0 d0Var) {
        super(0);
        this.f17670d = d0Var;
    }

    @Override // di5.a
    public Object invoke() {
        MaasAlbumMultiTemplateRequestParams maasAlbumMultiTemplateRequestParams = (MaasAlbumMultiTemplateRequestParams) this.f17670d.getIntent().getParcelableExtra("request_params");
        return maasAlbumMultiTemplateRequestParams == null ? new MaasAlbumMultiTemplateRequestParams(ph5.p0.f327427d, false, false, false, null, 30, null) : maasAlbumMultiTemplateRequestParams;
    }
}
