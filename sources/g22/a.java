package g22;

import android.content.Context;
import android.view.View;
import c75.s0;
import com.tencent.mm.plugin.finder.activity.music.uic.FinderMusicTopicHeaderUIC;
import i22.g;
import java.util.ArrayList;
import kotlin.jvm.internal.o;

/* loaded from: classes2.dex */
public final class a implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ s0 f235158d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ d22.a f235159e;

    public a(s0 s0Var, d22.a aVar) {
        this.f235158d = s0Var;
        this.f235159e = aVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/activity/music/convert/FinderMusicArtistConvert$onBindViewHolder$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        g gVar = FinderMusicTopicHeaderUIC.f96050w;
        Context context = this.f235158d.f20431e;
        o.f(context, "getContext(...)");
        gVar.a(context, this.f235159e.f207606d);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/activity/music/convert/FinderMusicArtistConvert$onBindViewHolder$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
