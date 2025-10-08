package jn3;

import android.graphics.Point;
import com.tencent.mm.plugin.scanner.model.i1;

/* loaded from: classes13.dex */
public class i implements i1 {

    /* renamed from: d */
    public final /* synthetic */ Point f281476d;

    /* renamed from: e */
    public final /* synthetic */ int f281477e;

    /* renamed from: f */
    public final /* synthetic */ int f281478f;

    /* renamed from: g */
    public final /* synthetic */ boolean f281479g;

    /* renamed from: h */
    public final /* synthetic */ q f281480h;

    public i(q qVar, Point point, int i16, int i17, boolean z16) {
        this.f281480h = qVar;
        this.f281476d = point;
        this.f281477e = i16;
        this.f281478f = i17;
        this.f281479g = z16;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f281480h.d(this.f281476d, this.f281477e, this.f281478f, this.f281479g);
    }
}
