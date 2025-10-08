package rf4;

import android.os.Bundle;

/* loaded from: classes10.dex */
public class t {

    /* renamed from: a, reason: collision with root package name */
    public final int f345133a;

    /* renamed from: b, reason: collision with root package name */
    public final int f345134b;

    /* renamed from: c, reason: collision with root package name */
    public final String f345135c;

    /* renamed from: d, reason: collision with root package name */
    public final int f345136d;

    /* renamed from: e, reason: collision with root package name */
    public final com.tencent.mm.wallet_core.model.n f345137e;

    public t() {
        this.f345133a = 0;
        this.f345134b = 0;
        this.f345135c = "";
        this.f345136d = 0;
        this.f345137e = new com.tencent.mm.wallet_core.model.n();
    }

    public t(Bundle bundle) {
        this.f345133a = 0;
        this.f345134b = 0;
        this.f345135c = "";
        this.f345136d = 0;
        this.f345137e = new com.tencent.mm.wallet_core.model.n();
        this.f345133a = bundle.getInt("key_is_gen_cert", 0);
        this.f345134b = bundle.getInt("key_is_hint_crt", 0);
        this.f345136d = bundle.getInt("key_is_ignore_cert", 0);
        bundle.getString("key_crt_token", "");
        String string = bundle.getString("key_crt_wording", "");
        this.f345135c = string;
        this.f345137e = new com.tencent.mm.wallet_core.model.n(string);
    }
}
