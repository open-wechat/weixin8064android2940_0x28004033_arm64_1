package android.support.v4.media;

import android.graphics.Bitmap;
import android.os.Bundle;

/* loaded from: classes9.dex */
public final class q {

    /* renamed from: a, reason: collision with root package name */
    public final Bundle f4793a = new Bundle();

    public MediaMetadataCompat a() {
        return new MediaMetadataCompat(this.f4793a);
    }

    public q b(String str, Bitmap bitmap) {
        t0.b bVar = MediaMetadataCompat.f4770f;
        if (!bVar.containsKey(str) || ((Integer) bVar.getOrDefault(str, null)).intValue() == 2) {
            this.f4793a.putParcelable(str, bitmap);
            return this;
        }
        throw new IllegalArgumentException("The " + str + " key cannot be used to put a Bitmap");
    }

    public q c(String str, long j16) {
        t0.b bVar = MediaMetadataCompat.f4770f;
        if (!bVar.containsKey(str) || ((Integer) bVar.getOrDefault(str, null)).intValue() == 0) {
            this.f4793a.putLong(str, j16);
            return this;
        }
        throw new IllegalArgumentException("The " + str + " key cannot be used to put a long");
    }

    public q d(String str, String str2) {
        t0.b bVar = MediaMetadataCompat.f4770f;
        if (!bVar.containsKey(str) || ((Integer) bVar.getOrDefault(str, null)).intValue() == 1) {
            this.f4793a.putCharSequence(str, str2);
            return this;
        }
        throw new IllegalArgumentException("The " + str + " key cannot be used to put a String");
    }

    public q e(String str, CharSequence charSequence) {
        t0.b bVar = MediaMetadataCompat.f4770f;
        if (!bVar.containsKey(str) || ((Integer) bVar.getOrDefault(str, null)).intValue() == 1) {
            this.f4793a.putCharSequence(str, charSequence);
            return this;
        }
        throw new IllegalArgumentException("The " + str + " key cannot be used to put a CharSequence");
    }
}
