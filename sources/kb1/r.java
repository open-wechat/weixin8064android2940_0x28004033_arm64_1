package kb1;

/* loaded from: classes8.dex */
public interface r {
    void a();

    default void b(String str) {
        c(103, str);
    }

    void c(int i16, String str);

    void onCancel();
}
