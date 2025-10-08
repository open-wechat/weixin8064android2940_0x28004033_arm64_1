package com.tencent.threadpool.coroutines.hook;

import java.lang.reflect.Field;
import ki5.v;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.p1;
import oh5.g;
import oh5.n;
import sd5.b;
import sd5.c;
import sd5.d;

@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u00c6\u0002\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\u0003\u001a\u00020\u0002H\u0007\u00a8\u0006\u0006"}, d2 = {"Lcom/tencent/threadpool/coroutines/hook/CoroutineDispatchersHookInitializer;", "", "Loh5/f0;", "setup", "<init>", "()V", "threadpool-coroutines_release"}, k = 1, mv = {1, 4, 0})
/* loaded from: classes8.dex */
public final class CoroutineDispatchersHookInitializer {
    public static final CoroutineDispatchersHookInitializer INSTANCE = new CoroutineDispatchersHookInitializer();

    private CoroutineDispatchersHookInitializer() {
    }

    public static final void setup() throws IllegalAccessException, IllegalArgumentException {
        if (c.f354956a == null) {
            o0 o0Var = p1.f293216c;
            if (!o.b(o0Var, d.f354959f)) {
                c.f354956a = o0Var;
            }
        }
        g gVar = td5.d.f363789c;
        v[] vVarArr = td5.d.f363787a;
        v vVar = vVarArr[1];
        Field field = (Field) ((n) gVar).getValue();
        if (field != null) {
            field.set(null, b.f354955f);
        }
        g gVar2 = td5.d.f363790d;
        v vVar2 = vVarArr[2];
        Field field2 = (Field) ((n) gVar2).getValue();
        if (field2 != null) {
            field2.set(null, d.f354959f);
        }
    }
}
