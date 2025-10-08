package dd2;

import gl.m4;

/* loaded from: classes7.dex */
public final class p extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ long f210260d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p(long j16) {
        super(1);
        this.f210260d = j16;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        return Boolean.valueOf(((m4) obj).field_liveId == this.f210260d);
    }
}
