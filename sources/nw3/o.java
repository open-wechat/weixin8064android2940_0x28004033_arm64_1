package nw3;

import android.graphics.Bitmap;
import com.tencent.mm.plugin.sns.cover.preview.SnsImageBackPreview;
import com.tencent.mm.plugin.sns.storage.s1;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import oh5.f0;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class o extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ SnsImageBackPreview f314901d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ iw3.g f314902e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o(SnsImageBackPreview snsImageBackPreview, iw3.g gVar) {
        super(1);
        this.f314901d = snsImageBackPreview;
        this.f314902e = gVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) throws JSONException {
        iw3.i snsCoverReporter;
        iw3.i snsCoverReporter2;
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.cover.preview.SnsImageBackPreview$loadCover$1");
        Bitmap it = (Bitmap) obj;
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.cover.preview.SnsImageBackPreview$loadCover$1");
        kotlin.jvm.internal.o.g(it, "it");
        SnsImageBackPreview snsImageBackPreview = this.f314901d;
        SnsImageBackPreview.access$getCoverFoldImageView(snsImageBackPreview).setImageBitmap(it);
        iw3.k kVarAccess$getSnsCoverStatusProvider$p = SnsImageBackPreview.access$getSnsCoverStatusProvider$p(snsImageBackPreview);
        if (kVarAccess$getSnsCoverStatusProvider$p != null && (snsCoverReporter2 = kVarAccess$getSnsCoverStatusProvider$p.getSnsCoverReporter()) != null) {
            ((ow3.a) snsCoverReporter2).d();
        }
        iw3.k kVarAccess$getSnsCoverStatusProvider$p2 = SnsImageBackPreview.access$getSnsCoverStatusProvider$p(snsImageBackPreview);
        if (kVarAccess$getSnsCoverStatusProvider$p2 != null && (snsCoverReporter = kVarAccess$getSnsCoverStatusProvider$p2.getSnsCoverReporter()) != null) {
            JSONObject jSONObject = new JSONObject();
            s1 s1Var = (s1) this.f314902e;
            Long lD0 = s1Var.D0();
            kotlin.jvm.internal.o.f(lD0, "getSnsObjId(...)");
            jSONObject.put("snsid", lD0.longValue());
            jSONObject.put("url", s1Var.y0());
            jSONObject.put("width", it.getWidth());
            jSONObject.put("height", it.getHeight());
            ((ow3.a) snsCoverReporter).b(jSONObject.toString());
        }
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.cover.preview.SnsImageBackPreview$loadCover$1");
        f0 f0Var = f0.f319900a;
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.cover.preview.SnsImageBackPreview$loadCover$1");
        return f0Var;
    }
}
