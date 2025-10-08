package u44;

import bv4.n0;
import com.tencent.mm.repairer.config.textstatus.multiple.RepairerConfigTextStatusMultiplePublish;
import iw1.e0;
import kotlin.jvm.internal.q;
import oy1.e;
import v55.c1;

/* loaded from: classes3.dex */
public final class b extends q implements di5.a {

    /* renamed from: d */
    public static final b f369893d = new b();

    public b() {
        super(0);
    }

    @Override // di5.a
    public Object invoke() {
        RepairerConfigTextStatusMultiplePublish repairerConfigTextStatusMultiplePublish = new RepairerConfigTextStatusMultiplePublish();
        int iG = c1.f378898a.g(repairerConfigTextStatusMultiplePublish);
        boolean z16 = true;
        if (iG != 2 && (iG == 3 || 1 != ((e) ((e0) n0.c(e0.class))).Ta(repairerConfigTextStatusMultiplePublish))) {
            z16 = false;
        }
        return Boolean.valueOf(z16);
    }
}
