package com.tencent.kinda.framework.kindalite;

import java.util.Iterator;
import kotlin.Metadata;
import kotlin.jvm.internal.i;
import wh5.a;
import wh5.b;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\r\b\u0086\u0081\u0002\u0018\u0000 \u000f2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u000fB\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000e\u00a8\u0006\u0010"}, d2 = {"Lcom/tencent/kinda/framework/kindalite/KindaLiteAppState;", "", "code", "", "(Ljava/lang/String;II)V", "getCode", "()I", "Idle", "Starting", "Running", "Paying", "PaySucceeded", "PendingStop", "Stopping", "Stopped", "Companion", "kinda-framework-lib_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class KindaLiteAppState {
    private static final /* synthetic */ a $ENTRIES;
    private static final /* synthetic */ KindaLiteAppState[] $VALUES;

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE;
    private final int code;
    public static final KindaLiteAppState Idle = new KindaLiteAppState("Idle", 0, 0);
    public static final KindaLiteAppState Starting = new KindaLiteAppState("Starting", 1, 1);
    public static final KindaLiteAppState Running = new KindaLiteAppState("Running", 2, 2);
    public static final KindaLiteAppState Paying = new KindaLiteAppState("Paying", 3, 3);
    public static final KindaLiteAppState PaySucceeded = new KindaLiteAppState("PaySucceeded", 4, 4);
    public static final KindaLiteAppState PendingStop = new KindaLiteAppState("PendingStop", 5, 5);
    public static final KindaLiteAppState Stopping = new KindaLiteAppState("Stopping", 6, 6);
    public static final KindaLiteAppState Stopped = new KindaLiteAppState("Stopped", 7, 7);

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0005\u001a\u00020\u0006\u00a8\u0006\u0007"}, d2 = {"Lcom/tencent/kinda/framework/kindalite/KindaLiteAppState$Companion;", "", "()V", "fromCode", "Lcom/tencent/kinda/framework/kindalite/KindaLiteAppState;", "code", "", "kinda-framework-lib_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(i iVar) {
            this();
        }

        public final KindaLiteAppState fromCode(int code) {
            Object next;
            Iterator<E> it = KindaLiteAppState.getEntries().iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                if (((KindaLiteAppState) next).getCode() == code) {
                    break;
                }
            }
            return (KindaLiteAppState) next;
        }
    }

    private static final /* synthetic */ KindaLiteAppState[] $values() {
        return new KindaLiteAppState[]{Idle, Starting, Running, Paying, PaySucceeded, PendingStop, Stopping, Stopped};
    }

    static {
        KindaLiteAppState[] kindaLiteAppStateArr$values = $values();
        $VALUES = kindaLiteAppStateArr$values;
        $ENTRIES = b.a(kindaLiteAppStateArr$values);
        INSTANCE = new Companion(null);
    }

    private KindaLiteAppState(String str, int i16, int i17) {
        this.code = i17;
    }

    public static a getEntries() {
        return $ENTRIES;
    }

    public static KindaLiteAppState valueOf(String str) {
        return (KindaLiteAppState) Enum.valueOf(KindaLiteAppState.class, str);
    }

    public static KindaLiteAppState[] values() {
        return (KindaLiteAppState[]) $VALUES.clone();
    }

    public final int getCode() {
        return this.code;
    }
}
