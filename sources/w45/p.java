package w45;

import com.tencent.mm.sdk.platformtools.m2;
import java.util.LinkedList;
import wq4.sj5;

/* loaded from: classes7.dex */
public class p implements rw4.e {

    /* renamed from: a */
    public final /* synthetic */ u f388941a;

    public p(u uVar) {
        this.f388941a = uVar;
    }

    @Override // rw4.e
    public int a() {
        LinkedList linkedList = this.f388941a.f388956t;
        if (linkedList == null) {
            return 0;
        }
        return linkedList.size();
    }

    @Override // rw4.e
    public String b(int i16) {
        if (i16 < 0) {
            m2.e("MicroMsg.SearchResultAdapter", "pos is invalid", null);
            return null;
        }
        u uVar = this.f388941a;
        sj5 sj5VarU = uVar.u(i16 + uVar.l() + 1);
        if (sj5VarU == null) {
            return null;
        }
        return sj5VarU.f409907d.f406577d;
    }
}
