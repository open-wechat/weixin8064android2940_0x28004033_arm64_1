package u44;

import bv4.n0;
import com.tencent.mm.repairer.config.textstatus.multiple.RepairerConfigTextStatusMultipleBrowse;
import iw1.e0;
import kotlin.jvm.internal.q;
import oy1.e;
import v55.c1;

/* loaded from: classes3.dex */
public final class a extends q implements di5.a {

    /* renamed from: d */
    public static final a f369892d = new a();

    public a() {
        super(0);
    }

    @Override // di5.a
    public Object invoke() {
        RepairerConfigTextStatusMultipleBrowse repairerConfigTextStatusMultipleBrowse = new RepairerConfigTextStatusMultipleBrowse();
        int iG = c1.f378898a.g(repairerConfigTextStatusMultipleBrowse);
        boolean z16 = true;
        if (iG != 2 && (iG == 3 || 1 != ((e) ((e0) n0.c(e0.class))).Ta(repairerConfigTextStatusMultipleBrowse))) {
            z16 = false;
        }
        return Boolean.valueOf(z16);
    }
}
