package gu;

import com.tencent.mm.storage.o7;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes7.dex */
public final class c implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ o7 f255878d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ArrayList f255879e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.h0 f255880f;

    public c(o7 o7Var, ArrayList arrayList, kotlin.jvm.internal.h0 h0Var) {
        this.f255878d = o7Var;
        this.f255879e = arrayList;
        this.f255880f = h0Var;
    }

    @Override // java.lang.Runnable
    public final void run() throws IllegalAccessException, IOException, IllegalArgumentException, InvocationTargetException {
        k kVar = k.f255954a;
        ((com.tencent.mm.storage.q3) this.f255878d).S((String[]) ph5.n0.r0(this.f255879e, k.a(kVar, (List) this.f255880f.f292782d)).toArray(new String[0]), "service_officialaccounts", true, true);
        kVar.d().putBoolean("key_mmkv_had_enable_brand_service_entry_2", true);
    }
}
