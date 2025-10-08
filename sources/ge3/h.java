package ge3;

import android.content.Context;
import android.util.Pair;
import android.view.MenuItem;
import android.view.View;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.plugin.patmsg.ui.AvatarPatTipImageView;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.ui.widget.dialog.b4;
import com.tencent.mm.ui.widget.dialog.c4;
import tw4.t4;

/* loaded from: classes7.dex */
public class h implements t4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Pair f237784d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f237785e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ j f237786f;

    public h(j jVar, Pair pair, String str) {
        this.f237786f = jVar;
        this.f237784d = pair;
        this.f237785e = str;
    }

    @Override // tw4.t4
    public void onMMMenuItemSelected(MenuItem menuItem, int i16) {
        if (menuItem.getItemId() == 547) {
            ((ce3.l) ((de3.j) n0.c(de3.j.class))).ga(this.f237784d, 2, this.f237785e);
            j jVar = this.f237786f;
            Context context = ((View) jVar.f237791a).getContext();
            int i17 = c4.f198366n;
            b4 b4Var = new b4(context);
            b4Var.f198353c = a3.f181960a.getString(R.string.bre);
            b4Var.b(R.raw.check_mark_regular);
            b4Var.c();
            de3.m mVar = jVar.f237792b;
            if (mVar != null) {
                ((AvatarPatTipImageView) mVar).f144093i.dismiss();
            }
            jVar.a();
            jVar.b();
        }
    }
}
