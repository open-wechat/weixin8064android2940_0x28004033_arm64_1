package v4;

import androidx.media.AudioAttributesImpl;
import androidx.media.AudioAttributesImplApi26;

/* loaded from: classes13.dex */
public class c extends b {
    @Override // v4.b, v4.a
    public a a(int i16) {
        this.f378109a.setUsage(i16);
        return this;
    }

    @Override // v4.b
    /* renamed from: b */
    public b a(int i16) {
        this.f378109a.setUsage(i16);
        return this;
    }

    @Override // v4.b, v4.a
    public AudioAttributesImpl build() {
        return new AudioAttributesImplApi26(this.f378109a.build());
    }
}
