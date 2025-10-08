package to2;

import com.tencent.mm.plugin.finder.storage.a20;
import dz0.w6;
import kotlin.Result;
import kotlin.ResultKt;
import wq4.iu2;
import wq4.kr2;
import wq4.or2;

/* loaded from: classes2.dex */
public final class k2 extends t1 {
    @Override // to2.t1
    public int A3(String source, int i16, String username) {
        kotlin.jvm.internal.o.g(source, "source");
        kotlin.jvm.internal.o.g(username, "username");
        a20 a20Var = a20.f118939a;
        boolean z16 = ((Number) ((o32.g) ((oh5.n) a20.f118988d3).getValue()).p()).intValue() == 1;
        k12.b bVar = k12.b.f285577e;
        iu2 iu2Var = (iu2) bVar.u1().d().getCustom(17);
        boolean z17 = iu2Var != null ? iu2Var.getBoolean(2) : true;
        iu2 iu2Var2 = (iu2) bVar.u1().d().getCustom(17);
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderWxMessageTabStateCacheVM", "[findTabIndex] isEnable=" + z16 + " enableLike=" + z17 + " enableComment=" + (iu2Var2 != null ? iu2Var2.getBoolean(3) : true), null);
        int i17 = ((w6) bv4.n0.c(w6.class)).ke().G0(lp2.a.f299050m[1]) != null ? 1 : 0;
        if (i16 == 3) {
            int iB3 = B3(source, "WxMessageEntryRight", username);
            com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderWxMessageTabStateCacheVM", "[findTabIndex] use extInfo index=" + iB3, null);
            if (iB3 != -1) {
                return iB3;
            }
        }
        return i17;
    }

    @Override // to2.t1
    public int B3(String source, String path, String str) {
        or2 or2Var;
        kotlin.jvm.internal.o.g(source, "source");
        kotlin.jvm.internal.o.g(path, "path");
        kr2 kr2VarG0 = ((w6) bv4.n0.c(w6.class)).ke().G0(path);
        int i16 = 1;
        if (!(kr2VarG0 != null && kr2VarG0.f403379n == 4)) {
            StringBuilder sb6 = new StringBuilder();
            sb6.append(source);
            sb6.append(" [getEnterTabIndexBy] path=");
            sb6.append(path);
            sb6.append(", index=-1,show_ext_info_type:");
            sb6.append(kr2VarG0 != null ? Integer.valueOf(kr2VarG0.f403379n) : null);
            com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderWxMessageTabStateCacheVM", sb6.toString(), null);
            return -1;
        }
        com.tencent.mm.protobuf.g gVar = kr2VarG0.f403380o;
        byte[] bArrG = gVar != null ? gVar.g() : null;
        if (bArrG != null) {
            or2Var = new or2();
            try {
                Result.Companion companion = Result.INSTANCE;
                Result.m311constructorimpl(or2Var.parseFrom(bArrG));
            } catch (Throwable th6) {
                Result.Companion companion2 = Result.INSTANCE;
                Result.m311constructorimpl(ResultKt.createFailure(th6));
            }
        } else {
            or2Var = new or2();
        }
        if (or2Var.getInteger(0) == 1) {
            i16 = 0;
        } else if (or2Var.getInteger(0) != 2) {
            i16 = -1;
        }
        this.f366382f.put(str, Integer.valueOf(i16));
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderWxMessageTabStateCacheVM", source + " [getEnterTabIndexBy] path=" + path + ", index=" + i16, null);
        return i16;
    }

    @Override // to2.t1
    public void E3(int i16, Integer[] redDotFlags, String username) {
        kotlin.jvm.internal.o.g(redDotFlags, "redDotFlags");
        kotlin.jvm.internal.o.g(username, "username");
        kr2 kr2VarG0 = ((w6) bv4.n0.c(w6.class)).ke().G0("WxMessageLike");
        kr2 kr2VarG02 = ((w6) bv4.n0.c(w6.class)).ke().G0("WxMessageComment");
        redDotFlags[0] = Integer.valueOf(D3(kr2VarG0));
        redDotFlags[1] = Integer.valueOf(D3(kr2VarG02));
    }
}
