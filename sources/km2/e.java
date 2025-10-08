package km2;

import com.tencent.mm.plugin.finder.storage.FinderItem;
import com.tencent.mm.sdk.platformtools.m2;
import fk2.k2;
import kotlin.jvm.internal.o;
import lm2.g;
import lm2.m;
import nt0.kc;

/* loaded from: classes2.dex */
public abstract class e extends m {

    /* renamed from: e */
    public final String f291485e;

    /* renamed from: f */
    public long f291486f;

    /* renamed from: g */
    public long f291487g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(String taskId) {
        super(taskId);
        o.g(taskId, "taskId");
        this.f291485e = "Finder.FinderTaskStage";
    }

    public static /* synthetic */ void i(e eVar, String str, FinderItem finderItem, int i16, String str2, int i17, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: reportTrace");
        }
        if ((i17 & 4) != 0) {
            i16 = 0;
        }
        if ((i17 & 8) != 0) {
            str2 = "";
        }
        eVar.h(str, finderItem, i16, str2);
    }

    @Override // lm2.m
    public g c() {
        StringBuilder sb6 = new StringBuilder("task-");
        String str = this.f298765d;
        sb6.append(str);
        sb6.append(" start");
        String string = sb6.toString();
        String str2 = this.f291485e;
        m2.j(str2, string, null);
        this.f291486f = kc.c();
        this.f291487g = 0L;
        g gVarJ = j();
        this.f291487g = kc.c() - this.f291486f;
        m2.j(str2, "task-" + str + " end", null);
        return gVarJ;
    }

    public final long g() {
        long j16 = this.f291487g;
        return j16 == 0 ? kc.c() - this.f291486f : j16;
    }

    public final void h(String customKey, FinderItem finderItem, int i16, String str) {
        o.g(customKey, "customKey");
        o.g(finderItem, "finderItem");
        k2 k2Var = k2.f230402a;
        k2Var.H(customKey, finderItem.field_reportObject, k2Var.q(finderItem.field_reportObject, finderItem, i16, str));
    }

    public abstract g j();
}
