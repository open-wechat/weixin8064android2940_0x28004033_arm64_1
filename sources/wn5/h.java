package wn5;

import java.security.PrivilegedAction;

/* loaded from: classes11.dex */
public final class h implements PrivilegedAction {
    @Override // java.security.PrivilegedAction
    public Object run() {
        return ClassLoader.getSystemClassLoader();
    }
}
