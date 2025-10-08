package jz4;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.widget.dialog.i1;
import java.lang.ref.WeakReference;
import java.util.Map;
import p53.j1;
import xp4.l3;

/* loaded from: classes.dex */
public class j extends p53.a {

    /* renamed from: e */
    public final /* synthetic */ WeakReference f285227e;

    /* renamed from: f */
    public final /* synthetic */ String f285228f;

    /* renamed from: g */
    public final /* synthetic */ String f285229g;

    /* renamed from: h */
    public final /* synthetic */ String f285230h;

    /* renamed from: i */
    public final /* synthetic */ String f285231i;

    /* renamed from: m */
    public final /* synthetic */ String f285232m;

    /* renamed from: n */
    public final /* synthetic */ Map f285233n;

    /* renamed from: o */
    public final /* synthetic */ Bundle f285234o;

    /* renamed from: p */
    public final /* synthetic */ WeakReference f285235p;

    /* renamed from: q */
    public final /* synthetic */ n f285236q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(n nVar, int i16, l3 l3Var, WeakReference weakReference, String str, String str2, String str3, String str4, String str5, Map map, Bundle bundle, WeakReference weakReference2) {
        super(i16, l3Var);
        this.f285236q = nVar;
        this.f285227e = weakReference;
        this.f285228f = str;
        this.f285229g = str2;
        this.f285230h = str3;
        this.f285231i = str4;
        this.f285232m = str5;
        this.f285233n = map;
        this.f285234o = bundle;
        this.f285235p = weakReference2;
    }

    @Override // p53.a
    public void a(View view) {
        Context context = (Context) this.f285227e.get();
        if (context == null) {
            return;
        }
        i1 i1Var = new i1(context, 1, true);
        i1Var.q(x8.z1(context.getString(R.string.ayh), this.f285228f, this.f285229g), 17, is4.a.b(context, 14));
        i1Var.f198461i = new h(this, context);
        i1Var.f198469q = new i(this, i1Var, context);
        i1Var.u();
        j1 j1Var = (j1) n0.c(j1.class);
        this.f285236q.getClass();
        ((a63.e) j1Var).ga("link_revoke_unbindapp", this.f285233n, this.f285234o, this.f285227e, this.f285235p);
    }
}
