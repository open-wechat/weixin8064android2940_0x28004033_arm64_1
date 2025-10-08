package com.tencent.unit_rc;

import com.tencent.unit_rc.cleaner.Cleaner;
import di5.a;
import kotlin.Metadata;
import kotlin.jvm.internal.q;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\n \u0002*\u0004\u0018\u00010\u00010\u0001H\n\u00a2\u0006\u0002\b\u0003"}, d2 = {"<anonymous>", "Lcom/tencent/unit_rc/cleaner/Cleaner;", "kotlin.jvm.PlatformType", "invoke"}, k = 3, mv = {1, 7, 1}, xi = 48)
/* loaded from: classes15.dex */
public final class BaseObjectFinalizer$cleaner$2 extends q implements a {
    public static final BaseObjectFinalizer$cleaner$2 INSTANCE = new BaseObjectFinalizer$cleaner$2();

    public BaseObjectFinalizer$cleaner$2() {
        super(0);
    }

    @Override // di5.a
    public final Cleaner invoke() {
        return Cleaner.create();
    }
}
