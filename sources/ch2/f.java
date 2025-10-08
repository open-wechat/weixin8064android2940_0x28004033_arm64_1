package ch2;

import com.tencent.mm.plugin.finder.storage.a20;
import java.util.ArrayList;
import kotlin.jvm.internal.o;
import o32.g;
import oh5.n;
import rg2.y2;
import sf2.j5;
import tg2.m;

/* loaded from: classes9.dex */
public final class f extends m {

    /* renamed from: q, reason: collision with root package name */
    public final String f23807q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(ArrayList feedDataList, di5.a autoPlayManager, y2 caller, di5.a loadMoreCall, di5.a canLoadingMore, int i16) {
        super(feedDataList, autoPlayManager, caller, loadMoreCall, canLoadingMore, i16);
        o.g(feedDataList, "feedDataList");
        o.g(autoPlayManager, "autoPlayManager");
        o.g(caller, "caller");
        o.g(loadMoreCall, "loadMoreCall");
        o.g(canLoadingMore, "canLoadingMore");
        this.f23807q = "VerticalNewEntrancePlayChecker";
    }

    @Override // tg2.m
    public int b() {
        a20 a20Var = a20.f118939a;
        return ((Number) ((g) ((n) a20.T3).getValue()).p()).intValue();
    }

    @Override // tg2.m
    public String c() {
        return this.f23807q;
    }

    @Override // tg2.m
    public boolean d(j5 j5Var) {
        return true;
    }
}
