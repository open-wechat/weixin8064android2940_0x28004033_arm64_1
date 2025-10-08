package ea2;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public final class a implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ b f219985d;

    /* renamed from: e */
    public final /* synthetic */ int f219986e;

    /* renamed from: f */
    public final /* synthetic */ ga2.f f219987f;

    public a(b bVar, int i16, ga2.f fVar) {
        this.f219985d = bVar;
        this.f219986e = i16;
        this.f219987f = fVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/mic/pk/convert/AnchorMicAcceptConvert$onBindViewHolder$1$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        da2.a aVar = this.f219985d.f219989f;
        if (aVar != null) {
            ga2.f fVar = this.f219987f;
            kotlin.jvm.internal.o.e(fVar, "null cannot be cast to non-null type com.tencent.mm.plugin.finder.live.mic.pk.data.MicAnchorUserAcceptConvertData");
            aVar.e(this.f219986e, ((ga2.d) fVar).f236963e);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/mic/pk/convert/AnchorMicAcceptConvert$onBindViewHolder$1$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
