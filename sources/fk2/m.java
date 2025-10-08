package fk2;

import com.tencent.mm.autogen.mmdata.rpt.FinderChatEnterStruct;
import com.tencent.mm.storage.i8;

/* loaded from: classes7.dex */
public final class m implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f230466d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ long f230467e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ FinderChatEnterStruct f230468f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ n f230469g;

    public m(String str, long j16, FinderChatEnterStruct finderChatEnterStruct, n nVar) {
        this.f230466d = str;
        this.f230467e = j16;
        this.f230468f = finderChatEnterStruct;
        this.f230469g = nVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        long j16 = 0;
        long j17 = 0;
        for (i8 i8Var : ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).Ka().G1(this.f230466d, this.f230467e, Integer.MAX_VALUE)) {
            if (i8Var.getType() != 570425393 && i8Var.getType() != 10000 && i8Var.getType() != 10001 && i8Var.getType() != 10002) {
                int iJ0 = i8Var.J0();
                if (iJ0 == 0) {
                    j16++;
                } else if (iJ0 == 1) {
                    j17++;
                }
            }
        }
        FinderChatEnterStruct finderChatEnterStruct = this.f230468f;
        finderChatEnterStruct.f53755n = j16;
        finderChatEnterStruct.f53756o = j17;
        finderChatEnterStruct.k();
        p pVar = p.f230534a;
        this.f230469g.getClass();
        p.a(pVar, "RecordFinderChatEnter", finderChatEnterStruct);
    }
}
