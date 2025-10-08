package com.tencent.skyline;

import io.flutter.embedding.engine.FlutterJNI;
import io.flutter.embedding.engine.TaskRunnerJNI;
import kotlin.Metadata;
import kotlin.jvm.internal.o;

@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0002\u0010\u0006R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n\u00a8\u0006\u000b"}, d2 = {"Lcom/tencent/skyline/FlutterJNIAddon;", "", "flutterJNI", "Lio/flutter/embedding/engine/FlutterJNI;", "taskRunnerJNI", "Lio/flutter/embedding/engine/TaskRunnerJNI;", "(Lio/flutter/embedding/engine/FlutterJNI;Lio/flutter/embedding/engine/TaskRunnerJNI;)V", "getFlutterJNI", "()Lio/flutter/embedding/engine/FlutterJNI;", "getTaskRunnerJNI", "()Lio/flutter/embedding/engine/TaskRunnerJNI;", "skyline_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes12.dex */
public final class FlutterJNIAddon {
    private final FlutterJNI flutterJNI;
    private final TaskRunnerJNI taskRunnerJNI;

    public FlutterJNIAddon(FlutterJNI flutterJNI, TaskRunnerJNI taskRunnerJNI) {
        o.g(flutterJNI, "flutterJNI");
        o.g(taskRunnerJNI, "taskRunnerJNI");
        this.flutterJNI = flutterJNI;
        this.taskRunnerJNI = taskRunnerJNI;
    }

    public final FlutterJNI getFlutterJNI() {
        return this.flutterJNI;
    }

    public final TaskRunnerJNI getTaskRunnerJNI() {
        return this.taskRunnerJNI;
    }
}
