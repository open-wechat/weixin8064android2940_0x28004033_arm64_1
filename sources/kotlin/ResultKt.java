package kotlin;

import androidx.exifinterface.media.ExifInterface;
import di5.a;
import di5.l;
import kotlin.Result;
import kotlin.jvm.internal.o;

@Metadata(d1 = {"\u0000(\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0012\u001a\u0010\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0001\u001a\u0017\u0010\u0006\u001a\u00020\u0005*\u0006\u0012\u0002\b\u00030\u0004H\u0001\u00a2\u0006\u0004\b\u0006\u0010\u0007\u001a-\u0010\u000b\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004\"\u0004\b\u0000\u0010\b2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00028\u00000\tH\u0087\b\u00f8\u0001\u0000\u00a2\u0006\u0004\b\u000b\u0010\f\u001a=\u0010\u000b\u001a\b\u0012\u0004\u0012\u00028\u00010\u0004\"\u0004\b\u0000\u0010\r\"\u0004\b\u0001\u0010\b*\u00028\u00002\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u000eH\u0087\b\u00f8\u0001\u0000\u00a2\u0006\u0004\b\u000b\u0010\u000f\u001a \u0010\u0010\u001a\u00028\u0000\"\u0004\b\u0000\u0010\r*\b\u0012\u0004\u0012\u00028\u00000\u0004H\u0087\b\u00a2\u0006\u0004\b\u0010\u0010\u0011\u001aN\u0010\u0013\u001a\u00028\u0000\"\u0004\b\u0000\u0010\b\"\b\b\u0001\u0010\r*\u00028\u0000*\b\u0012\u0004\u0012\u00028\u00010\u00042\u0012\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00028\u00000\u000eH\u0087\b\u00f8\u0001\u0000\u0082\u0002\n\n\b\b\u0001\u0012\u0002\u0010\u0001 \u0000\u00a2\u0006\u0004\b\u0013\u0010\u000f\u001a2\u0010\u0015\u001a\u00028\u0000\"\u0004\b\u0000\u0010\b\"\b\b\u0001\u0010\r*\u00028\u0000*\b\u0012\u0004\u0012\u00028\u00010\u00042\u0006\u0010\u0014\u001a\u00028\u0000H\u0087\b\u00a2\u0006\u0004\b\u0015\u0010\u0016\u001ah\u0010\u0018\u001a\u00028\u0000\"\u0004\b\u0000\u0010\b\"\u0004\b\u0001\u0010\r*\b\u0012\u0004\u0012\u00028\u00010\u00042\u0012\u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u00000\u000e2\u0012\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00028\u00000\u000eH\u0087\b\u00f8\u0001\u0000\u0082\u0002\u0014\n\b\b\u0001\u0012\u0002\u0010\u0001 \u0000\n\b\b\u0001\u0012\u0002\u0010\u0002 \u0000\u00a2\u0006\u0004\b\u0018\u0010\u0019\u001aP\u0010\u001b\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004\"\u0004\b\u0000\u0010\b\"\u0004\b\u0001\u0010\r*\b\u0012\u0004\u0012\u00028\u00010\u00042\u0012\u0010\u001a\u001a\u000e\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u00000\u000eH\u0087\b\u00f8\u0001\u0000\u0082\u0002\n\n\b\b\u0001\u0012\u0002\u0010\u0001 \u0000\u00a2\u0006\u0004\b\u001b\u0010\u000f\u001aC\u0010\u001c\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004\"\u0004\b\u0000\u0010\b\"\u0004\b\u0001\u0010\r*\b\u0012\u0004\u0012\u00028\u00010\u00042\u0012\u0010\u001a\u001a\u000e\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u00000\u000eH\u0087\b\u00f8\u0001\u0000\u00a2\u0006\u0004\b\u001c\u0010\u000f\u001aT\u0010\u001d\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004\"\u0004\b\u0000\u0010\b\"\b\b\u0001\u0010\r*\u00028\u0000*\b\u0012\u0004\u0012\u00028\u00010\u00042\u0012\u0010\u001a\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00028\u00000\u000eH\u0087\b\u00f8\u0001\u0000\u0082\u0002\n\n\b\b\u0001\u0012\u0002\u0010\u0001 \u0000\u00a2\u0006\u0004\b\u001d\u0010\u000f\u001aG\u0010\u001e\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004\"\u0004\b\u0000\u0010\b\"\b\b\u0001\u0010\r*\u00028\u0000*\b\u0012\u0004\u0012\u00028\u00010\u00042\u0012\u0010\u001a\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00028\u00000\u000eH\u0087\b\u00f8\u0001\u0000\u00a2\u0006\u0004\b\u001e\u0010\u000f\u001aJ\u0010\u0012\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004\"\u0004\b\u0000\u0010\r*\b\u0012\u0004\u0012\u00028\u00000\u00042\u0012\u0010\u001f\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00050\u000eH\u0087\b\u00f8\u0001\u0000\u0082\u0002\n\n\b\b\u0001\u0012\u0002\u0010\u0001 \u0000\u00a2\u0006\u0004\b\u0012\u0010\u000f\u001aJ\u0010\u0017\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004\"\u0004\b\u0000\u0010\r*\b\u0012\u0004\u0012\u00028\u00000\u00042\u0012\u0010\u001f\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00050\u000eH\u0087\b\u00f8\u0001\u0000\u0082\u0002\n\n\b\b\u0001\u0012\u0002\u0010\u0001 \u0000\u00a2\u0006\u0004\b\u0017\u0010\u000f\u0082\u0002\u0007\n\u0005\b\u009920\u0001\u00a8\u0006 "}, d2 = {"", "exception", "", "createFailure", "Lkotlin/Result;", "Loh5/f0;", "throwOnFailure", "(Ljava/lang/Object;)V", "R", "Lkotlin/Function0;", "block", "runCatching", "(Ldi5/a;)Ljava/lang/Object;", ExifInterface.GPS_DIRECTION_TRUE, "Lkotlin/Function1;", "(Ljava/lang/Object;Ldi5/l;)Ljava/lang/Object;", "getOrThrow", "(Ljava/lang/Object;)Ljava/lang/Object;", "onFailure", "getOrElse", "defaultValue", "getOrDefault", "(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;", "onSuccess", "fold", "(Ljava/lang/Object;Ldi5/l;Ldi5/l;)Ljava/lang/Object;", "transform", "map", "mapCatching", "recover", "recoverCatching", "action", "kotlin-stdlib"}, k = 2, mv = {1, 9, 0})
/* loaded from: classes.dex */
public final class ResultKt {
    public static final Object createFailure(Throwable exception) {
        o.g(exception, "exception");
        return new Result.Failure(exception);
    }

