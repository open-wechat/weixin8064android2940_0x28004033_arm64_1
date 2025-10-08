package com.tencent.matrix.battery.accumulate.persist;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import ki5.d;
import kotlin.Metadata;
import oa.b;
import tg.q;

@Target({ElementType.FIELD})
@Retention(RetentionPolicy.RUNTIME)
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u001b\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\b\u0087\u0002\u0018\u0000 \u000b2\u00020\u0001:\u0005\f\r\u000e\u000f\u0010B\u001c\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\n\u0010\t\u001a\u0006\u0012\u0002\b\u00030\bR\u0011\u0010\u0003\u001a\u00020\u00028\u0006\u00a2\u0006\u0006\u001a\u0004\b\u0003\u0010\u0004R\u0011\u0010\u0006\u001a\u00020\u00058\u0006\u00a2\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007R\u0015\u0010\t\u001a\u0006\u0012\u0002\b\u00030\b8\u0006\u00a2\u0006\u0006\u001a\u0004\b\t\u0010\n\u00a8\u0006\u0011"}, d2 = {"Lcom/tencent/matrix/battery/accumulate/persist/FlattProperty;", "", "", b.INDEX, "()I", "", "workProc", "()Ljava/lang/String;", "Lki5/d;", "type", "()Ljava/lang/Class;", "Companion", "tg/q", "FlattType", "TypedList", "TypedMap", "TypedPair", "plugin-report_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes11.dex */
public @interface FlattProperty {
    public static final q Companion = q.f364314a;
    public static final String PROC_ALL = "all";
    public static final String PROC_MM = "main";
    public static final String PROC_PUSH = "push";

    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\bg\u0018\u00002\u00020\u0001\u00a8\u0006\u0002\u00c0\u0006\u0003"}, d2 = {"Lcom/tencent/matrix/battery/accumulate/persist/FlattProperty$FlattType;", "", "plugin-report_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public interface FlattType {
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b&\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0004\u0010\u0005J\f\u0010\u0003\u001a\u0006\u0012\u0002\b\u00030\u0002H&\u00a8\u0006\u0006"}, d2 = {"Lcom/tencent/matrix/battery/accumulate/persist/FlattProperty$TypedList;", "Lcom/tencent/matrix/battery/accumulate/persist/FlattProperty$FlattType;", "Lki5/d;", "itemType", "<init>", "()V", "plugin-report_release"}, k = 1, mv = {1, 9, 0})
    public static abstract class TypedList implements FlattType {
        public abstract d itemType();
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b&\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0005\u0010\u0006J\f\u0010\u0003\u001a\u0006\u0012\u0002\b\u00030\u0002H&J\f\u0010\u0004\u001a\u0006\u0012\u0002\b\u00030\u0002H&\u00a8\u0006\u0007"}, d2 = {"Lcom/tencent/matrix/battery/accumulate/persist/FlattProperty$TypedMap;", "Lcom/tencent/matrix/battery/accumulate/persist/FlattProperty$FlattType;", "Lki5/d;", "keyType", "valueType", "<init>", "()V", "plugin-report_release"}, k = 1, mv = {1, 9, 0})
    public static abstract class TypedMap implements FlattType {
        public abstract d keyType();

        public abstract d valueType();
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b&\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0005\u0010\u0006J\f\u0010\u0003\u001a\u0006\u0012\u0002\b\u00030\u0002H&J\f\u0010\u0004\u001a\u0006\u0012\u0002\b\u00030\u0002H&\u00a8\u0006\u0007"}, d2 = {"Lcom/tencent/matrix/battery/accumulate/persist/FlattProperty$TypedPair;", "Lcom/tencent/matrix/battery/accumulate/persist/FlattProperty$FlattType;", "Lki5/d;", "firstType", "secondType", "<init>", "()V", "plugin-report_release"}, k = 1, mv = {1, 9, 0})
    public static abstract class TypedPair implements FlattType {
        public abstract d firstType();

        public abstract d secondType();
    }

    int index();

    Class<?> type();

    String workProc();
}
