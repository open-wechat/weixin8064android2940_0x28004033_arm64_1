package rj2;

import android.content.Context;
import android.content.Intent;
import android.view.MenuItem;
import bv4.n0;
import com.tencent.mm.plugin.finder.assist.j0;
import tw4.t4;

/* loaded from: classes2.dex */
public final class k implements t4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Intent f346581d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f346582e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f346583f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ String f346584g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ Context f346585h;

    public k(Intent intent, int i16, String str, String str2, Context context) {
        this.f346581d = intent;
        this.f346582e = i16;
        this.f346583f = str;
        this.f346584g = str2;
        this.f346585h = context;
    }

    @Override // tw4.t4
    public final void onMMMenuItemSelected(MenuItem menuItem, int i16) {
        Intent intent = this.f346581d;
        if (intent == null) {
            intent = new Intent();
        }
        int itemId = menuItem.getItemId();
        if (itemId == 1) {
            intent.putExtra("key_finder_post_router", 2);
        } else if (itemId == 2) {
            intent.putExtra("key_finder_post_router", 3);
        }
        intent.putExtra("key_finder_post_from", this.f346582e);
        intent.putExtra("key_finder_post_id", this.f346583f);
        intent.putExtra("KEY_FINDER_USERNAME_SELF", this.f346584g);
        ((j0) n0.c(j0.class)).ae(this.f346585h, intent);
    }
}
