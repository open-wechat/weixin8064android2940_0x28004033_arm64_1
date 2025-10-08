package gt4;

import android.os.Message;

/* loaded from: classes8.dex */
public abstract class c implements a {
    public void a() {
    }

    public void b() {
    }

    public boolean c(Message message) {
        return false;
    }

    @Override // gt4.a
    public String getName() {
        String name = getClass().getName();
        return name.substring(name.lastIndexOf(36) + 1);
    }
}
