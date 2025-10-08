package xs0;

import com.tencent.mm.mj_template.api.MaasAlbumTemplateRequestParams;

/* loaded from: classes4.dex */
public final class f2 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ l2 f427363d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f2(l2 l2Var) {
        super(0);
        this.f427363d = l2Var;
    }

    @Override // di5.a
    public Object invoke() {
        MaasAlbumTemplateRequestParams maasAlbumTemplateRequestParams = (MaasAlbumTemplateRequestParams) this.f427363d.getIntent().getParcelableExtra("request_params");
        if (maasAlbumTemplateRequestParams != null) {
            return maasAlbumTemplateRequestParams.f65668e;
        }
        return null;
    }
}
