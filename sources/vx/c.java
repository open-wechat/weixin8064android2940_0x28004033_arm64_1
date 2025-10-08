package vx;

import android.content.Intent;
import com.tencent.pigeon.ecs.EcsAddressStruct;
import di5.l;
import kotlin.Result;

/* loaded from: classes12.dex */
public final class c implements bz.d {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ l f387051a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ EcsAddressStruct f387052b;

    public c(l lVar, EcsAddressStruct ecsAddressStruct) {
        this.f387051a = lVar;
        this.f387052b = ecsAddressStruct;
    }

    @Override // bz.d
    public boolean a(int i16, int i17, Intent intent) {
        if (4361 != i16) {
            return false;
        }
        if (-1 != i17) {
            return true;
        }
        EcsAddressStruct ecsAddressStructA = f.a(f.f387055a, intent);
        Result.Companion companion = Result.INSTANCE;
        this.f387051a.invoke(Result.m310boximpl(Result.m311constructorimpl(new EcsAddressStruct(ecsAddressStructA.getUserName(), ecsAddressStructA.getPostalCode(), ecsAddressStructA.getNationalCode(), ecsAddressStructA.getTelNumber(), ecsAddressStructA.getProvince(), ecsAddressStructA.getCity(), ecsAddressStructA.getCounty(), ecsAddressStructA.getStreet(), ecsAddressStructA.getDetail(), null, this.f387052b.getAddressId(), 512, null))));
        return true;
    }
}
