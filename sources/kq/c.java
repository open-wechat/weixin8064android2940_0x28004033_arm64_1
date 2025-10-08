package kq;

import com.tencent.mm.sdk.platformtools.m2;
import java.util.HashMap;
import java.util.HashSet;
import oh5.f0;

/* loaded from: classes10.dex */
public final class c extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ long f293506d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ a f293507e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(long j16, a aVar) {
        super(0);
        this.f293506d = j16;
        this.f293507e = aVar;
    }

    @Override // di5.a
    public Object invoke() {
        HashMap map = e.f293511b;
        long j16 = this.f293506d;
        HashSet hashSet = (HashSet) map.get(Long.valueOf(j16));
        if (hashSet == null) {
            hashSet = new HashSet();
            map.put(Long.valueOf(j16), hashSet);
        }
        hashSet.add(this.f293507e);
        m2.j("MicroMsg.EmojiCaptureCallbackDispatcher", "registerCallback: " + hashSet.size(), null);
        return f0.f319900a;
    }
}
