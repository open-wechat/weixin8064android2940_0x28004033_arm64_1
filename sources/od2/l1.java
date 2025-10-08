package od2;

import android.view.View;
import java.util.ArrayList;
import qb2.ee;

/* loaded from: classes3.dex */
public final class l1 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ee f318355d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ o1 f318356e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f318357f;

    public l1(ee eeVar, o1 o1Var, int i16) {
        this.f318355d = eeVar;
        this.f318356e = o1Var;
        this.f318357f = i16;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/view/adapter/FinderLiveAnchorSingSongListAdapter$onBindSingSongHolder$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        ee songItem = this.f318355d;
        int i16 = songItem.f334313c;
        int i17 = this.f318357f;
        o1 o1Var = this.f318356e;
        if (i16 == 4) {
            o1Var.x(i17, songItem);
        } else {
            o1Var.getClass();
            kotlin.jvm.internal.o.g(songItem, "songItem");
            com.tencent.mm.sdk.platformtools.m2.j(o1Var.f318420f, songItem.f334311a + ", MUSIC_PLAY}", null);
            di5.p pVar = o1Var.f318423i;
            if (pVar != null) {
                pVar.invoke(Integer.valueOf(i17), songItem);
            }
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/view/adapter/FinderLiveAnchorSingSongListAdapter$onBindSingSongHolder$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
