package com.tencent.unit_rc.ur;

import di5.l;
import kotlin.Metadata;
import kotlin.jvm.internal.i;
import urgen.ur_96F1.UR_6679;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0016\u0018\u0000 \u00032\u00020\u0001:\u0001\u0003B\u0005\u00a2\u0006\u0002\u0010\u0002\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/unit_rc/ur/ThreadUtilsCpp;", "", "()V", "Companion", "unit_rc_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
/* loaded from: classes14.dex */
public class ThreadUtilsCpp {

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0007\u0010\bJ&\u0010\u0006\u001a\u00020\u00042\u001c\u0010\u0005\u001a\u0018\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0002H\u0007\u00a8\u0006\t"}, d2 = {"Lcom/tencent/unit_rc/ur/ThreadUtilsCpp$Companion;", "", "Lkotlin/Function1;", "Lkotlin/Function0;", "Loh5/f0;", "runnable", "registerAsyncRun", "<init>", "()V", "unit_rc_release"}, k = 1, mv = {1, 7, 1})
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(i iVar) {
            this();
        }

        public final void registerAsyncRun(l lVar) {
            UR_6679.UR_908D(FuncDeclareKt.INSTANCE.Void_Func_Void_Empty_ToObj(lVar));
        }
    }

    public static final void registerAsyncRun(l lVar) {
        INSTANCE.registerAsyncRun(lVar);
    }
}
