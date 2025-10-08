package dz0;

import android.content.Intent;

/* loaded from: classes.dex */
public final class r8 extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Intent f217361d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ long f217362e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ di5.l f217363f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r8(Intent intent, long j16, di5.l lVar) {
        super(2);
        this.f217361d = intent;
        this.f217362e = j16;
        this.f217363f = lVar;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        ((Boolean) obj).booleanValue();
        Intent intent = this.f217361d;
        intent.putExtra("KEY_INTENT_ENTER_ITEM_ID", this.f217362e);
        intent.putExtra("KEY_INTENT_FLUENT_VIDEO_ENTER", true);
        this.f217363f.invoke(Boolean.FALSE);
        return oh5.f0.f319900a;
    }
}
