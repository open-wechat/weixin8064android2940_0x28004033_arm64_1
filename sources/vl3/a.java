package vl3;

/* loaded from: classes9.dex */
public final class a implements c75.c {

    /* renamed from: d, reason: collision with root package name */
    public final yq4.i f384297d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f384298e;

    public a(yq4.i exclusiveRingtoneData) {
        kotlin.jvm.internal.o.g(exclusiveRingtoneData, "exclusiveRingtoneData");
        this.f384297d = exclusiveRingtoneData;
    }

    @Override // c75.c
    public long getItemId() {
        return this.f384297d.f438757d != null ? r0.hashCode() : 0;
    }

    @Override // c75.c
    public int h() {
        return 1;
    }
}
