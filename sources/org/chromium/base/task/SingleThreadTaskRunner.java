package org.chromium.base.task;

/* loaded from: classes11.dex */
public interface SingleThreadTaskRunner extends SequencedTaskRunner {
    boolean belongsToCurrentThread();
}
