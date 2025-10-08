package jz4;

import android.content.Context;
import android.view.MenuItem;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.widget.dialog.i1;
import java.util.LinkedList;
import tw4.t4;

/* loaded from: classes.dex */
public class i implements t4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ i1 f285224d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Context f285225e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ j f285226f;

    public i(j jVar, i1 i1Var, Context context) {
        this.f285226f = jVar;
        this.f285224d = i1Var;
        this.f285225e = context;
    }

    @Override // tw4.t4
    public void onMMMenuItemSelected(MenuItem menuItem, int i16) {
        this.f285224d.t();
        int itemId = menuItem.getItemId();
        j jVar = this.f285226f;
        if (itemId == 100) {
            n nVar = jVar.f285236q;
            String str = jVar.f285230h;
            nVar.getClass();
            LinkedList linkedList = new LinkedList();
            linkedList.add(str);
            nVar.d(-1L, linkedList, 0);
            return;
        }
        if (itemId != 101) {
            return;
        }
        n nVar2 = jVar.f285236q;
        String str2 = jVar.f285231i;
        String str3 = jVar.f285229g;
        String str4 = jVar.f285232m;
        nVar2.getClass();
        Context context = this.f285225e;
        i1 i1Var = new i1(context, 1, true);
        i1Var.q(x8.z1(context.getString(R.string.ayd, str3), new Object[0]), 17, is4.a.b(context, 14));
        i1Var.f198461i = new k(nVar2, context);
        i1Var.f198469q = new m(nVar2, str2, str4, context, i1Var);
        i1Var.u();
    }
}