    private static final <R, T> R fold(Object obj, l onSuccess, l onFailure) {
        o.g(onSuccess, "onSuccess");
        o.g(onFailure, "onFailure");
        Throwable thM314exceptionOrNullimpl = Result.m314exceptionOrNullimpl(obj);
        return thM314exceptionOrNullimpl == null ? (R) onSuccess.invoke(obj) : (R) onFailure.invoke(thM314exceptionOrNullimpl);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static final <R, T extends R> R getOrDefault(Object obj, R r16) {
        return Result.m317isFailureimpl(obj) ? r16 : obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static final <R, T extends R> R getOrElse(Object obj, l onFailure) {
        o.g(onFailure, "onFailure");
        Throwable thM314exceptionOrNullimpl = Result.m314exceptionOrNullimpl(obj);
        return thM314exceptionOrNullimpl == null ? obj : (R) onFailure.invoke(thM314exceptionOrNullimpl);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static final <T> T getOrThrow(Object obj) {
        throwOnFailure(obj);
        return obj;
    }

    private static final <R, T> Object map(Object obj, l transform) {
        o.g(transform, "transform");
        return Result.m318isSuccessimpl(obj) ? Result.m311constructorimpl(transform.invoke(obj)) : Result.m311constructorimpl(obj);
    }

    private static final <R, T> Object mapCatching(Object obj, l transform) {
        o.g(transform, "transform");
        if (!Result.m318isSuccessimpl(obj)) {
            return Result.m311constructorimpl(obj);
        }
        try {
            return Result.m311constructorimpl(transform.invoke(obj));
        } catch (Throwable th6) {
            Result.Companion companion = Result.INSTANCE;
            return Result.m311constructorimpl(createFailure(th6));
        }
    }

    private static final <T> Object onFailure(Object obj, l action) {
        o.g(action, "action");
        Throwable thM314exceptionOrNullimpl = Result.m314exceptionOrNullimpl(obj);
        if (thM314exceptionOrNullimpl != null) {
            action.invoke(thM314exceptionOrNullimpl);
        }
        return obj;
    }

    private static final <T> Object onSuccess(Object obj, l action) {
        o.g(action, "action");
        if (Result.m318isSuccessimpl(obj)) {
            action.invoke(obj);
        }
        return obj;
    }

    private static final <R, T extends R> Object recover(Object obj, l transform) {
        o.g(transform, "transform");
        Throwable thM314exceptionOrNullimpl = Result.m314exceptionOrNullimpl(obj);
        return thM314exceptionOrNullimpl == null ? obj : Result.m311constructorimpl(transform.invoke(thM314exceptionOrNullimpl));
    }

    private static final <R, T extends R> Object recoverCatching(Object obj, l transform) {
        o.g(transform, "transform");
        Throwable thM314exceptionOrNullimpl = Result.m314exceptionOrNullimpl(obj);
        if (thM314exceptionOrNullimpl == null) {
            return obj;
        }
        try {
            return Result.m311constructorimpl(transform.invoke(thM314exceptionOrNullimpl));
        } catch (Throwable th6) {
            Result.Companion companion = Result.INSTANCE;
            return Result.m311constructorimpl(createFailure(th6));
        }
    }

    private static final <R> Object runCatching(a block) {
        o.g(block, "block");
        try {
            Result.Companion companion = Result.INSTANCE;
            return Result.m311constructorimpl(block.invoke());
        } catch (Throwable th6) {
            Result.Companion companion2 = Result.INSTANCE;
            return Result.m311constructorimpl(createFailure(th6));
        }
    }

    public static final void throwOnFailure(Object obj) {
        if (obj instanceof Result.Failure) {
            throw ((Result.Failure) obj).exception;
        }
    }

    private static final <T, R> Object runCatching(T t16, l block) {
        o.g(block, "block");
        try {
            Result.Companion companion = Result.INSTANCE;
            return Result.m311constructorimpl(block.invoke(t16));
        } catch (Throwable th6) {
            Result.Companion companion2 = Result.INSTANCE;
            return Result.m311constructorimpl(createFailure(th6));
        }
    }
}
