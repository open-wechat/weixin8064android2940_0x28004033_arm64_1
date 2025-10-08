package tv2;

import com.tencent.mm.modelvideo.MMVideoView;

/* loaded from: classes4.dex */
public class e implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ String f367239d;

    /* renamed from: e */
    public final /* synthetic */ int f367240e;

    /* renamed from: f */
    public final /* synthetic */ f f367241f;

    public e(f fVar, String str, int i16) {
        this.f367241f = fVar;
        this.f367239d = str;
        this.f367240e = i16;
    }

    @Override // java.lang.Runnable
    public void run() {
        MMVideoView mMVideoView = this.f367241f.f367243d.f367244d;
        if (mMVideoView != null) {
            mMVideoView.n(this.f367239d, this.f367240e);
        }
    }
}
