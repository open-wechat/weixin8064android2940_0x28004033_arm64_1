package g22;

import android.content.Context;
import android.view.View;
import c75.s0;
import com.tencent.mm.plugin.finder.activity.music.uic.FinderMusicTopicHeaderUIC;
import i22.g;
import java.util.ArrayList;
import kotlin.jvm.internal.o;
import org.json.JSONException;

/* loaded from: classes2.dex */
public final class b implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ s0 f235160d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f235161e;

    public b(s0 s0Var, String str) {
        this.f235160d = s0Var;
        this.f235161e = str;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws JSONException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/activity/music/convert/FinderMusicArtistConvert$onBindViewHolder$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        g gVar = FinderMusicTopicHeaderUIC.f96050w;
        Context context = this.f235160d.f20431e;
        o.f(context, "getContext(...)");
        g.b(gVar, context, this.f235161e, null, 4, null);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/activity/music/convert/FinderMusicArtistConvert$onBindViewHolder$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
