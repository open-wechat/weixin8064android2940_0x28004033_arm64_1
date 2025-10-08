package vj4;

import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.r4;
import com.tencent.mmkv.MMKV;
import java.util.HashMap;
import rg0.b0;
import rg0.j1;

/* loaded from: classes6.dex */
public final class b extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public static final b f383486d = new b();

    public b() {
        super(0);
    }

    @Override // di5.a
    public Object invoke() {
        int iH = a3.q() ? j1.a() ? j1.b().h() : 0 : rg0.m.i();
        HashMap map = b0.f345453t;
        String str = b0.i(iH) + "/mmkv_private/";
        return new r4("webview_keyword_audit_key", str, 2, MMKV.mmkvWithID("webview_keyword_audit_key", 2, null, str));
    }
}
