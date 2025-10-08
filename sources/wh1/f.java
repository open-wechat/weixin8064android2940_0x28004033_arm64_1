package wh1;

import android.graphics.Bitmap;
import com.tencent.mm.plugin.ball.model.BallInfo;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes13.dex */
public class f implements wt0.u {

    /* renamed from: d */
    public final /* synthetic */ k f392025d;

    /* renamed from: e */
    public final /* synthetic */ int f392026e;

    /* renamed from: f */
    public final /* synthetic */ BallInfo f392027f;

    /* renamed from: g */
    public final /* synthetic */ b f392028g;

    public f(b bVar, k kVar, int i16, BallInfo ballInfo) {
        this.f392028g = bVar;
        this.f392025d = kVar;
        this.f392026e = i16;
        this.f392027f = ballInfo;
    }

    @Override // wt0.u
    public void b() {
        BallInfo ballInfo = this.f392027f;
        m2.j("MicroMsg.FloatBallMenuAdapter", "onLoadFailed, iconResId:%s, iconUrl:%s", Integer.valueOf(ballInfo.f87648u), ballInfo.f87645r);
        this.f392028g.y(this.f392025d, this.f392026e, ballInfo);
    }

    @Override // wt0.u
    public void d() {
        this.f392028g.y(this.f392025d, this.f392026e, this.f392027f);
    }

    @Override // wt0.i0
    public String key() {
        return "FloatMenuIcon#" + this.f392027f.e();
    }

    @Override // wt0.u
    public void onBitmapLoaded(Bitmap bitmap) {
        if (bitmap == null || bitmap.isRecycled()) {
            return;
        }
        k kVar = this.f392025d;
        kVar.f392037g.setVisibility(8);
        kVar.f392036f.setVisibility(0);
        kVar.f392036f.setImageBitmap(bitmap);
    }
}
