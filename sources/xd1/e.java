package xd1;

import android.content.Context;
import android.view.View;
import nt0.i2;

/* loaded from: classes8.dex */
public class e extends f implements a {

    /* renamed from: e, reason: collision with root package name */
    public o61.c f422604e;

    /* renamed from: f, reason: collision with root package name */
    public i2 f422605f;

    public e(Context context) {
        super(context);
        this.f422604e = null;
    }

    @Override // xd1.a
    public i2 getKeyValueSet() {
        return this.f422605f;
    }

    @Override // o61.b
    public o61.c getReferrerPolicy() {
        return this.f422604e;
    }

    @Override // xd1.a
    public View getView() {
        return this;
    }

    @Override // xd1.c
    public void setImageByteArray(byte[] bArr) {
    }

    public void setImageFilePath(String str) {
    }

    public void setInterceptEvent(boolean z16) {
        this.f422606d = z16;
    }

    @Override // xd1.a
    public void setKeyValueSet(i2 i2Var) {
        this.f422605f = i2Var;
    }

    @Override // o61.b
    public void setReferrerPolicy(o61.c cVar) {
        this.f422604e = cVar;
    }
}
