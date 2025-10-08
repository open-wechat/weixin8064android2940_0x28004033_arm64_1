package mh0;

import com.tencent.mm.network.u2;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.r4;
import com.tencent.mmkv.MMKV;
import java.util.HashMap;
import kotlin.jvm.internal.o;
import rg0.b0;
import rg0.j1;

/* loaded from: classes11.dex */
public final class c {

    /* renamed from: a, reason: collision with root package name */
    public final String f304925a;

    /* renamed from: b, reason: collision with root package name */
    public final String f304926b;

    /* renamed from: c, reason: collision with root package name */
    public volatile r4 f304927c;

    public c(String suffix) {
        o.g(suffix, "suffix");
        this.f304925a = suffix;
        this.f304926b = "LightPushKV.InnerKV";
    }

    public final r4 a() {
        int iH;
        if (this.f304927c == null) {
            if (a3.q()) {
                iH = j1.b().h();
            } else if (a3.s()) {
                iH = u2.c().f67861n.f67779n;
            } else {
                m2.s(this.f304926b, "Should call this in main process or push process.", null);
                iH = 0;
            }
            synchronized (this) {
                if (this.f304927c == null && iH != 0) {
                    HashMap map = b0.f345453t;
                    String str = b0.i(iH) + "/mmkv_private/";
                    m2.j(this.f304926b, "mmkvPrivatePath " + str, null);
                    String str2 = "LightPushMMKV_" + this.f304925a;
                    this.f304927c = new r4(str2, str, 2, MMKV.mmkvWithID(str2, 2, null, str));
                }
            }
        }
        if (this.f304927c == null) {
            m2.s(this.f304926b, "_Kv of '" + this.f304925a + "' is null", null);
        }
        return this.f304927c;
    }
}
