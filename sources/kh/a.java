package kh;

import java.lang.Thread;

/* loaded from: classes8.dex */
public abstract class a {
    public static final boolean a(Thread thread) {
        Thread.State state;
        return (thread == null || !thread.isAlive() || (state = thread.getState()) == Thread.State.NEW || state == Thread.State.TERMINATED) ? false : true;
    }
}
