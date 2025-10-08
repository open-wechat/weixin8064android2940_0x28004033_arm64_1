package f74;

import kotlin.Result;

/* loaded from: classes7.dex */
public final class l1 implements xp4.m3 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ di5.l f226813a;

    public l1(di5.l lVar) {
        this.f226813a = lVar;
    }

    @Override // xp4.m3
    public final void a(int i16) {
        try {
            v4.g("showAddContactDialog, res:" + i16, "FlutterTingInteractPlugin");
            di5.l lVar = this.f226813a;
            if (i16 == 1) {
                v4.g("add OK, result send success", "FlutterTingInteractPlugin");
                Result.Companion companion = Result.INSTANCE;
                lVar.invoke(Result.m310boximpl(Result.m311constructorimpl(Boolean.TRUE)));
            } else {
                Result.Companion companion2 = Result.INSTANCE;
                lVar.invoke(Result.m310boximpl(Result.m311constructorimpl(Boolean.FALSE)));
            }
        } catch (Exception e16) {
            v4.f("showAddContactDialog, tingResult send exception e:" + e16.getMessage(), "FlutterTingInteractPlugin");
        }
    }
}
