package cl0;

import com.tencent.mm.magicbrush.plugin.scl.view.MagicSclViewContainer;
import com.tencent.mm.sdk.platformtools.m2;
import nk0.x;
import org.json.JSONException;
import pk0.f0;

/* loaded from: classes8.dex */
public final class d implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ MagicSclViewContainer f24611d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ f0 f24612e;

    public d(MagicSclViewContainer magicSclViewContainer, f0 f0Var) {
        this.f24611d = magicSclViewContainer;
        this.f24612e = f0Var;
    }

    @Override // java.lang.Runnable
    public final void run() throws JSONException {
        StringBuilder sb6 = new StringBuilder();
        MagicSclViewContainer magicSclViewContainer = this.f24611d;
        x frameSet = magicSclViewContainer.getFrameSet();
        sb6.append(frameSet != null ? frameSet.hashCode() : 0);
        sb6.append(" notify bind:");
        sb6.append(this.f24612e);
        m2.j("MicroMsg.MagicSclViewContainer", sb6.toString(), null);
        x frameSet2 = magicSclViewContainer.getFrameSet();
        if (frameSet2 != null) {
            frameSet2.b();
        }
    }
}
