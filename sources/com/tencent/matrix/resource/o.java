package com.tencent.matrix.resource;

import com.tencent.matrix.resource.MemoryUtil;

/* loaded from: classes6.dex */
public final class o extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ MemoryUtil.TaskResult f34376d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o(MemoryUtil.TaskResult taskResult) {
        super(0);
        this.f34376d = taskResult;
    }

    @Override // di5.a
    public Object invoke() {
        MemoryUtil.TaskResult taskResult = this.f34376d;
        if (taskResult.getSuccess()) {
            return null;
        }
        int i16 = taskResult.type;
        return i16 != -1 ? i16 != 0 ? i16 != 1 ? new MemoryUtil.UnknownAnalyzeException(taskResult.type, taskResult.code, taskResult.getState(), taskResult.getError()) : new MemoryUtil.TerminateException(taskResult.code, taskResult.getState(), taskResult.getError()) : new MemoryUtil.UnexpectedExitException(taskResult.code, taskResult.getState(), taskResult.getError()) : new MemoryUtil.WaitException(taskResult.code);
    }
}
