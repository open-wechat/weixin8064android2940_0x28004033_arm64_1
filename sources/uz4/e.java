package uz4;

import android.content.Context;
import android.view.View;
import com.tencent.mm.ui.widget.dialog.i1;
import java.util.ArrayList;
import java.util.Map;

/* loaded from: classes9.dex */
public final class e implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ f f377197d;

    /* renamed from: e */
    public final /* synthetic */ nx4.c f377198e;

    /* renamed from: f */
    public final /* synthetic */ String f377199f;

    /* renamed from: g */
    public final /* synthetic */ Map f377200g;

    /* renamed from: h */
    public final /* synthetic */ long f377201h;

    /* renamed from: i */
    public final /* synthetic */ long f377202i;

    /* renamed from: m */
    public final /* synthetic */ i f377203m;

    public e(f fVar, nx4.c cVar, String str, Map map, String str2, long j16, long j17, i iVar) {
        this.f377197d = fVar;
        this.f377198e = cVar;
        this.f377199f = str;
        this.f377200g = map;
        this.f377201h = j16;
        this.f377202i = j17;
        this.f377203m = iVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/ui/chatting/viewitems/fnderlivenotifytmpl/FinderLiveGameTeamUpNotifyTmpl$filling$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        i1 i1Var = new i1((Context) this.f377198e.g(), 1, false);
        f fVar = this.f377197d;
        fVar.f377208a = i1Var;
        boolean z16 = f0.f377207g.getBoolean(this.f377199f + "_game_team", false);
        i1 i1Var2 = fVar.f377208a;
        kotlin.jvm.internal.o.d(i1Var2);
        i1Var2.f198461i = new a(z16, fVar, this.f377200g, ".msg.appmsg.extinfo.notifymsg");
        i1 i1Var3 = fVar.f377208a;
        kotlin.jvm.internal.o.d(i1Var3);
        f fVar2 = this.f377197d;
        i1Var3.f198469q = new d(fVar2, this.f377199f, this.f377201h, this.f377198e, this.f377202i, this.f377203m);
        i1 i1Var4 = fVar2.f377208a;
        if (i1Var4 != null) {
            i1Var4.u();
        }
        ie0.a.h(this, "com/tencent/mm/ui/chatting/viewitems/fnderlivenotifytmpl/FinderLiveGameTeamUpNotifyTmpl$filling$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
