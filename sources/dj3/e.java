package dj3;

import android.view.View;
import com.tencent.mm.plugin.recordvideo.model.audio.AudioCacheInfo;
import di5.p;
import java.util.ArrayList;

/* loaded from: classes12.dex */
public final class e implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ f f211943d;

    /* renamed from: e */
    public final /* synthetic */ m f211944e;

    /* renamed from: f */
    public final /* synthetic */ View f211945f;

    public e(f fVar, m mVar, View view) {
        this.f211943d = fVar;
        this.f211944e = mVar;
        this.f211945f = view;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        p pVar;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/recordvideo/ui/adapter/RecommendMusicAdapter$BaseViewHolder$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        int adapterPosition = this.f211943d.getAdapterPosition();
        m mVar = this.f211944e;
        AudioCacheInfo audioCacheInfoV = mVar.v(adapterPosition);
        if (audioCacheInfoV != null && (pVar = mVar.f211966o) != null) {
            pVar.invoke(Integer.valueOf(adapterPosition), audioCacheInfoV);
        }
        this.f211945f.requestFocus();
        ie0.a.h(this, "com/tencent/mm/plugin/recordvideo/ui/adapter/RecommendMusicAdapter$BaseViewHolder$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
