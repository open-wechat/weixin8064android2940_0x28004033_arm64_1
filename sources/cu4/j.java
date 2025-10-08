package cu4;

import com.tencent.mm.sdk.platformtools.r4;

/* loaded from: classes3.dex */
public final class j extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public static final j f206159d = new j();

    public j() {
        super(0);
    }

    @Override // di5.a
    public Object invoke() {
        return Long.valueOf(r4.H("connectivity_compat").getLong("wifi_scan_result_update_timestamp", 0L));
    }
}
