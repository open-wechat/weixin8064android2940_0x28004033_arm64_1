package s3;

import android.app.RemoteInput;
import android.os.Bundle;
import android.os.Parcelable;

/* loaded from: classes9.dex */
public abstract class k0 {
    public static RemoteInput.Builder a(RemoteInput.Builder builder, Bundle bundle) {
        return builder.addExtras(bundle);
    }

    public static RemoteInput b(RemoteInput.Builder builder) {
        return builder.build();
    }

    public static Parcelable c(RemoteInput remoteInput) {
        return remoteInput;
    }

    public static RemoteInput.Builder d(String str) {
        return new RemoteInput.Builder(str);
    }

    public static boolean e(RemoteInput remoteInput) {
        return remoteInput.getAllowFreeFormInput();
    }

    public static CharSequence[] f(RemoteInput remoteInput) {
        return remoteInput.getChoices();
    }

    public static Bundle g(RemoteInput remoteInput) {
        return remoteInput.getExtras();
    }

    public static CharSequence h(RemoteInput remoteInput) {
        return remoteInput.getLabel();
    }

    public static String i(RemoteInput remoteInput) {
        return remoteInput.getResultKey();
    }

    public static RemoteInput.Builder j(RemoteInput.Builder builder, boolean z16) {
        return builder.setAllowFreeFormInput(z16);
    }

    public static RemoteInput.Builder k(RemoteInput.Builder builder, CharSequence[] charSequenceArr) {
        return builder.setChoices(charSequenceArr);
    }

    public static RemoteInput.Builder l(RemoteInput.Builder builder, CharSequence charSequence) {
        return builder.setLabel(charSequence);
    }
}
