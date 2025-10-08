package uz1;

import com.tencent.mm.ui.base.MMTextureView;

/* loaded from: classes13.dex */
public class a implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ b f377017d;

    public a(b bVar) {
        this.f377017d = bVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        MMTextureView mMTextureView = this.f377017d.f377019e.f377039d;
        if (mMTextureView != null) {
            mMTextureView.setAlpha(1.0f);
        }
    }
}
