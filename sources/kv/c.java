package kv;

import com.tencent.mm.sdk.platformtools.m2;
import cv.w0;
import di5.p;
import java.util.HashMap;
import kotlin.jvm.internal.q;
import oh5.f0;

/* loaded from: classes8.dex */
public final class c extends q implements p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ e f294179d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ HashMap f294180e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f294181f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(e eVar, HashMap map, String str) {
        super(2);
        this.f294179d = eVar;
        this.f294180e = map;
        this.f294181f = str;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        String str = (String) obj;
        String str2 = (String) obj2;
        boolean z16 = false;
        if (str != null) {
            if (str.length() > 0) {
                z16 = true;
            }
        }
        e eVar = this.f294179d;
        HashMap map = this.f294180e;
        if (z16) {
            eVar.r().invoke(eVar.l(map));
        } else {
            m2.j("MBJsApiGetBrandServiceInfo", "bobkw getBrandServiceInfo sessionId=" + this.f294181f + ", path=" + str2, null);
            map.put("jumpPaths", str2);
            map.put("jumpPathDepth", String.valueOf(w0.f206354l));
            eVar.r().invoke(eVar.l(map));
        }
        return f0.f319900a;
    }
}
