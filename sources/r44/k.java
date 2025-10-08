package r44;

import bv4.n0;
import com.tencent.mm.repairer.config.textstatus.affdb.RepairerConfigTextStatusTransferMaxTryCount;

/* loaded from: classes8.dex */
public final class k extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public static final k f342003d = new k();

    public k() {
        super(0);
    }

    @Override // di5.a
    public Object invoke() {
        String strDb = ((oy1.e) ((iw1.e0) n0.c(iw1.e0.class))).Db(new RepairerConfigTextStatusTransferMaxTryCount());
        return Integer.valueOf(strDb != null ? Integer.parseInt(strDb) : 1);
    }
}
