package g4;

import android.content.ClipData;
import android.net.Uri;
import android.os.Bundle;
import android.view.ContentInfo;

/* loaded from: classes14.dex */
public final class j implements k {

    /* renamed from: a, reason: collision with root package name */
    public final ContentInfo f235896a;

    public j(ContentInfo contentInfo) {
        contentInfo.getClass();
        this.f235896a = contentInfo;
    }

    @Override // g4.k
    public ContentInfo a() {
        return this.f235896a;
    }

    @Override // g4.k
    public ClipData b() {
        return this.f235896a.getClip();
    }

    @Override // g4.k
    public Uri c() {
        return this.f235896a.getLinkUri();
    }

    @Override // g4.k
    public Bundle getExtras() {
        return this.f235896a.getExtras();
    }

    @Override // g4.k
    public int getFlags() {
        return this.f235896a.getFlags();
    }

    @Override // g4.k
    public int getSource() {
        return this.f235896a.getSource();
    }

    public String toString() {
        return "ContentInfoCompat{" + this.f235896a + "}";
    }
}
