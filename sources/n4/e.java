package n4;

import android.view.Choreographer;

/* loaded from: classes15.dex */
public class e extends c {

    /* renamed from: b */
    public final Choreographer f308605b;

    /* renamed from: c */
    public final Choreographer.FrameCallback f308606c;

    public e(a aVar) {
        super(aVar);
        this.f308605b = Choreographer.getInstance();
        this.f308606c = new d(this);
    }
}
