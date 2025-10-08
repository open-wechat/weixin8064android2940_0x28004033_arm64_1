package s3;

import android.app.Notification;
import android.app.Person;

/* loaded from: classes11.dex */
public abstract class a1 {
    public static Notification.Builder a(Notification.Builder builder, Person person) {
        return builder.addPerson(person);
    }

    public static Notification.Action.Builder b(Notification.Action.Builder builder, int i16) {
        return builder.setSemanticAction(i16);
    }
}
