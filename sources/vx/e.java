package vx;

import android.content.Intent;
import com.tencent.pigeon.ecs.EcsAddressStruct;
import di5.l;
import kotlin.Result;

/* loaded from: classes10.dex */
public final class e implements bz.d {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ l f387054a;

    public e(l lVar) {
        this.f387054a = lVar;
    }

    @Override // bz.d
    public boolean a(int i16, int i17, Intent intent) {
        if (i16 != 4359) {
            return false;
        }
        this.f387054a.invoke(Result.m310boximpl(Result.m311constructorimpl(i17 == -1 ? f.a(f.f387055a, intent) : new EcsAddressStruct(null, null, null, null, null, null, null, null, null, null, null, 2047, null))));
        return true;
    }
}
