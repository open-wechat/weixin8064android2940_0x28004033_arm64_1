package org.chromium.base;

/* loaded from: classes14.dex */
public interface UnownedUserData {
    default boolean informOnDetachmentFromHost() {
        return true;
    }

    default void onDetachedFromHost(UnownedUserDataHost unownedUserDataHost) {
    }
}
