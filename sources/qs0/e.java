package qs0;

import android.content.Intent;
import com.tencent.mm.mj_template.api.MaasAlbumMultiTemplateRequestParams;
import kotlin.jvm.internal.q;

/* loaded from: classes10.dex */
public final class e extends q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Intent f339457d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(Intent intent) {
        super(0);
        this.f339457d = intent;
    }

    @Override // di5.a
    public Object invoke() {
        return (MaasAlbumMultiTemplateRequestParams) this.f339457d.getParcelableExtra("request_params");
    }
}
