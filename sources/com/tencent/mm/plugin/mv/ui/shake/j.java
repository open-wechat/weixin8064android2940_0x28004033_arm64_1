package com.tencent.mm.plugin.mv.ui.shake;

import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import tw4.e1;

/* loaded from: classes9.dex */
public class j implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ MusicMainUINew f142135d;

    public j(MusicMainUINew musicMainUINew) {
        this.f142135d = musicMainUINew;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/mv/ui/shake/MusicMainUINew$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        MusicMainUINew musicMainUINew = this.f142135d;
        iv0.r rVar = musicMainUINew.f142092n;
        m2.j("MusicMainUINew", "MusicType:%d, SongWebUrl ", Integer.valueOf(rVar.f272607d), rVar.f272616p);
        if (!p.b(musicMainUINew.f142092n).isEmpty()) {
            ArrayList arrayList2 = new ArrayList();
            String[] strArr = {musicMainUINew.getString(R.string.h4u), musicMainUINew.getString(R.string.h4v)};
            arrayList2.add(0);
            arrayList2.add(1);
            e1.g(musicMainUINew, "", strArr, "", new d(musicMainUINew));
        }
        ie0.a.h(this, "com/tencent/mm/plugin/mv/ui/shake/MusicMainUINew$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
