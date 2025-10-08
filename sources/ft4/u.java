package ft4;

import android.content.Context;
import androidx.lifecycle.c1;
import androidx.lifecycle.f1;
import java.lang.reflect.InvocationTargetException;

/* loaded from: classes7.dex */
public final class u implements f1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ a f233594a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Context f233595b;

    public u(a aVar, Context context) {
        this.f233594a = aVar;
        this.f233595b = context;
    }

    @Override // androidx.lifecycle.f1
    public c1 a(Class eventClass) throws IllegalAccessException, InstantiationException, IllegalArgumentException, InvocationTargetException {
        kotlin.jvm.internal.o.g(eventClass, "eventClass");
        Object objNewInstance = eventClass.getConstructors()[0].newInstance(this.f233594a, this.f233595b);
        kotlin.jvm.internal.o.e(objNewInstance, "null cannot be cast to non-null type T of com.tencent.mm.sdk.statecenter.UIStateCenterProvider.getUIStateCenter.<no name provided>.create");
        return (c1) objNewInstance;
    }
}
