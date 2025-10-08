package lv0;

import com.tencent.mm.repairer.config.profile.RepairerConfigOplogOpt;
import com.tencent.mm.sdk.platformtools.d4;
import com.tencent.mm.sdk.platformtools.e4;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x3;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import rg0.j1;
import s53.i0;
import wq4.lq4;

/* loaded from: classes7.dex */
public class y implements d4 {

    /* renamed from: d, reason: collision with root package name */
    public int f300849d = 0;

    /* renamed from: e, reason: collision with root package name */
    public int f300850e = 0;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ b0 f300851f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ List f300852g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ LinkedList f300853h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ LinkedList f300854i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ b0 f300855m;

    public y(b0 b0Var, List list, LinkedList linkedList, LinkedList linkedList2, b0 b0Var2) {
        this.f300851f = b0Var;
        this.f300852g = list;
        this.f300853h = linkedList;
        this.f300854i = linkedList2;
        this.f300855m = b0Var2;
    }

    @Override // com.tencent.mm.sdk.platformtools.d4
    public boolean onTimerExpired() {
        List list = this.f300852g;
        int size = list.size();
        LinkedList linkedList = this.f300853h;
        int size2 = linkedList.size();
        int i16 = size < size2 ? size : size2;
        if (size != size2) {
            m2.s("MicroMsg.OplogService", "summeroplog oplogSize[%d] not equal to resultSize[%d]! now size[%d] respIndex[%d]", Integer.valueOf(size), Integer.valueOf(size2), Integer.valueOf(i16), Integer.valueOf(this.f300849d));
        }
        ArrayList arrayList = new ArrayList();
        int i17 = this.f300849d;
        b0 b0Var = this.f300851f;
        if (i17 >= i16) {
            b0Var.f300812d = false;
            if (this.f300850e > 0) {
                e4 e4Var = b0Var.f300818m;
                long j16 = ((on0.f) b0Var.f300813e).size() > 0 ? 500L : 0L;
                e4Var.c(j16, j16);
            }
            return false;
        }
        int i18 = i17 + 20;
        if (i18 <= i16) {
            i16 = i18;
        }
        while (true) {
            int i19 = this.f300849d;
            if (i19 >= i16) {
                break;
            }
            int iIntValue = ((Integer) linkedList.get(i19)).intValue();
            i0 i0Var = (i0) list.get(this.f300849d);
            int i26 = this.f300849d;
            LinkedList linkedList2 = this.f300854i;
            lq4 lq4Var = i26 < linkedList2.size() ? (lq4) linkedList2.get(this.f300849d) : null;
            int i27 = i0Var.f351959b;
            m2.j("MicroMsg.OplogService", "summeroplog id:%d, cmd:%d, result:%d", Integer.valueOf(i27), Integer.valueOf(i0Var.b()), Integer.valueOf(iIntValue));
            x3.h(new x(this, i0Var, iIntValue, lq4Var));
            if (iIntValue == 0 || iIntValue == -3400) {
                this.f300850e++;
                arrayList.add(i0Var);
                ((on0.f) b0Var.f300813e).remove(Integer.valueOf(i27));
            } else if (iIntValue == -433) {
                m2.e("MicroMsg.OplogService", "oplog not yet process, id:%d, cmd:%d", Integer.valueOf(i27), Integer.valueOf(i0Var.b()));
            } else {
                Integer num = (Integer) ((on0.f) b0Var.f300813e).i(Integer.valueOf(i27));
                if (num == null) {
                    ((on0.f) b0Var.f300813e).j(Integer.valueOf(i27), 1);
                } else if (num.intValue() < 2) {
                    ((on0.f) b0Var.f300813e).j(Integer.valueOf(i27), Integer.valueOf(num.intValue() + 1));
                } else {
                    arrayList.add(i0Var);
                }
            }
            this.f300849d++;
        }
        int size3 = arrayList.size();
        if (size3 > 0) {
            j1.i();
            long jB = j1.u().f345459f.b(Thread.currentThread().getId());
            for (int i28 = 0; i28 < size3; i28++) {
                if (qy1.d.g().c(new RepairerConfigOplogOpt()) == 1) {
                    i0 i0Var2 = (i0) arrayList.get(i28);
                    b0Var.l().e0(i0Var2);
                    ((on0.f) b0Var.f300813e).remove(Integer.valueOf(i0Var2.f351959b));
                } else {
                    b0Var.l().e0((i0) arrayList.get(i28));
                }
            }
            j1.i();
            j1.u().f345459f.h(jB);
        }
        return true;
    }

    public String toString() {
        return super.toString() + "|RespHandler";
    }
}
