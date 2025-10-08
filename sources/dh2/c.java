package dh2;

import com.tencent.mm.protobuf.g;
import com.tencent.mm.sdk.platformtools.m2;
import fh2.j;
import java.util.LinkedList;
import kotlin.jvm.internal.q;
import wq4.i52;

/* loaded from: classes9.dex */
public final class c extends q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f211496d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ih2.a f211497e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f211498f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f211499g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f211500h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ int f211501i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(int i16, ih2.a aVar, String str, int i17, int i18, int i19) {
        super(0);
        this.f211496d = i16;
        this.f211497e = aVar;
        this.f211498f = str;
        this.f211499g = i17;
        this.f211500h = i18;
        this.f211501i = i19;
    }

    @Override // di5.a
    public Object invoke() {
        int i16 = this.f211496d;
        ih2.a aVar = this.f211497e;
        int i17 = aVar.f270043e;
        g gVarF = ((j) aVar.f270045g).f229341g.f();
        String str = this.f211498f;
        LinkedList linkedList = new LinkedList();
        linkedList.add(aVar.f270044f);
        int i18 = this.f211499g;
        i52 i52Var = new i52();
        int i19 = this.f211500h;
        i52Var.set(0, Integer.valueOf(i19));
        int i26 = this.f211501i;
        if (i19 != i26 && i26 != 0) {
            LinkedList list = i52Var.getList(6);
            i52 i52Var2 = new i52();
            i52Var2.set(0, Integer.valueOf(i26));
            list.add(i52Var2);
        }
        zg2.a aVar2 = new zg2.a(i16, i17, gVarF, str, linkedList, i18, 0L, null, i52Var, 0, 0.0f, false, null, null, null, false, 65088, null);
        m2.j("LiveStreamTabPreloadManager", "#loadDataWithCgi req=" + aVar2, null);
        return new zg2.c(aVar2, null, null, 2, null);
    }
}
