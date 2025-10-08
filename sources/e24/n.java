package e24;

import gl.wa;
import ht4.e0;
import ht4.i0;
import ht4.l0;
import ht4.o0;
import ht4.u0;

/* loaded from: classes4.dex */
public final class n extends l0 implements o0 {

    /* renamed from: e, reason: collision with root package name */
    public static final String[] f218068e = {l0.getCreateSQLs(m.f218067v, "StoryRoomInfo")};

    /* renamed from: d, reason: collision with root package name */
    public final i0 f218069d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n(i0 db6) {
        super(db6, m.f218067v, "StoryRoomInfo", wa.f253378m);
        kotlin.jvm.internal.o.g(db6, "db");
        e0 e0Var = m.f218067v;
        this.f218069d = db6;
    }

    @Override // ht4.o0
    public void onNotifyChange(String str, u0 u0Var) {
    }
}
