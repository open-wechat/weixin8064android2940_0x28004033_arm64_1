package vr1;

import gl.e8;
import ht4.e0;

/* loaded from: classes4.dex */
public class a extends e8 {

    /* renamed from: u */
    public static final e0 f385624u = e8.initAutoDBInfo(e8.class);

    /* renamed from: r */
    public long f385625r;

    /* renamed from: s */
    public String f385626s;

    /* renamed from: t */
    public boolean f385627t;

    public a() {
    }

    @Override // gl.e8, ht4.f0
    public e0 getDBInfo() {
        return f385624u;
    }

    public String toString() {
        return "NewUserBehaviourCache{, cacheTime=" + this.f385625r + ", isKeyView=" + this.f385627t + ", reportStr=" + this.f385626s + "'}";
    }

    public a(long j16, String str) {
        this.f385625r = j16;
        this.f385626s = str;
    }
}
