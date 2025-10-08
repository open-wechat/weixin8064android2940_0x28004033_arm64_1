package com.tencent.mm.pluginsdk.ui.span;

import android.content.Context;
import android.content.Intent;
import android.provider.ContactsContract;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.d3;
import nt0.w1;
import tw4.g4;
import tw4.o4;

/* loaded from: classes.dex */
public class o0 implements o4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Context f180801d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f180802e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f180803f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ d3 f180804g;

    public o0(Context context, boolean z16, String str, d3 d3Var) {
        this.f180801d = context;
        this.f180802e = z16;
        this.f180803f = str;
        this.f180804g = d3Var;
    }

    @Override // tw4.o4
    public void onCreateMMMenu(g4 g4Var) {
        Context context = this.f180801d;
        g4Var.f(1, context.getString(R.string.b56));
        if (s0.b() || x8.I0(a3.f181960a, new Intent("android.intent.action.PICK", ContactsContract.Contacts.CONTENT_URI), false, false)) {
            if (this.f180802e) {
                g4Var.f(2, context.getString(R.string.b57));
            }
            String str = this.f180803f;
            if ((x8.K0(str) || w1.K(str) || d3.d4(str)) ? false : true) {
                String strL2 = this.f180804g.l2();
                if (!x8.K0(strL2) && !str.equals("filehelper")) {
                    g4Var.f(3, context.getString(R.string.f46848b51, strL2));
                }
            }
            g4Var.f(4, context.getString(R.string.f46849b52));
            g4Var.f(5, context.getString(R.string.f46847b50));
        }
    }
}
