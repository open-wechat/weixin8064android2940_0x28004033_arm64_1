package com.tencent.mm.plugin.finder.storage;

/* loaded from: classes6.dex */
public final class jw extends r32.a {

    /* renamed from: t, reason: collision with root package name */
    public int f119889t;

    public jw() {
        super(259200, "\u89c6\u9891url\u8fc7\u671f\u65f6\u957f\uff08\u79d2\uff09", null);
        this.f119889t = -1;
    }

    @Override // o32.g
    public Object p() {
        if (this.f119889t == -1) {
            this.f119889t = ((Number) super.p()).intValue();
            com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderFakeConfig", "KEEP_URL_VALID_TIME=" + this.f119889t, null);
        }
        return Integer.valueOf(this.f119889t);
    }
}
