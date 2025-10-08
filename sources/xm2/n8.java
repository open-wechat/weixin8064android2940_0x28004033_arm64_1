package xm2;

import com.tencent.mm.plugin.finder.video.FinderVideoLayout;

/* loaded from: classes2.dex */
public final class n8 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderVideoLayout f425087d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f425088e;

    public n8(FinderVideoLayout finderVideoLayout, boolean z16) {
        this.f425087d = finderVideoLayout;
        this.f425088e = z16;
    }

    @Override // java.lang.Runnable
    public final void run() {
        FinderVideoLayout finderVideoLayout = this.f425087d;
        di5.p videoPauseCallback = finderVideoLayout.getVideoPauseCallback();
        if (videoPauseCallback != null) {
            videoPauseCallback.invoke(Boolean.valueOf(this.f425088e), finderVideoLayout.getPlayInfo());
        }
        finderVideoLayout.getClass();
    }
}
