package s3;

import android.app.RemoteInput;

/* loaded from: classes9.dex */
public abstract class s1 {
    public static int a(Object obj) {
        return ((RemoteInput) obj).getEditChoicesBeforeSending();
    }

    public static RemoteInput.Builder b(RemoteInput.Builder builder, int i16) {
        return builder.setEditChoicesBeforeSending(i16);
    }
}
