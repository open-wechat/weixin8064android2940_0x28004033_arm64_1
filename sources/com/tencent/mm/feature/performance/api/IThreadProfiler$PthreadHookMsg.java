package com.tencent.mm.feature.performance.api;

import c70.m3;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import java.util.List;
import kotlin.Metadata;
import va.b;

@Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0010\b\u0007\u0018\u0000 \u000f2\u00020\u0001:\u0003\u0010\u0011\u0012B\u0007\u00a2\u0006\u0004\b\r\u0010\u000eR*\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e\u00a2\u0006\u0012\n\u0004\b\u0004\u0010\u0005\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR*\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e\u00a2\u0006\u0012\n\u0004\b\n\u0010\u0005\u001a\u0004\b\u000b\u0010\u0007\"\u0004\b\f\u0010\t\u00a8\u0006\u0013"}, d2 = {"com/tencent/mm/feature/performance/api/IThreadProfiler$PthreadHookMsg", "", "", "Lcom/tencent/mm/feature/performance/api/IThreadProfiler$PthreadHookMsg$PthreadMsg;", "notExited", "Ljava/util/List;", "getNotExited", "()Ljava/util/List;", "setNotExited", "(Ljava/util/List;)V", "notReleased", "getNotReleased", "setNotReleased", "<init>", "()V", "Companion", "c70/m3", "PthreadMsg", "ThreadMsg", "plugin-report_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes11.dex */
public final class IThreadProfiler$PthreadHookMsg {
    public static final m3 Companion = new m3(null);

    @b("PthreadHook_not_exited")
    private List<PthreadMsg> notExited;

    @b("PthreadHook_not_released")
    private List<PthreadMsg> notReleased;

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u000e\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u0005\u00a2\u0006\u0002\u0010\u0002R \u0010\u0003\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR \u0010\t\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u0006\"\u0004\b\u000b\u0010\bR \u0010\f\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u0006\"\u0004\b\u000e\u0010\bR \u0010\u000f\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0006\"\u0004\b\u0011\u0010\bR&\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u00138\u0006@\u0006X\u0087\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018\u00a8\u0006\u0019"}, d2 = {"Lcom/tencent/mm/feature/performance/api/IThreadProfiler$PthreadHookMsg$PthreadMsg;", "", "()V", "count", "", "getCount", "()Ljava/lang/String;", "setCount", "(Ljava/lang/String;)V", "hash", "getHash", "setHash", "java", "getJava", "setJava", "native", "getNative", "setNative", "threads", "", "Lcom/tencent/mm/feature/performance/api/IThreadProfiler$PthreadHookMsg$ThreadMsg;", "getThreads", "()Ljava/util/List;", "setThreads", "(Ljava/util/List;)V", "plugin-report_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class PthreadMsg {

        @b("count")
        private String count;

        @b("hash")
        private String hash;

        @b("java")
        private String java;

        @b("native")
        private String native;

        @b("threads")
        private List<ThreadMsg> threads;

        public final String getCount() {
            return this.count;
        }

        public final String getHash() {
            return this.hash;
        }

        public final String getJava() {
            return this.java;
        }

        public final String getNative() {
            return this.native;
        }

        public final List<ThreadMsg> getThreads() {
            return this.threads;
        }

        public final void setCount(String str) {
            this.count = str;
        }

        public final void setHash(String str) {
            this.hash = str;
        }

        public final void setJava(String str) {
            this.java = str;
        }

        public final void setNative(String str) {
            this.native = str;
        }

        public final void setThreads(List<ThreadMsg> list) {
            this.threads = list;
        }
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001B\u0005\u00a2\u0006\u0002\u0010\u0002R \u0010\u0003\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR \u0010\t\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u0006\"\u0004\b\u000b\u0010\b\u00a8\u0006\f"}, d2 = {"Lcom/tencent/mm/feature/performance/api/IThreadProfiler$PthreadHookMsg$ThreadMsg;", "", "()V", TPReportKeys.PlayerStep.PLAYER_TRACK_NAME, "", "getName", "()Ljava/lang/String;", "setName", "(Ljava/lang/String;)V", "tid", "getTid", "setTid", "plugin-report_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class ThreadMsg {

        @b(TPReportKeys.PlayerStep.PLAYER_TRACK_NAME)
        private String name;

        @b("tid")
        private String tid;

        public final String getName() {
            return this.name;
        }

        public final String getTid() {
            return this.tid;
        }

        public final void setName(String str) {
            this.name = str;
        }

        public final void setTid(String str) {
            this.tid = str;
        }
    }

    public final List<PthreadMsg> getNotExited() {
        return this.notExited;
    }

    public final List<PthreadMsg> getNotReleased() {
        return this.notReleased;
    }

    public final void setNotExited(List<PthreadMsg> list) {
        this.notExited = list;
    }

    public final void setNotReleased(List<PthreadMsg> list) {
        this.notReleased = list;
    }
}
