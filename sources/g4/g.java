package g4;

import android.content.ClipData;
import android.view.ContentInfo;
import java.util.Objects;

/* loaded from: classes14.dex */
public final class g implements h {

    /* renamed from: a, reason: collision with root package name */
    public final ContentInfo.Builder f235885a;

    public g(m mVar) {
        ContentInfo contentInfoA = mVar.f235914a.a();
        Objects.requireNonNull(contentInfoA);
        this.f235885a = new ContentInfo.Builder(contentInfoA);
    }

    @Override // g4.h
    public void a(ClipData clipData) {
        this.f235885a.setClip(clipData);
    }

    @Override // g4.h
    public m build() {
        return new m(new j(this.f235885a.build()));
    }
}
