package kv2;

import android.content.Context;
import com.tencent.mm.plugin.game.luggage.page.x0;
import java.util.HashMap;
import tw4.g4;
import wq4.y94;

/* loaded from: classes6.dex */
public class d implements lk4.e {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ f f294261a;

    public d(f fVar) {
        this.f294261a = fVar;
    }

    @Override // lk4.e
    public void onCreateMMMenu(g4 g4Var) {
        f fVar = this.f294261a;
        x0 x0Var = fVar.f294263a;
        Context context = x0Var.f443406d;
        c cVar = fVar.f294264b;
        for (y94 y94Var : cVar.f294259a) {
            if (y94Var == null) {
                g4Var.f(-1, "");
            } else {
                a aVar = (a) ((HashMap) cVar.f294260b).get(Integer.valueOf(y94Var.f415014g));
                if (aVar != null) {
                    aVar.a(context, x0Var, g4Var, y94Var);
                }
            }
        }
    }
}
