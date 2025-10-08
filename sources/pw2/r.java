package pw2;

import android.content.res.Resources;
import android.view.View;
import java.util.ArrayList;
import org.json.JSONException;

/* loaded from: classes9.dex */
public final class r implements View.OnLongClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ s f331331d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ iw2.i f331332e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f331333f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ b f331334g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ View f331335h;

    public r(s sVar, iw2.i iVar, int i16, b bVar, View view) {
        this.f331331d = sVar;
        this.f331332e = iVar;
        this.f331333f = i16;
        this.f331334g = bVar;
        this.f331335h = view;
    }

    @Override // android.view.View.OnLongClickListener
    public final boolean onLongClick(View view) throws JSONException, Resources.NotFoundException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/gamelife/ui/GameLifeConversationNormalViewProvider$onBindViewHolder$2$2", "android/view/View$OnLongClickListener", "onLongClick", "(Landroid/view/View;)Z", this, array);
        iw2.i iVar = this.f331332e;
        s sVar = this.f331331d;
        int i16 = this.f331333f;
        s.a(sVar, iVar, 72L, i16);
        iw2.i iVar2 = (iw2.i) this.f331334g.f20435i;
        d dVar = sVar.f331339c;
        if (dVar != null) {
            kotlin.jvm.internal.o.d(iVar2);
            ((n) dVar).a(this.f331335h, i16, iVar2, ((j) sVar.f331330a).v());
        }
        ie0.a.i(true, this, "com/tencent/mm/plugin/gamelife/ui/GameLifeConversationNormalViewProvider$onBindViewHolder$2$2", "android/view/View$OnLongClickListener", "onLongClick", "(Landroid/view/View;)Z");
        return true;
    }
}
