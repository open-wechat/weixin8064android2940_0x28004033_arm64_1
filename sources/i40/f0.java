package i40;

/* loaded from: classes12.dex */
public interface f0 {
    default void cancel() {
    }

    void fail();

    default boolean listenOnCreate() {
        return false;
    }

    default void onCreate(long j16) {
    }

    void success();
}
