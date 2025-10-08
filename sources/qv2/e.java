package qv2;

import com.tencent.mm.sdk.platformtools.d4;

/* loaded from: classes6.dex */
public class e implements d4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ j f340469d;

    public e(j jVar) {
        this.f340469d = jVar;
    }

    @Override // com.tencent.mm.sdk.platformtools.d4
    public boolean onTimerExpired() {
        this.f340469d.a();
        return false;
    }
}
