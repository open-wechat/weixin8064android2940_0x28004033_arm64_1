package kv2;

import android.content.Context;
import android.view.MenuItem;
import com.tencent.mm.plugin.game.luggage.page.x0;
import java.util.HashMap;
import java.util.Iterator;
import wq4.y94;

/* loaded from: classes6.dex */
public class e implements lk4.f {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ f f294262a;

    public e(f fVar) {
        this.f294262a = fVar;
    }

    @Override // lk4.f
    public void a(MenuItem menuItem) {
        y94 y94Var;
        f fVar = this.f294262a;
        x0 x0Var = fVar.f294263a;
        Context context = x0Var.f443406d;
        c cVar = fVar.f294264b;
        a aVar = (a) ((HashMap) cVar.f294260b).get(Integer.valueOf(menuItem.getItemId()));
        Iterator it = cVar.f294259a.iterator();
        while (true) {
            if (!it.hasNext()) {
                y94Var = null;
                break;
            }
            y94Var = (y94) it.next();
            if (y94Var != null && y94Var.f415014g == menuItem.getItemId()) {
                break;
            }
        }
        if (aVar != null && y94Var != null) {
            aVar.b(context, x0Var, y94Var);
        }
        fVar.f294265c.b();
    }
}
