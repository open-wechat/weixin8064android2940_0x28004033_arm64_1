package jz4;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import bv4.n0;
import com.tencent.mm.storage.d3;
import java.lang.ref.WeakReference;
import java.util.Map;
import p53.j1;
import xp4.l3;

/* loaded from: classes.dex */
public class d extends p53.a {

    /* renamed from: e */
    public final /* synthetic */ Map f285209e;

    /* renamed from: f */
    public final /* synthetic */ Bundle f285210f;

    /* renamed from: g */
    public final /* synthetic */ WeakReference f285211g;

    /* renamed from: h */
    public final /* synthetic */ WeakReference f285212h;

    /* renamed from: i */
    public final /* synthetic */ String f285213i;

    /* renamed from: m */
    public final /* synthetic */ String f285214m;

    /* renamed from: n */
    public final /* synthetic */ e f285215n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(e eVar, int i16, l3 l3Var, Map map, Bundle bundle, WeakReference weakReference, WeakReference weakReference2, String str, String str2) {
        super(i16, l3Var);
        this.f285215n = eVar;
        this.f285209e = map;
        this.f285210f = bundle;
        this.f285211g = weakReference;
        this.f285212h = weakReference2;
        this.f285213i = str;
        this.f285214m = str2;
    }

    @Override // p53.a
    public void a(View view) {
        j1 j1Var = (j1) n0.c(j1.class);
        this.f285215n.getClass();
        ((a63.e) j1Var).ga("link_profile", this.f285209e, this.f285210f, this.f285211g, this.f285212h);
        WeakReference weakReference = this.f285211g;
        if (weakReference == null || weakReference.get() == null) {
            return;
        }
        Bundle bundle = this.f285210f;
        long j16 = bundle.getLong("msg_id");
        String string = bundle.getString("conv_talker_username", null);
        String string2 = bundle.getString("send_msg_username", null);
        if (d3.E4(string)) {
            e.e(this.f285215n, (Context) weakReference.get(), this.f285213i, string, this.f285214m, j16, string2);
        } else {
            e.e(this.f285215n, (Context) weakReference.get(), this.f285213i, null, this.f285214m, j16, string2);
        }
    }
}
